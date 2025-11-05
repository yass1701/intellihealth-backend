package com.intellihealth.monitoring_system.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker // This enables the WebSocket server
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        // This is the "topic" prefix. Our React frontend will subscribe to destinations 
        // starting with "/topic"
        registry.enableSimpleBroker("/topic");
        
        // This is the prefix for messages *sent from* the client *to* the server (we won't use this yet)
        registry.setApplicationDestinationPrefixes("/app");
    }

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        // This is the HTTP endpoint that the React app will connect to 
        // to "upgrade" to a WebSocket connection.
        // We allow all origins ("*") for simple development.
// This is the "after"
registry.addEndpoint("/ws").setAllowedOriginPatterns("*").withSockJS();    }
}