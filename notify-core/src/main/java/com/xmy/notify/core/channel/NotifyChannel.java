package com.xmy.notify.core.channel;

import com.xmy.notify.api.dto.SendResult;
import com.xmy.notify.api.enums.ChannelType;

/**
 * 通知渠道统一接口：邮件、微信、短信等渠道各自实现。
 *
 * @param <M> 该渠道对应的消息体类型
 */
public interface NotifyChannel<M> {

    /**
     * 渠道类型，路由时使用
     */
    ChannelType type();

    /**
     * 发送消息
     */
    SendResult send(M message);
}
