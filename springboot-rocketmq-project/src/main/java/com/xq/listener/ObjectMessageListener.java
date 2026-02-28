package com.xq.listener;

import com.xq.pojo.Order;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.springframework.stereotype.Component;

@Component
@RocketMQMessageListener(topic = "objectTopic",consumerGroup = "object-consumer-group")
public class ObjectMessageListener implements RocketMQListener<Order> {

    @Override
    public void onMessage(Order message) {
        System.out.println("获取订单的消息是:" + message);
    }
}
