package asd.library;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.Vector;

class Library {

    private static Library library = null;

    private Vector<Book> books;
    private Vector<User> users;
    // ID пользователя: список забронированных книг
    private Hashtable<Integer, ArrayList<Integer>> reservation;

    private Library() {
        books = new Vector<>();
        books.add(new Book(0, "Цвет волшебства", "Терри Пратчетт"));
        books.add(new Book(1, "Безумная звезда", "Терри Пратчетт"));
        books.add(new Book(2, "Творцы заклинаний", "Терри Пратчетт"));
        books.add(new Book(3, "Мор, ученик Смерти", "Терри Пратчетт"));
        books.add(new Book(4, "Вещие сестрички", "Терри Пратчетт"));
        books.add(new Book(5, "Пирамиды", "Терри Пратчетт"));
        books.add(new Book(6, "Стража! Стража!", "Терри Пратчетт"));
        books.add(new Book(7, "Эрик", "Терри Пратчетт"));
        books.add(new Book(8, "Движущиеся картинки", "Терри Пратчетт"));
        books.add(new Book(9, "Мрачный Жнец", "Терри Пратчетт"));
        books.add(new Book(10, "Ведьмы за границей", "Терри Пратчетт"));
        books.add(new Book(11, "Мелкие боги", "Терри Пратчетт"));
        books.add(new Book(12, "Дамы и господа", "Терри Пратчетт"));
        books.add(new Book(13, "К оружию! К оружию!", "Терри Пратчетт"));
        books.add(new Book(14, "Роковая музыка", "Терри Пратчетт"));
        books.add(new Book(15, "Интересные времена", "Терри Пратчетт"));
        books.add(new Book(16, "Маскарад", "Терри Пратчетт"));
        books.add(new Book(17, "Ноги из глины", "Терри Пратчетт"));
        books.add(new Book(18, "Санта-Хрякус", "Терри Пратчетт"));
        books.add(new Book(19, "Патриот", "Терри Пратчетт"));
        books.add(new Book(20, "Последний континент", "Терри Пратчетт"));
        books.add(new Book(21, "Пятый элефант", "Терри Пратчетт"));
        books.add(new Book(22, "Правда", "Терри Пратчетт"));
        books.add(new Book(23, "Вор времени", "Терри Пратчетт"));
        books.add(new Book(24, "Последний герой", "Терри Пратчетт"));
        books.add(new Book(25, "Ночная стража", "Терри Пратчетт"));
        books.add(new Book(26, "Пехотная баллада", "Терри Пратчетт"));
        books.add(new Book(27, "Шляпа, полная неба", "Терри Пратчетт"));
        books.add(new Book(28, "Держи марку!", "Терри Пратчетт"));
        books.add(new Book(29, "Шмяк!", "Терри Пратчетт"));
        books.add(new Book(30, "Делай деньги!", "Терри Пратчетт"));
        books.add(new Book(31, "Платье цвета полуночи", "Терри Пратчетт"));
        books.add(new Book(32, "Дело табак", "Терри Пратчетт"));
        books.add(new Book(33, "Поддай пару!", "Терри Пратчетт"));
        books.add(new Book(34, "Пастушья корона", "Терри Пратчетт"));

        users = new Vector<>();
        users.add(new User(0, "Ваймс", "177"));
        users.add(new User(1, "Ринсвинд", "13"));
        users.add(new User(2, "Матушка", "1"));
        users.add(new User(3, "Смерть", "null"));
        users.add(new User(4, "Липвиг", "7"));

        reservation = new Hashtable<>();
        for (User user : users) {
            reservation.put(user.getId(), new ArrayList<>());
        }

        reserveBook(0, 6); // Ваймс взял "Стража! Стража!"
        reserveBook(0, 13); // Ваймс взял "К оружию! К оружию!"
        reserveBook(1, 0); // Ринсвинд взял "Цвет волшебства"
        reserveBook(3, 3); // Смерть взял "Мор, ученик Смерти"
    }

    public static Library getLibrary() {
        if (library == null) {
            library = new Library();
        }
        return library;
    }

    public void addBook(String title, String author) {
        Integer id = 1;
        if (!books.isEmpty()) {
            id = books.get(books.size() - 1).getId() + 1;
        }

        books.add(new Book(id, title, author));
    }

    public void removeBook(Book book) {
        books.remove(book);

        for (ArrayList<Integer> list : reservation.values()) {
            list.remove(book.getId());
        }
    }

    public Book getBook(String title, String author) {
        for (Book book : books) {
            if (
                book.getTitle().equalsIgnoreCase(title) &&
                book.getAuthor().equalsIgnoreCase(author)
            ) {
                return book;
            }
        }
        return null;
    }

    public Book getBookById(Integer id) {
        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }

    public Vector<Book> getBooks() {
        return books;
    }

    public User getUser(String name) {
        for (User user : users) {
            if (user.getName().equalsIgnoreCase(name)) {
                return user;
            }
        }
        return null;
    }

    public void reserveBook(Integer userId, Integer bookId) {
        if (reservation.containsKey(userId)) {
            ArrayList<Integer> userBooks = reservation.get(userId);
            if (!userBooks.contains(bookId)) {
                userBooks.add(bookId);
            }
        }
    }

    public User getReserver(Integer bookId) {
        if (bookId == null) {
            return null;
        }

        for (Integer userId : reservation.keySet()) {
            ArrayList<Integer> userBooks = reservation.get(userId);
            if (userBooks != null && userBooks.contains(bookId)) {
                return users.get(userId);
            }
        }
        return null;
    }

    public void removeReservation(Integer bookId) {
        for (Map.Entry<
            Integer,
            ArrayList<Integer>
        > entry : reservation.entrySet()) {
            ArrayList<Integer> userBooks = entry.getValue();
            if (userBooks != null && userBooks.contains(bookId)) {
                userBooks.remove(bookId);
            }
        }
    }
}
