package com.ROUTE.NOTIFICATIONS_SERVICE.Entity;

import com.ROUTE.NOTIFICATIONS_SERVICE.Enums.Type;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
@Table(name = "NOTIFICATIONS")
@Entity
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "NOTIFICATION_ID")
    private Long id;
    @Column(name = "USER_ID", nullable = false)
    private Long userId;
    @Enumerated(EnumType.STRING)
    @Column(name = "TYPE", nullable = false)
    private Type type;
    @Column(name = "TITLE",nullable = false, length = 200)
    private String title;
    @Column(name = "MESSAGE", nullable = false, length = 500)
    private String message;
    @Column(name = "IS_READ",nullable = false)
    @Convert(converter = BooleanToIntegerConverter.class)
    private Boolean isRead = false;
     @Column(name = "CREATED_AT", nullable = false)
            private LocalDateTime createdAt;
}
