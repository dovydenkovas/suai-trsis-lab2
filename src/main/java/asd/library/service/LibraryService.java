package asd.library.service;

import asd.library.model.Book;
import asd.library.model.NewBook;
import asd.library.model.ReservationRequest;
import asd.library.model.User;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.PostConstruct;
import org.springframework.stereotype.Service;

@Service
public class LibraryService {

    private final Map<Integer, Book> books = new LinkedHashMap<>();
    private final Map<Integer, User> users = new LinkedHashMap<>();
    private final AtomicInteger bookIdSeq = new AtomicInteger(1);

    @PostConstruct
    public void init() {
        addBook(new NewBook("Цвет волшебства", "Терри Пратчетт"));
        addBook(new NewBook("Безумная звезда", "Терри Пратчетт"));
        addBook(new NewBook("Творцы заклинаний", "Терри Пратчетт"));
        addBook(new NewBook("Мор, ученик Смерти", "Терри Пратчетт"));
        addBook(new NewBook("Вещие сестрички", "Терри Пратчетт"));
        addBook(new NewBook("Пирамиды", "Терри Пратчетт"));
        addBook(new NewBook("Стража! Стража!", "Терри Пратчетт"));
        addBook(new NewBook("Эрик", "Терри Пратчетт"));
        addBook(new NewBook("Движущиеся картинки", "Терри Пратчетт"));
        addBook(new NewBook("Мрачный Жнец", "Терри Пратчетт"));
        addBook(new NewBook("Ведьмы за границей", "Терри Пратчетт"));
        addBook(new NewBook("Мелкие боги", "Терри Пратчетт"));
        addBook(new NewBook("Дамы и господа", "Терри Пратчетт"));
        addBook(new NewBook("К оружию! К оружию!", "Терри Пратчетт"));
        addBook(new NewBook("Роковая музыка", "Терри Пратчетт"));
        addBook(new NewBook("Интересные времена", "Терри Пратчетт"));
        addBook(new NewBook("Маскарад", "Терри Пратчетт"));
        addBook(new NewBook("Ноги из глины", "Терри Пратчетт"));
        addBook(new NewBook("Санта-Хрякус", "Терри Пратчетт"));
        addBook(new NewBook("Патриот", "Терри Пратчетт"));
        addBook(new NewBook("Последний континент", "Терри Пратчетт"));
        addBook(new NewBook("Пятый элефант", "Терри Пратчетт"));
        addBook(new NewBook("Правда", "Терри Пратчетт"));
        addBook(new NewBook("Вор времени", "Терри Пратчетт"));
        addBook(new NewBook("Последний герой", "Терри Пратчетт"));
        addBook(new NewBook("Ночная стража", "Терри Пратчетт"));
        addBook(new NewBook("Пехотная баллада", "Терри Пратчетт"));
        addBook(new NewBook("Шляпа, полная неба", "Терри Пратчетт"));
        addBook(new NewBook("Держи марку!", "Терри Пратчетт"));
        addBook(new NewBook("Шмяк!", "Терри Пратчетт"));
        addBook(new NewBook("Делай деньги!", "Терри Пратчетт"));
        addBook(new NewBook("Платье цвета полуночи", "Терри Пратчетт"));
        addBook(new NewBook("Дело табак", "Терри Пратчетт"));
        addBook(new NewBook("Поддай пару!", "Терри Пратчетт"));
        addBook(new NewBook("Пастушья корона", "Терри Пратчетт"));

        users.put(1, new User(1, "Ваймс", "177"));
        users.put(2, new User(2, "Ринсвинд", "13"));
        users.put(3, new User(3, "Матушка", "1"));
        users.put(4, new User(4, "Смерть", "null"));
        users.put(5, new User(5, "Липвиг", "7"));

        reserveBook(6, new ReservationRequest(1)); // Ваймс взял "Стража! Стража!"
        reserveBook(13, new ReservationRequest(1)); // Ваймс взял "К оружию! К оружию!"
        reserveBook(0, new ReservationRequest(2)); // Ринсвинд взял "Цвет волшебства"
        reserveBook(3, new ReservationRequest(4)); // Смерть взял "Мор, ученик Смерти"
    }

    public synchronized Book addBook(NewBook nb) {
        int id = bookIdSeq.getAndIncrement();
        Book b = new Book(id, nb.getTitle(), nb.getAuthor());
        books.put(id, b);
        return b;
    }

    public synchronized Optional<Book> getBook(int id) {
        return Optional.ofNullable(books.get(id));
    }

    public synchronized List<Book> listBooks() {
        return new ArrayList<>(books.values());
    }

    public synchronized boolean deleteBook(int id) {
        return books.remove(id) != null;
    }

    public synchronized Optional<String> reserveBook(
        int bookId,
        ReservationRequest req
    ) {
        Book b = books.get(bookId);
        if (b == null) return Optional.of("not_found");
        if (b.getReservedBy() != null) return Optional.of("already_reserved");
        User u = users.get(req.getUserId());
        if (u == null) return Optional.of("user_not_found");
        b.setReservedBy(req.getUserId());
        return Optional.empty();
    }

    public synchronized Optional<String> cancelReservation(
        int bookId,
        ReservationRequest req
    ) {
        Book b = books.get(bookId);
        if (b == null) return Optional.of("not_found");
        if (b.getReservedBy() == null) return Optional.of("not_reserved");
        if (!b.getReservedBy().equals(req.getUserId())) return Optional.of(
            "forbidden"
        );
        b.setReservedBy(null);
        return Optional.empty();
    }

    public synchronized Optional<User> getUser(int id) {
        return Optional.ofNullable(users.get(id));
    }
}
