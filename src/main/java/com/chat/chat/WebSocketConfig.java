package com.chat.chat;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void configureMessageBroker(MessageBrokerRegistry config) {
    // 구독(prefix) : 클라이언트가 메시지를 받을 경로
        config.enableSimpleBroker("/topic");
        // 발행(prefix) : 클라이언트가 메시지를 보낼 경로
        config.setApplicationDestinationPrefixes("/app");
    }

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        // WebSocket/STOMP 연결을 맺는 엔드포인트
        registry.addEndpoint("ws-chat")
                .setAllowedOriginPatterns("*")
                .withSockJS();
    }
}
