package org.example.springlab4.service;

import lombok.RequiredArgsConstructor;
import org.example.springlab4.exception.NotFoundException;
import org.example.springlab4.model.dto.NotificationDto;
import org.example.springlab4.model.entity.Notification;
import org.example.springlab4.model.entity.User;
import org.example.springlab4.model.enums.NotificationChannel;
import org.example.springlab4.model.enums.NotificationStatus;
import org.example.springlab4.model.enums.UserRole;
import org.example.springlab4.repository.NotificationRepository;
import org.example.springlab4.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationService {
    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;

    @Transactional
    public Notification createNotification(NotificationDto request) {
        User user = userRepository.findById(request.getRecipientId())
                .orElseThrow(() -> new NotFoundException(
                        "Пользователь с id=" + request.getRecipientId() + " не найден"
                ));

        Notification notification = new Notification();
        notification.setTitle(request.getTitle());
        notification.setMessage(request.getMessage());
        notification.setChannel(request.getChannel());
        notification.setStatus(NotificationStatus.CREATED);
        notification.setCreatedAt(LocalDateTime.now());
        notification.setRecipient(user);

        return notificationRepository.save(notification);
    }


    public List<Notification> getAllNotifications() {
        return notificationRepository.findAll();
    }

    public Notification getNotificationById(Long id) {
        return notificationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(
                        "Уведомление с id=" + id + " не найдено"
                ));
    }

    public Notification updateNotification(Long id, NotificationDto request) {
        Notification notification =
                notificationRepository.findById(id)
                        .orElseThrow(() -> new NotFoundException("Уведомление с id=" + id + " не найдено"));
        notification.setTitle(request.getTitle());
        notification.setMessage(request.getMessage());
        notification.setChannel(request.getChannel());
        if (request.getStatus() != null) {
            setNotificationStatus(notification, request.getStatus());
        }
        return notificationRepository.save(notification);
    }

    public void deleteNotification(Long id) {
        Notification notification =
                notificationRepository.findById(id)
                        .orElseThrow(() -> new NotFoundException("Уведомление с id=" + id + " не найдено"));
        notificationRepository.delete(notification);
    }

    public List<Notification> getNotificationsByStatus(NotificationStatus
                                                               status) {
        return notificationRepository.findByStatus(status);
    }

    public List<Notification> getNotificationsByChannel(NotificationChannel
                                                                channel) {
        return notificationRepository.findByChannel(channel);
    }

    public List<Notification> getNotificationsByRecipientId(Long
                                                                    recipientId) {
        return notificationRepository.findByRecipientId(recipientId);
    }

    public List<Notification> getNotificationsByStatusAndChannel(NotificationStatus status,
                                                                 NotificationChannel channel) {
        return notificationRepository.findByStatusAndChannel(status, channel);
    }

    public List<Notification> getNotificationsSortedByCreatedAtDesc() {
        return notificationRepository.findAllByOrderByCreatedAtDesc();
    }

    public List<Notification> getNotificationsByRecipientIdAndStatus(Long recipientId,
                                                                     NotificationStatus status) {
        return notificationRepository.findByRecipientIdAndStatus(recipientId, status);
    }

    @Transactional
    public Notification setNotificationStatus(Long id, NotificationStatus status) {
        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Уведомление с id=" + id + " не найдено"));
        setNotificationStatus(notification, status);
        return notificationRepository.save(notification);
    }

    private void setNotificationStatus(Notification notification, NotificationStatus status) {
        notification.setStatus(status);
        if (status == NotificationStatus.SENT) {
            notification.setSentAt(LocalDateTime.now());
        } else {
            notification.setSentAt(null);
        }
    }

    public List<Notification> getSentAdminNotifications() {
        return notificationRepository.getAllSentAdminNotifications();
    }
}
