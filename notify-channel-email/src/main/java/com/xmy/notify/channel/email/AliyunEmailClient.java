package com.xmy.notify.channel.email;

import com.aliyun.dm20151123.models.SingleSendMailRequest;
import com.aliyun.dm20151123.models.SingleSendMailResponse;
import com.aliyun.tea.TeaException;
import com.aliyun.teautil.models.RuntimeOptions;
import com.xmy.notify.api.dto.SendResult;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * 阿里云邮件 SDK 的调用封装：只负责发请求，并把 SDK 异常翻译成 {@link SendResult}。
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class AliyunEmailClient {
    private final com.aliyun.dm20151123.Client client;

    public SendResult singleSend(SingleSendMailRequest request, RuntimeOptions options) {
        try {
            SingleSendMailResponse response = client.singleSendMailWithOptions(request, options);
            return SendResult.success(response.getBody().getEnvId(), response.getBody().getRequestId());
        } catch (TeaException e) {
            Map<String, Object> data = e.getData();
            String recommend = data != null ? String.valueOf(data.get("Recommend")) : null;
            log.error("邮件发送失败: {}, 诊断地址: {}", e.getMessage(), recommend, e);
            return SendResult.fail(e.getMessage(), recommend);
        } catch (Exception e) {
            log.error("邮件发送异常", e);
            return SendResult.fail(e.getMessage());
        }
    }
}
