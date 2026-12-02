package com.xmy.notify.core.constant;

import com.xmy.framework.common.code.ErrorCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * 通知服务错误码。
 *
 * <p>编码规则：5 位数字，0 开头由框架独占，通知服务使用 1 开头。
 * <ul>
 *   <li>1xxxx 邮件渠道</li>
 *   <li>2xxxx 短信渠道（预留）</li>
 *   <li>3xxxx 微信渠道（预留）</li>
 * </ul>
 *
 * <p>邮件渠道内部按处理方式再分段：
 * <ul>
 *   <li>10xxx 入参与内容问题，重试无效</li>
 *   <li>11xxx 模板问题，重试无效</li>
 *   <li>12xxx 渠道配置与鉴权问题，需运维介入，重试无效</li>
 *   <li>13xxx 限流与配额，可稍后重试</li>
 *   <li>14xxx 供应商暂时不可用，可重试</li>
 *   <li>15xxx 收件方原因，不应重试</li>
 * </ul>
 */
@Getter
@RequiredArgsConstructor
public enum NotifyErrorCode implements ErrorCode {
// ---------- 10xxx 入参与内容 ----------
    /** 邮件入参不合法（收件人格式错误、主题为空、附件超限等） */
    EMAIL_PARAM_INVALID("10001", "邮件参数不合法"),

    // ---------- 11xxx 模板 ----------
    /** 邮件模板不存在或不可用 */
    EMAIL_TEMPLATE_INVALID("11001", "邮件模板不存在或不可用"),

    // ---------- 12xxx 渠道配置与鉴权 ----------
    /** 阿里云邮件凭证无效或无权限 */
    EMAIL_AUTH_FAILED("12001", "邮件服务鉴权失败"),
    /** 发信账号或发信域名未配置、未验证 */
    EMAIL_SENDER_NOT_CONFIGURED("12002", "邮件发信账号未配置或未验证"),

    // ---------- 13xxx 限流与配额 ----------
    /** 触发供应商频率限制或发送配额上限 */
    EMAIL_RATE_LIMITED("13001", "邮件发送过于频繁或已达配额上限"),

    // ---------- 14xxx 供应商不可用 ----------
    /** 阿里云邮件接口调用失败（超时、5xx、网络异常等兜底） */
    EMAIL_PROVIDER_ERROR("14001", "邮件服务调用失败，请稍后重试"),

    // ---------- 15xxx 收件方原因 ----------
    /** 收件地址不存在、被拒收或在黑名单中 */
    EMAIL_RECIPIENT_REJECTED("15001", "收件地址无效或被拒收");

    private final String code;

    private final String message;
}
