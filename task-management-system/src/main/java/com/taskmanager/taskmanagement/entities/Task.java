package com.taskmanager.taskmanagement.entities;

import com.taskmanager.taskmanagement.enums.Priority;
import com.taskmanager.taskmanagement.enums.TaskStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;


@Entity
@Table(name = "tasks")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    @Column(nullable = false, length = 100)
    private String title;

    @Column(length = 1000)
    private String description;

    @Column(name = "due_date")
    private LocalDate dueDate;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    private TaskStatus status = TaskStatus.PENDING;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    private Priority priority = Priority.MEDIUM ;


    //    Notice @Builder.Default.
//
//      Why do we need it?
//
//      Lombok's @Builder doesn't automatically use field initializers when building objects.
//      @Builder.Default tells Lombok to use those defaults if the builder doesn't explicitly provide a value.
//      We'll also enforce these defaults in our service layer when accepting requests.

}
