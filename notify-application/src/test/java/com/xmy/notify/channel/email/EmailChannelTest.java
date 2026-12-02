package com.xmy.notify.channel.email;

import com.xmy.notify.api.dto.EmailMessage;
import com.xmy.notify.api.dto.SendResult;
import com.xmy.notify.api.enums.ChannelType;
import com.xmy.notify.core.channel.NotifyRouter;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class EmailChannelTest {

    @Autowired
    private NotifyRouter router;

    @Test
    void singleSend_success() {
        EmailMessage message = EmailMessage.builder()
                .toAddress("xumoyaohang@outlook.com")
                .subject("来自")
                .htmlBody("代码发送测试")
                .build();

        SendResult result = router.send(ChannelType.EMAIL, message);
        System.out.println(result);
    }
}
