package com.xmy.notify.api.enums;

import com.xmy.framework.common.code.ErrorCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * 通知服务错误码，最终对外呈现为「NOTIFY.数字编码」，服务名缩写取配置 {@code xmy.service.abbr}。
 */
@Getter
@RequiredArgsConstructor
public enum NotifyErrorCode implements ErrorCode {

    /** 没有能处理该渠道的渠道实现 */
    CHANNEL_NOT_FOUND("0001", "未找到对应的通知渠道"),

    /** 渠道已受理请求但发送失败，例如收件人被拒绝、发信量超限 */
    SEND_FAILED("0002", "通知发送失败");

    private final String code;

    private final String message;
}
