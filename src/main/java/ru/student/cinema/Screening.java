package ru.student.cinema;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

@Entity
@Table(name = "screenings")
public class Screening {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Заполните поле")
    @Size(max = 120, message = "Максимум 120 символов")
    private String title;

    @NotBlank(message = "Заполните поле")
    @Size(max = 120, message = "Максимум 120 символов")
    @Column(name = "киностудия")
    private String киностудия;

    @NotNull(message = "Заполните поле")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private LocalDateTime startsAt;

    @NotNull(message = "Заполните поле")
    @Positive(message = "Нужен хотя бы один билет")
    private Integer tickets;

    @NotNull(message = "Заполните поле")
    @PositiveOrZero(message = "Число не может быть отрицательным")
    private Integer sold = 0;

    public Long getId() { return id; }

    public String getTitle() { return title; }
    public void setTitle(String value) { title = value == null ? null : value.strip(); }

    public String getКиностудия() { return киностудия; }
    public void setКиностудия(String value) { киностудия = value == null ? null : value.strip(); }

    public LocalDateTime getStartsAt() { return startsAt; }
    public void setStartsAt(LocalDateTime value) { startsAt = value; }

    public Integer getTickets() { return tickets; }
    public void setTickets(Integer value) { tickets = value; }

    public Integer getSold() { return sold; }
    public void setSold(Integer value) { sold = value; }
}
