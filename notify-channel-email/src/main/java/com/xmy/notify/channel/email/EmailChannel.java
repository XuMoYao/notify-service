package com.xmy.notify.channel.email;

import com.aliyun.dm20151123.models.SingleSendMailRequest;
import com.aliyun.teautil.models.RuntimeOptions;
import com.xmy.notify.api.dto.Attachments;
import com.xmy.notify.api.dto.EmailMessage;
import com.xmy.notify.api.dto.SendResult;
import com.xmy.notify.api.dto.Template;
import com.xmy.notify.api.enums.ChannelType;
import com.xmy.notify.channel.email.config.EmailProperties;
import com.xmy.notify.core.channel.NotifyChannel;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 邮件渠道实现：把通用营销邮件消息组装成阿里云请求，再交给 {@link AliyunEmailClient} 发送。
 */
@Component
@RequiredArgsConstructor
public class EmailChannel implements NotifyChannel<EmailMessage> {
    private final AliyunEmailClient emailClient;

    private final EmailProperties properties;

    private final RuntimeOptions runtimeOptions;

    @Override
    public ChannelType type() {
        return ChannelType.EMAIL;
    }

    @Override
    public SendResult send(EmailMessage message) {
        SingleSendMailRequest request = new SingleSendMailRequest();
        // 发件人邮箱固定
        request.setAccountName(properties.getAccountName());

        request.setReplyToAddress(true);

        request.setToAddress(message.getToAddress());
        request.setSubject(message.getSubject());
        request.setHeaders(message.getHeaders());
        request.setTagName(message.getTagName());
        request.setHtmlBody(message.getHtmlBody());
        request.setFromAlias(message.getFromAlias());
        if (StringUtils.isEmpty(message.getReplyAddress())) {
            request.setAddressType(1);
        } else {
            request.setAddressType(0);
            request.setReplyAddress(message.getReplyAddress());
            request.setReplyAddressAlias(message.getReplyAddressAlias());
        }
        if (StringUtils.isNotEmpty(message.getClickTrace())) {
            request.setClickTrace(message.getClickTrace());
        }
        request.setAttachments(toAliAttachments(message.getAttachmentList()));
        request.setTemplate(toAliTemplate(message.getTemplate()));

        return emailClient.singleSend(request, runtimeOptions);
    }

    private List<SingleSendMailRequest.SingleSendMailRequestAttachments> toAliAttachments(List<Attachments> list) {
        if (CollectionUtils.isEmpty(list)) {
            return null;
        }
        return list.stream().map(a -> {
            SingleSendMailRequest.SingleSendMailRequestAttachments r = new SingleSendMailRequest.SingleSendMailRequestAttachments();
            r.setAttachmentName(a.getAttachmentName());
            r.setAttachmentUrl(a.getAttachmentUrl());
            return r;
        }).collect(Collectors.toList());
    }

    private SingleSendMailRequest.SingleSendMailRequestTemplate toAliTemplate(Template template) {
        if (template == null) {
            return null;
        }
        SingleSendMailRequest.SingleSendMailRequestTemplate r = new SingleSendMailRequest.SingleSendMailRequestTemplate();
        r.setTemplateId(template.getTemplateId());
        r.setTemplateData(template.getTemplateData());
        return r;
    }
}
