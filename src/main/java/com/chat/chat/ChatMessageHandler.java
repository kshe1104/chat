package com.chat.chat;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller //STOMP 처리용으로 스프링 컴포넌트 스캔대상이 되도록함
public class ChatMessageHandler {

    // 서버-> 특정 토픽으로 메세지를 보내는 역할
    private final SimpMessagingTemplate template;

    public ChatMessageHandler(SimpMessagingTemplate template) {
        this.template = template;
    }

    // 클라이언트가 /app/chat.send 로 메시지를 보내면 이 메서드가 호출됨
    @MessageMapping("/chat.send")
    public void sendMessage(ChatMessageDto dto) {
        // DB없이 바로 브로드캐스팅
        template.convertAndSend("/topic/chat", dto);
    }
}
