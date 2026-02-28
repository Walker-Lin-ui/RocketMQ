package com.xq.listener;

import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
//注解标识当前类是一个监听器类
@RocketMQMessageListener(topic = "orderListTopic",consumerGroup = "list-consumer-group")
public class ListMessageListener implements RocketMQListener<Object> {

    @Override
    public void onMessage(Object message) {
        List<Map<String,Object>> orderList = (List<Map<String,Object>>)message;
        for(Map<String,Object> order: orderList){
            System.out.println(order);
        }
    }
}
