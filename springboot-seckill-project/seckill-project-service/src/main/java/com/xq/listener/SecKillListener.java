package com.xq.listener;

import com.xq.service.GoodsService;
import org.apache.rocketmq.common.message.MessageExt;
import org.apache.rocketmq.spring.annotation.ConsumeMode;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.time.Duration;

/**
 * 监听器 用来监听秒杀web服务发送过来的消息
 */
@Component
@RocketMQMessageListener(topic = "secKillTopic9",
        consumerGroup = "seckill-consumer-group9",
        consumeMode = ConsumeMode.CONCURRENTLY, //并发消费模式
        consumeThreadNumber = 24)
public class SecKillListener implements RocketMQListener<MessageExt> {

    @Resource
    GoodsService goodsService;

    /*@Override
    public void onMessage(MessageExt messageExt) {
        String message = new String(messageExt.getBody());
        Integer userId = Integer.parseInt(message.split("-")[0]);
        Integer goodsId = Integer.parseInt(message.split("-")[1]);
        System.out.println(userId + "-----" + goodsId);
        //调用业务层进行业务处理  使用这种方式进行线程安全问题的处理，如果在生成环境里面 我们的service工程做了集群。此时问题依然存在。
        //synchronized (SecKillListener.class){
            goodsService.realSecKill(userId,goodsId);
        //}

    }*/

    @Resource
    RedisTemplate redisTemplate;

    int MX_TIME = 20000;

    @Override
    public void onMessage(MessageExt messageExt) {
        String message = new String(messageExt.getBody());
        Integer userId = Integer.parseInt(message.split("-")[0]);
        Integer goodsId = Integer.parseInt(message.split("-")[1]);
        int currentThreadTime = 0;
        while(true){
            boolean flag = redisTemplate.opsForValue().setIfAbsent("lock:" + goodsId,"", Duration.ofSeconds(30));// setnx
            if(flag){
                try {
                    //拿到锁成功，执行业务处理
                    goodsService.realSecKill(userId,goodsId);
                    return;//执行业务之后 终止代码执行  否则会出现死循环。
                }finally {
                    //手动释放锁
                    redisTemplate.delete("lock:" + goodsId);
                }
            }else{
                //如果锁竞争失败，我们需要经过指定的时间之后，再次重新的尝试获取锁
                currentThreadTime += 200;
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }

    }
}
