package com.chat.main;

import com.chat.service.ChatService;

public class Main {
    public static void main(String[] args) {
        ChatService chatService = new ChatService();
        chatService.startChatLoop();
    }
}