package com.elk.mainapp.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "user_action")
@NoArgsConstructor
@Setter
@Getter
@AllArgsConstructor
@Builder
public class UserAction {
    @Id
    private UUID id;

    private String action;

    private Instant timestamp;
}
