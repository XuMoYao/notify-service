package com.xmy.notify.api.dto;

import lombok.Data;

import java.util.HashMap;
import java.util.Map;

/**
 * 发送结果，与具体渠道（厂商 SDK）解耦。
 */
@Data
public class SendResult {
    private boolean success;

    // 每次接口请求的唯一编号
    private String channelRequestId;

    // 邮件发送成功后的唯一编号
    private String channelMessageId;

    /**
     * 渠道原始信息：不通用的字段都放这里，如 recommend、原始错误码
     */
    private Map<String, String> extras;

    public static SendResult success(String envId, String requestId) {
        SendResult result = new SendResult();
        result.setSuccess(true);
        result.setChannelMessageId(envId);
        result.setChannelRequestId(requestId);

        return result;
    }

    public static SendResult fail(String message) {
        SendResult result = new SendResult();
        result.setSuccess(false);
        Map<String, String> map = new HashMap<>();
        map.put("message", message);
        result.setExtras(map);

        return result;
    }

    public static SendResult fail(String message, String recommend) {
        SendResult result = fail(message);
        result.getExtras().put("recommend", recommend);

        return result;
    }
}
