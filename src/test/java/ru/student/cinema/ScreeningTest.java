package ru.student.cinema;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:test;MODE=MySQL",
        "spring.datasource.username=sa", "spring.datasource.password=",
        "spring.jpa.hibernate.ddl-auto=create-drop", "app.examples=false"
})
@Transactional
class ScreeningTest {
    @Autowired ScreeningRepository repository;
    @Autowired ScreeningService service;
    private final LocalDate today = LocalDate.now().minusDays(2);

    private void add(String name, LocalDate day, int hour) {
        Screening item = new Screening();
        item.setTitle(name);
        item.setКиностудия("Студия");
        item.setStartsAt(day.atTime(hour, 0));
        item.setTickets(100);
        item.setSold(40);
        repository.save(item);
    }

    @Test
    void sortByDayThenName() {
        add("Я", today, 9);
        add("А", today, 21);
        add("Б", today.minusDays(1), 15);
        var rows = service.list(true);
        assertEquals("Б", rows.get(0).getTitle());
        assertEquals("А", rows.get(1).getTitle());
        assertEquals("Я", rows.get(2).getTitle());
        assertEquals("Я", service.list(false).getFirst().getTitle());
    }

    @Test
    void countOnlyThirtyDays() {
        add("А", today.minusDays(30), 9);
        add("Б", today.minusDays(29), 10);
        add("В", today, 12);
        add("Г", today, 13);
        add("Д", today.plusDays(1), 14);
        var days = service.histogram(service.list(true), today);
        assertEquals(30, days.size());
        assertEquals(1, days.get(today.minusDays(29)));
        assertEquals(0, days.get(today.minusDays(1)));
        assertEquals(2, days.get(today));
        assertEquals(3, days.values().stream().mapToInt(Integer::intValue).sum());
    }

    @Test
    void saveAndDelete() {
        add("Монитор", today, 12);
        var item = repository.findAll().getFirst();
        assertNotNull(item.getId());
        assertEquals("Студия", item.getКиностудия());
        repository.delete(item);
        assertEquals(0, repository.count());
    }
}
