package ru.student.cinema;

import java.text.Collator;
import java.time.LocalDate;
import java.util.*;
import org.springframework.stereotype.Service;

@Service
public class ScreeningService {
    private final ScreeningRepository repository;

    public ScreeningService(ScreeningRepository repository) {
        this.repository = repository;
    }

    public List<Screening> list(boolean sorted) {
        List<Screening> rows = repository.findAll();
        var russian = Collator.getInstance(Locale.forLanguageTag("ru"));
        russian.setStrength(Collator.SECONDARY);
        Comparator<Screening> order = Comparator.comparing((Screening s) -> s.getStartsAt().toLocalDate())
                .thenComparing(Screening::getTitle, russian)
                .thenComparing(Screening::getStartsAt)
                .thenComparing(Screening::getId);
        rows.sort(sorted ? order : Comparator.comparing(Screening::getId));
        return rows;
    }

    // Сначала заполняем нулями все 30 дней, включая последний день периода.
    public Map<LocalDate, Integer> histogram(List<Screening> rows, LocalDate end) {
        Map<LocalDate, Integer> days = new LinkedHashMap<>();
        for (int i = 29; i >= 0; i--) {
            days.put(end.minusDays(i), 0);
        }
        for (Screening row : rows) {
            LocalDate day = row.getStartsAt().toLocalDate();
            if (days.containsKey(day)) {
                days.put(day, days.get(day) + 1);
            }
        }
        return days;
    }
}
