package com.xq.service.impl;

import com.xq.domain.Goods;
import com.xq.domain.Order;
import com.xq.mapper.GoodsMapper;
import com.xq.mapper.OrderMapper;
import com.xq.service.GoodsService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Date;

@Service
public class GoodsServiceImpl implements GoodsService {

    @Resource
    GoodsMapper goodsMapper;

    @Resource
    OrderMapper orderMapper;

   /* @Override
    @Transactional(rollbackFor = Exception.class)
    public void realSecKill(Integer userId, Integer goodsId) {
       // synchronized (GoodsServiceImpl.class){
            Goods goods = goodsMapper.selectByPrimaryKey(goodsId);
            int finalStock = goods.getTotalStocks() - 1;
            if(finalStock < 0){
                throw new RuntimeException(goodsId + "库存数量不足....");
            }
            goods.setTotalStocks(finalStock);
            goods.setUpdateTime(new Date());
            //库存扣减
            int i = goodsMapper.updateByPrimaryKey(goods);
            //订单生成
            if(i > 0){
                Order order = new Order();
                order.setGoodsid(goodsId);
                order.setUserid(userId);
                order.setCreatetime(new Date());
                orderMapper.insert(order);
            }
        //}
    }*/


    @Override
    @Transactional(rollbackFor = Exception.class)
    public void realSecKill(Integer userId, Integer goodsId) {
        int i = goodsMapper.updateStock(goodsId);
        //订单生成
        if(i > 0){
            Order order = new Order();
            order.setGoodsid(goodsId);
            order.setUserid(userId);
            order.setCreatetime(new Date());
            orderMapper.insert(order);
        }
    }


}
