package com.xmy.notify.api.dto;

import io.swagger.annotations.ApiModelProperty;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;

import java.util.List;

/**
 * 下面只列出可能会使用到的参数，详细参数支持，可以参数阿里云官方在线调试网页：https://api.aliyun.com/api/Dm/2015-11-23/SingleSendMail?params={%22Template%22:{%22TemplateData%22:{}}}&RegionId=cn-hangzhou
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmailMessage {
    @ApiModelProperty(value = "收件人邮箱(最多支持100，使用逗号隔开)", required = true, example = "user@example.com")
    @NotBlank(message = "收件人邮箱不能为空")
    private String toAddress;

    @ApiModelProperty(value = "邮件主题", required = true, example = "user@example.com")
    @Length(max = 256, message = "主题长度最大支持256")
    private String subject;

    @ApiModelProperty(value = "邮件头设置", required = false, example = "不是邮件内容相关，属于邮件配置")
    private String headers;

    @ApiModelProperty(value = "邮件标签", required = false, example = "在邮件推送控制台创建的标签，用于分类所发送的邮件批次，可以通过标签来查询每批邮件的发送情况，另外如果开启邮件跟踪功能，发信必须使用邮件标签")
    private String tagName;

    @ApiModelProperty(value = "邮件 html 正文", required = false)
    private String htmlBody;

    @ApiModelProperty(value = "发信人昵称，长度小于 15 个字符", required = false)
    @Length(max = 15)
    private String fromAlias;

    @ApiModelProperty(value = "回信地址", required = false)
    private String replyAddress;

    @ApiModelProperty(value = "回信地址昵称", required = false)
    private String replyAddressAlias;

    @ApiModelProperty(value = "1：为打开数据跟踪功能 0（默认）：为关闭数据跟踪功能。", required = false)
    private String clickTrace;

    @ApiModelProperty(value = "附件", required = false)
    private List<Attachments> attachmentList;

    @ApiModelProperty(value = "模板", required = false)
    private Template template;
}
