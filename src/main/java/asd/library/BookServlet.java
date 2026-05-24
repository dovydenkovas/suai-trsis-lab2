package asd.library;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class BookServlet extends javax.servlet.http.HttpServlet {

    private String bookTemplate = """
        <html>
        <head>
        <title>{title}</title>
        <body>
            <h1>Название "{title}"</h1>
            <h2>Автор {author}</h2>
            <h3>Описание</h3>
            <p>{description}</p>

            {reservation}

            <hr>
            <p>Библиотека Незримого Университета</p>
            <p><a href="/lib/lib"> <- Все книги </a></p>
        </body>
        </html>
        """;

    private String reserveForm = """
        <h2>Забронировать книгу</h2>
        <form method="post" >
          <label for="reader_name">Ваше имя </label>
          <input id="reader_nae" name="reader_name" type="text">

          <label for="ticket_number">Номер читательского билета </label>
          <input id="ticket_number" name="ticket_number" type="text">

          <button type="submit">Забронировать</button>
        </form>
        """;

    private String removeReservationForm = """
        <form method="post">
          <input type="hidden" name="title" value="{title}">
          <input type="hidden" name="author" value="{author}">
          <input type="hidden" name="action" value="remove">
          <button type="submit">Вернуть книгу</button>
        </form>
        """;

    @Override
    protected void doGet(
        HttpServletRequest request,
        HttpServletResponse response
    ) throws IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        Library library = Library.getLibrary();
        Book book = library.getBook(
            request.getParameter("title"),
            request.getParameter("author")
        );

        if (book != null && book.isValid()) {
            displayBook(response, book);
        } else {
            response.setStatus(404);
            response.getWriter().write("No such book.");
        }
    }

    private void displayBook(HttpServletResponse response, Book book)
        throws IOException {
        Library lib = Library.getLibrary();
        String page = bookTemplate
            .replace("{title}", book.getTitle())
            .replace("{author}", book.getAuthor())
            .replace("{description}", book.getDescription());

        User user = lib.getReserver(book.getId());
        if (user != null) {
            page = page.replace(
                "{reservation}",
                "<h2>Книгу читает " +
                    user.getName() +
                    "</h2>" +
                    removeReservationForm
                        .replace("{title}", book.getTitle())
                        .replace("{author}", book.getAuthor())
            );
        } else {
            page = page.replace("{reservation}", reserveForm);
        }
        response.getWriter().write(page);
    }

    @Override
    protected void doPost(
        HttpServletRequest request,
        HttpServletResponse response
    ) throws IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        Library lib = Library.getLibrary();

        Book book = lib.getBook(
            request.getParameter("title"),
            request.getParameter("author")
        );
        User user = lib.getUser(request.getParameter("reader_name"));
        response.setStatus(200);

        if (
            book.isValid() &&
            user != null &&
            user.isValid() &&
            user
                .getTicket()
                .trim()
                .equalsIgnoreCase(request.getParameter("ticket_number").trim())
        ) {
            lib.reserveBook(user.getId(), book.getId());
        } else if ("remove".equalsIgnoreCase(request.getParameter("action"))) {
            lib.removeReservation(book.getId());
        }
        displayBook(response, book);
    }

    private void process(
        HttpServletRequest request,
        HttpServletResponse response,
        String title,
        String author
    ) throws IOException {}
}
