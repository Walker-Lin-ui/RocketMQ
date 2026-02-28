package com.xq.model;

import org.apache.rocketmq.client.consumer.DefaultMQPushConsumer;
import org.apache.rocketmq.spring.annotation.MessageModel;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.apache.rocketmq.spring.core.RocketMQPushConsumerLifecycleListener;
import org.springframework.stereotype.Component;

/**
 * 消费者4
 */
@Component
@RocketMQMessageListener(topic = "broadCastingTopic",
        messageModel = MessageModel.BROADCASTING, //指定消费者消费消息的模式是广播模式
        consumerGroup = "model-consumer-b")
public class ConsumerListener4 implements RocketMQListener<String>, RocketMQPushConsumerLifecycleListener {

    @Override
    public void onMessage(String message) {
        System.out.println("consumer-group里面的消费者4消费的消息是:" + message);
    }

    //同一个消费者组里面的不同消费者，如果要消费同一个topic里面的消息，需要指定不同消费者实例的名称，否则启动报错
    @Override
    public void prepareStart(DefaultMQPushConsumer consumer) {
        consumer.setInstanceName("consumer-instance-4");
    }
}
