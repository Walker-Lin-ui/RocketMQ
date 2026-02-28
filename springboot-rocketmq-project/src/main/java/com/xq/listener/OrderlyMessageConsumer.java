package com.xq.listener;

import com.xq.pojo.Order;
import org.apache.rocketmq.spring.annotation.ConsumeMode;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.springframework.stereotype.Component;

@Component
@RocketMQMessageListener(topic = "orderlyTopic",consumerGroup = "orderly-conusmer-group",consumeMode = ConsumeMode.ORDERLY)//指定消息消费的模式
public class OrderlyMessageConsumer implements RocketMQListener<Order> {

    @Override
    public void onMessage(Order message) {
        System.out.println(Thread.currentThread().getName() + "消费的消息是:" + message);
    }
}
