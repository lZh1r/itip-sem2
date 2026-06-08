package org.example.springlab4.service;

import org.example.springlab4.exception.NotFoundException;
import org.example.springlab4.model.dto.NotificationDto;
import org.example.springlab4.model.entity.Notification;
import org.example.springlab4.model.entity.User;
import org.example.springlab4.model.enums.NotificationChannel;
import org.example.springlab4.model.enums.NotificationStatus;
import org.example.springlab4.repository.NotificationRepository;
import org.example.springlab4.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class NotificationServiceTest {
    @Mock
    private NotificationRepository notificationRepository;
    @Mock
    private UserRepository userRepository;
    @InjectMocks
    private NotificationService notificationService;
    @Test
    void shouldCreateNotification() {
        User user = new User();
        user.setId(1L);
        user.setEmail("ivan@example.com");
        NotificationDto dto = NotificationDto.builder()
                .title("Напоминание")
                .message("Завтра пара по Spring")
                .channel(NotificationChannel.EMAIL)
                .recipientId(1L)
                .build();
        Notification savedNotification = new Notification();
        savedNotification.setTitle(dto.getTitle());
        savedNotification.setMessage(dto.getMessage());
        savedNotification.setChannel(dto.getChannel());
        savedNotification.setRecipient(user);
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(notificationRepository.save(any(Notification.class))).thenReturn(savedNotification);
        Notification result = notificationService.createNotification(dto);
        assertNotNull(result);
        assertEquals("Напоминание", result.getTitle());
        assertEquals(NotificationChannel.EMAIL, result.getChannel());
        assertEquals(user, result.getRecipient());
    }

    @Test
    void shouldFindById() {
        User user = new User();
        user.setId(1L);
        user.setEmail("ivan@example.com");

        Long notificationId = 1L;

        Notification notification = new Notification();
        notification.setId(notificationId);
        notification.setTitle("Mega");
        notification.setMessage("hello world");
        notification.setChannel(NotificationChannel.EMAIL);
        notification.setStatus(NotificationStatus.CREATED);
        notification.setRecipient(user);

        when(notificationRepository.findById(notificationId))
                .thenReturn(Optional.of(notification));

        Notification result = notificationService.getNotificationById(notificationId);

        assertNotNull(result);
        assertEquals(notificationId, result.getId());
        assertEquals("Mega", result.getTitle());

        verify(notificationRepository, times(1)).findById(notificationId);
    }

    @Test
    void shouldNotFindById() {
        Long notificationId = 1L;

        assertThrows(NotFoundException.class, () -> notificationService.getNotificationById(notificationId));
    }
}
