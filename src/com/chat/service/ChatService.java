package com.chat.service;

import com.chat.model.Message;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ChatService {
    private List<Message> messageList = new ArrayList<>();
    private DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public void startChatLoop() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Nhập tên người gửi (hoặc 'exit' để thoát):");
            String sender = scanner.nextLine().trim();

            if (sender.equalsIgnoreCase("exit")) {
                break;
            }

            if (sender.isEmpty()) {
                System.out.println("Tên người gửi không được để trống!");
                continue;
            }

            System.out.println("Nhập nội dung tin nhắn:");
            String content = scanner.nextLine().trim();

            Message msg = new Message(sender, content, LocalDateTime.now());
            messageList.add(msg);

            System.out.println("Nhập 'history' để xem lịch sử, hoặc 'filter' để lọc tin nhắn theo người gửi, hoặc 'date' để lọc theo ngày:");
            String action = scanner.nextLine().trim().toLowerCase();

            switch (action) {
                case "history":
                    showHistory();
                    break;
                case "filter":
                    filterBySender(scanner);
                    break;
                case "date":
                    filterByDate(scanner);
                    break;
                default:
                    break;
            }
        }
    }

    private void showHistory() {
        System.out.println("Lịch sử chat:");
        if (messageList.isEmpty()) {
            System.out.println("(Chưa có tin nhắn nào)");
            return;
        }
        messageList.forEach(m -> System.out.println(m));
    }

    private void filterBySender(Scanner scanner) {
        System.out.println("Nhập tên người gửi để lọc:");
        String targetSender = scanner.nextLine().trim();

        System.out.println("Tin nhắn từ " + targetSender + ":");
        messageList.stream()
                .filter(m -> m.getSender().equalsIgnoreCase(targetSender))
                .forEach(m -> System.out.println(m));
    }

    private void filterByDate(Scanner scanner) {
        LocalDate searchDate = null;
        while (searchDate == null) {
            System.out.println("Nhập ngày (dd-MM-yyyy):");
            String dateInput = scanner.nextLine().trim();
            try {
                searchDate = LocalDate.parse(dateInput, dateFormatter);
            } catch (DateTimeParseException e) {
                System.out.println("Định dạng ngày không hợp lệ! Vui lòng nhập lại.");
            }
        }

        final LocalDate finalSearchDate = searchDate;
        System.out.println("Tin nhắn trong ngày " + finalSearchDate + ":");

        messageList.stream()
                .filter(m -> m.getTimestamp().toLocalDate().isEqual(finalSearchDate))
                .forEach(m -> System.out.println(m));
    }
}