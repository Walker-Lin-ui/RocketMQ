package com.xq.listener;

import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.springframework.stereotype.Component;

@Component
@RocketMQMessageListener(topic = "delayTopic",consumerGroup = "delay-consumer-group")
public class DelayMessageListener implements RocketMQListener<String> {

    @Override
    public void onMessage(String message) {
        System.out.println("接收到的延时消息是:" + message);
    }
}
