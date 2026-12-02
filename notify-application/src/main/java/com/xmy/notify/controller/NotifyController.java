package com.xmy.notify.controller;

import com.xmy.framework.common.exception.BizException;
import com.xmy.framework.common.model.Response;
import com.xmy.notify.api.dto.EmailMessage;
import com.xmy.notify.api.dto.SendResult;
import com.xmy.notify.api.enums.ChannelType;
import com.xmy.notify.core.channel.NotifyRouter;
import com.xmy.notify.core.constant.NotifyErrorCode;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 通知接口：对外只暴露渠道无关的统一响应体，具体发送交给 {@link NotifyRouter} 分发。
 */
@Slf4j
@RestController
@RequestMapping("/")
@RequiredArgsConstructor
public class NotifyController {
    private final NotifyRouter router;

    /**
     * 发送邮件
     */
    @PostMapping("/email")
    public Response<SendResult> sendEmail(@Valid @RequestBody EmailMessage message) {
        SendResult result = router.send(ChannelType.EMAIL, message);
        if (!result.isSuccess()) {
            log.warn("邮件发送失败: 参数={}, 接口响应={}", message.toString(), result.toString());
            throw new BizException(NotifyErrorCode.EMAIL_PROVIDER_ERROR);
        }

        return Response.success(result);
    }
}
