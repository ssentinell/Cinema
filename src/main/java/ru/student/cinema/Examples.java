package ru.student.cinema;

import java.time.LocalDate;
import java.time.ZoneId;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@ConditionalOnProperty(name = "app.examples", havingValue = "true")
public class Examples implements CommandLineRunner {
    private final ScreeningRepository repository;

    public Examples(ScreeningRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional
    public void run(String... args) {
        if (repository.count() > 0) return;
        LocalDate today = LocalDate.now(ZoneId.of("Europe/Moscow"));
        add(today, "Солярис", "Мосфильм", 0, 19, 120, 87);
        add(today, "Алиса в Стране чудес", "Базелевс", 0, 21, 80, 74);
        add(today, "Я шагаю по Москве", "Мосфильм", 0, 12, 100, 100);
        add(today, "Брат", "СТВ", 1, 20, 80, 75);
        add(today, "Курьер", "Мосфильм", 2, 14, 60, 39);
        add(today, "Время первых", "Базелевс", 2, 18, 120, 102);
        add(today, "Остров", "Студия Павла Лунгина", 4, 19, 90, 82);
        add(today, "Движение вверх", "ТриТэ", 7, 17, 100, 64);
        add(today, "Стиляги", "Красная стрела", 7, 21, 60, 57);
        add(today, "Лёд", "Водород", 10, 16, 85, 75);
        add(today, "Брат", "СТВ", 13, 20, 80, 71);
        add(today, "Солярис", "Мосфильм", 18, 12, 120, 93);
        add(today, "Курьер", "Мосфильм", 18, 16, 60, 47);
        add(today, "Лёд", "Водород", 23, 20, 85, 80);
        add(today, "Остров", "Студия Павла Лунгина", 29, 17, 90, 86);
    }

    private void add(LocalDate today, String title, String studio, int days, int hour, int total, int sold) {
        Screening item = new Screening();
        item.setTitle(title);
        item.setКиностудия(studio);
        item.setStartsAt(today.minusDays(days).atTime(hour, 0));
        item.setTickets(total);
        item.setSold(sold);
        repository.save(item);
    }
}
