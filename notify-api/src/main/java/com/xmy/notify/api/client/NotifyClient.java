package com.xmy.notify.api.client;


import com.xmy.framework.common.model.Response;
import com.xmy.notify.api.dto.EmailMessage;
import com.xmy.notify.api.dto.SendResult;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "notify-service")
public interface NotifyClient {
    @PostMapping("/email")
    Response<SendResult> sendEmail(@RequestBody EmailMessage message);
}
