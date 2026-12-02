package com.xmy.notify.core.channel;

import com.xmy.framework.common.exception.BizException;
import com.xmy.notify.api.dto.SendResult;
import com.xmy.notify.api.enums.ChannelType;
import com.xmy.notify.api.enums.NotifyErrorCode;
import org.springframework.stereotype.Component;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * 渠道路由：按渠道类型把消息分发给对应的 {@link NotifyChannel} 实现。
 */
@Component
public class NotifyRouter {
    private final Map<ChannelType, NotifyChannel<?>> channels = new EnumMap<>(ChannelType.class);

    public NotifyRouter(List<NotifyChannel<?>> channels) {
        channels.forEach(channel -> this.channels.put(channel.type(), channel));
    }

    public <M> SendResult send(ChannelType type, M message) {
        NotifyChannel<M> channel = (NotifyChannel<M>) channels.get(type);
        if (channel == null) {
            throw new BizException(NotifyErrorCode.CHANNEL_NOT_FOUND, "未找到通知渠道: " + type);
        }

        return channel.send(message);
    }
}
