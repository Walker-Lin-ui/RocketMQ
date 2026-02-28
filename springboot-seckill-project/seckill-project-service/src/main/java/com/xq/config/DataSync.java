package com.xq.config;

import com.xq.domain.Goods;
import com.xq.mapper.GoodsMapper;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;

import java.util.Iterator;
import java.util.List;

/**
 * mysql数据库和redis缓存直接的数据同步
 */
@Component
public class DataSync {

    @Resource
    private GoodsMapper goodsMapper;

    @Resource
    RedisTemplate  redisTemplate;

    //数据同步的方法 在service服务一启动就要执行initData方法
    @PostConstruct // <bean id="" class="" init-method = ""></bean>
    public void initData(){
        List<Goods> goodsList = goodsMapper.selectSeckillGoods();
        if(CollectionUtils.isEmpty(goodsList)){
            return;
        }
        goodsList.forEach(goods -> {
            redisTemplate.opsForValue().set("goodsId:" + goods.getGoodsId(),goods.getTotalStocks());
        });


    }
}
