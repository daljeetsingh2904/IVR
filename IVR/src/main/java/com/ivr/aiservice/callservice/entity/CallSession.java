package com.ivr.aiservice.callservice.entity;

import com.ivr.aiservice.callservice.enums.CallStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.*;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;


@Entity
@Table(name="call_session")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CallSession {

    @Id
    @GeneratedValue
    private Long id;

    @Column(nullable = false, unique = true)
    private UUID sessionId;

    @Column(nullable = false, unique = true)
    private String callSid;

    @Column(nullable = false)
    private String callerNumber;

    @Column(nullable = false)
    private String receiverNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CallStatus status;

    private String language;

    private LocalDateTime startTime;

    private LocalDateTime endTime;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @PrePersist
    public void onCreate() {

        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();

        if (sessionId == null) {
            sessionId = UUID.randomUUID();
        }

    }

    @PreUpdate
    public void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}

/**
 * @Entity -          Marks a Java class as a persistent data object , it allows JPA hibernate to manage the class
 * @Id-               Marks the field as table unique primary key.
 * @GeneratedValue -  Defines the automatic primary key generation.
 * @Transient-       Ignores this field , wont be saved in db .
 * @ManyToOne:       Maps a many-to-one relationship (e.g., many orders linked to one user).
 * @OneToMany:       Maps a one-to-many relationship; usually paired with mappedBy to indicate the fields are managed by the child entity.
 * @JoinColumn:      Configures the actual physical foreign key column name in the database.
 * @Embedded :       Integrates a reusable class (like Address) into the owner's database table without making it a distinct entity
 * @PrePersist:      Runs automatically exactly before an entity is inserted (INSERT) into the database. Perfect for setting default generation timestamps or UUIDs.
 * @PreUpdate:       Runs automatically exactly before an entity is updated (UPDATE) in the database. Perfect for refreshing modification timestamps.
 * @Builder:         It generates an inner static class containing matching setter like methods, it gives us the clean creation syntax
 */