package asd.library.service;

import asd.library.entity.BookEntity;
import asd.library.entity.UserEntity;
import asd.library.model.Book;
import asd.library.model.NewBook;
import asd.library.model.ReservationRequest;
import asd.library.model.User;
import asd.library.repository.BookRepository;
import asd.library.repository.UserRepository;
import java.util.*;
import java.util.stream.Collectors;
import javax.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LibraryService {

    private final BookRepository bookRepo;
    private final UserRepository userRepo;

    @Autowired
    public LibraryService(BookRepository bookRepo, UserRepository userRepo) {
        this.bookRepo = bookRepo;
        this.userRepo = userRepo;
    }

    @PostConstruct
    public void init() {
        String[] titles = new String[] {
            "Цвет волшебства",
            "Безумная звезда",
            "Творцы заклинаний",
            "Мор, ученик Смерти",
            "Вещие сестрички",
            "Пирамиды",
            "Стража! Стража!",
            "Эрик",
            "Движущиеся картинки",
            "Мрачный Жнец",
            "Ведьмы за границей",
            "Мелкие боги",
            "Дамы и господа",
            "К оружию! К оружию!",
            "Роковая музыка",
            "Интересные времена",
            "Маскарад",
            "Ноги из глины",
            "Санта-Хрякус",
            "Патриот",
            "Последний континент",
            "Пятый элефант",
            "Правда",
            "Вор времени",
            "Последний герой",
            "Ночная стража",
            "Пехотная баллада",
            "Шляпа, полная неба",
            "Держи марку!",
            "Шмяк!",
            "Делай деньги!",
            "Платье цвета полуночи",
            "Дело табак",
            "Поддай пару!",
            "Пастушья корона",
        };
        for (String t : titles) {
            NewBook nb = new NewBook();
            nb.setTitle(t);
            nb.setAuthor("Терри Пратчетт");
            addBook(nb);
        }

        saveUserModel(new User(null, "Ваймс", "177"));
        saveUserModel(new User(null, "Ринсвинд", "13"));
        saveUserModel(new User(null, "Матушка", "1"));
        saveUserModel(new User(null, "Смерть", "null"));
        saveUserModel(new User(null, "Липвиг", "7"));
    }

    @Transactional
    public synchronized Book addBook(NewBook nb) {
        BookEntity e = new BookEntity();
        e.setTitle(nb.getTitle());
        e.setAuthor(nb.getAuthor());
        e = bookRepo.save(e);
        return toModel(e);
    }

    @Transactional(readOnly = true)
    public synchronized Optional<Book> getBook(int id) {
        return bookRepo.findById(id).map(this::toModel);
    }

    @Transactional(readOnly = true)
    public synchronized List<Book> listBooks() {
        return bookRepo
            .findAll()
            .stream()
            .map(this::toModel)
            .collect(Collectors.toList());
    }

    @Transactional
    public synchronized boolean deleteBook(int id) {
        if (!bookRepo.existsById(id)) return false;
        bookRepo.deleteById(id);
        return true;
    }

    @Transactional
    public synchronized Optional<String> reserveBook(
        int bookId,
        ReservationRequest req
    ) {
        Optional<BookEntity> be = bookRepo.findById(bookId);
        if (be.isEmpty()) return Optional.of("not_found");
        BookEntity b = be.get();
        if (b.getReservedBy() != null) return Optional.of("already_reserved");
        if (!userRepo.existsById(req.getUserId())) return Optional.of(
            "user_not_found"
        );
        b.setReservedBy(req.getUserId());
        bookRepo.save(b);
        return Optional.empty();
    }

    @Transactional
    public synchronized Optional<String> cancelReservation(
        int bookId,
        ReservationRequest req
    ) {
        Optional<BookEntity> be = bookRepo.findById(bookId);
        if (be.isEmpty()) return Optional.of("not_found");
        BookEntity b = be.get();
        if (b.getReservedBy() == null) return Optional.of("not_reserved");
        if (!b.getReservedBy().equals(req.getUserId())) return Optional.of(
            "forbidden"
        );
        b.setReservedBy(null);
        bookRepo.save(b);
        return Optional.empty();
    }

    @Transactional(readOnly = true)
    public synchronized Optional<User> getUser(int id) {
        return userRepo.findById(id).map(this::toModelUser);
    }

    private Book toModel(BookEntity e) {
        Book b = new Book();
        b.setId(e.getId());
        b.setTitle(e.getTitle());
        b.setAuthor(e.getAuthor());
        b.setReservedBy(e.getReservedBy());
        return b;
    }

    private User toModelUser(UserEntity e) {
        User u = new User();
        u.setId(e.getId());
        u.setName(e.getName());
        u.setTicket(e.getTicket());
        return u;
    }

    private void saveUserModel(User u) {
        UserEntity ue = new UserEntity();
        ue.setName(u.getName());
        ue.setTicket(u.getTicket());
        ue = userRepo.save(ue);
        u.setId(ue.getId());
    }
}
