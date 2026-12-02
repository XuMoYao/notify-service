package com.xmy.notify.api.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * 通知渠道类型。
 */
@Getter
@RequiredArgsConstructor
public enum  ChannelType {
    EMAIL("邮件"),
    WECHAT("微信"),
    SMS("短信");

    private final String desc;
}
