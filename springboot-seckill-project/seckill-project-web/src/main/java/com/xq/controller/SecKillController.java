package com.xq.controller;

import org.apache.rocketmq.client.producer.SendCallback;
import org.apache.rocketmq.client.producer.SendResult;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.concurrent.atomic.AtomicInteger;

@RestController
public class SecKillController {

    // 原子操作类  线程安全的
    AtomicInteger userIdAt = new AtomicInteger(0);

    @Resource
    RedisTemplate redisTemplate;

    @Resource
    RocketMQTemplate rocketMQTemplate;

    @GetMapping("seckill")
    public String doSecKill(Integer goodsId){
        //模拟生成用户的id 在项目中我们一般使用用户上下文对象去获取用户id，在这里我们使用AtomicInteger模拟获取用户id
        int userId = userIdAt.incrementAndGet();// i++ 原子操作
        //用户秒杀请求的去重操作
        // key userId + goodsId
        String uk = userId + "-" + goodsId;
        // flag true 值设置成功  false 值设置不成功
        boolean flag = redisTemplate.opsForValue().setIfAbsent("uk:" + uk,"");// setnx
        if(!flag){
            return "您已经参与过商品抢购，请下次再来";
        }
        //执行库存的预扣减操作
        Long count = redisTemplate.opsForValue().decrement("goodsId:" + goodsId);// count --  线程安全的操作
        if(count < 0){
            redisTemplate.opsForValue().set("goodsId:" + goodsId,0);//保证最小库存是0
            return "商品已经抢购完毕";
        }
        //mq进行异步处理
        rocketMQTemplate.asyncSend("secKillTopic9", uk, new SendCallback() {
            @Override
            public void onSuccess(SendResult sendResult) {
                System.out.println("消息发送成功");
            }

            @Override
            public void onException(Throwable throwable) {
                System.out.println("消息发送失败," + throwable.getMessage());
                System.out.println("用户id:" + userId + "  商品id:" + goodsId);
            }
        });
        return "商品正在抢购中,请稍后在订单中心去查看";
    }
}
// http://localhost:7001/seckill?goodsId=3