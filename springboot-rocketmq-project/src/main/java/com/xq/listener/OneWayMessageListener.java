package com.xq.listener;

import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.springframework.stereotype.Component;

@Component
@RocketMQMessageListener(topic = "oneWayTopic",consumerGroup = "one-consumer-group")
public class OneWayMessageListener implements RocketMQListener<String> {

    @Override
    public void onMessage(String message) {
        System.out.println("接收到的单向消息是:" + message);
    }
}


