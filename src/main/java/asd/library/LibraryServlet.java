package asd.library;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class LibraryServlet extends javax.servlet.http.HttpServlet {

    private String allBooksTemplate = """
        <html>
        <head>
        <title>Книги</title>
        <body>
        <h2>Список книг</h2>

        <table>
            <thead>
                <tr>
                    <th>Книга</th>
                    <th>Автор</th>
                    <th>Кто читает</th>
                    <th>Удалить</th>
                </tr>
            </thead>
            <tbody>


            {books}

            </tbody>
        </table>

            <h3>Добавить новую книгу в библиотеку</h3>
            <form method="post">
              <label for="title">Название</label>
              <input id="title" name="title" type="text">

              <label for="author">Автор</label>
              <input id="author" name="author" type="text">

              <button type="submit">Добавить книгу</button>
            </form>

            <hr>
            <p>Библиотека Незримого Университета</p>
        </body>
        </html>
        """;

    @Override
    protected void doGet(
        HttpServletRequest request,
        HttpServletResponse response
    ) throws IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        Library lib = Library.getLibrary();
        displayAllBooks(response);
    }

    private void displayAllBooks(HttpServletResponse response)
        throws IOException {
        Library lib = Library.getLibrary();
        response.setStatus(200);
        String books = "";
        for (Book b : lib.getBooks()) {
            books += """
                <tr>
                    <td>
                    <a href=/lib/book?title=%s&author=%s>%s</a></td>
                    <td>%s</td>
                    <td>%s</td>
                    <td>
                        <form method="post">
                            <input type="hidden" name="action" value="remove">
                            <input type="hidden" name="bookId" value="%d">
                            <button type="submit" class="del-btn">Удалить</button>
                        </form>
                    </td>
                </tr>
                """.formatted(
                URLEncoder.encode(b.getTitle(), StandardCharsets.UTF_8),
                URLEncoder.encode(b.getAuthor(), StandardCharsets.UTF_8),
                b.getTitle(),
                b.getAuthor(),
                lib.getReserver(b.getId()),
                b.getId()
            );
        }
        response.getWriter().write(allBooksTemplate.replace("{books}", books));
    }

    @Override
    protected void doPost(
        HttpServletRequest request,
        HttpServletResponse response
    ) throws IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        Library lib = Library.getLibrary();
        response.setStatus(200);

        if ("remove".equalsIgnoreCase(request.getParameter("action"))) {
            Book book = lib.getBookById(
                Integer.parseInt(request.getParameter("bookId").trim())
            );
            lib.removeBook(book);
        } else {
            lib.addBook(
                request.getParameter("title"),
                request.getParameter("author")
            );
        }
        displayAllBooks(response);
    }

    private void process(
        HttpServletRequest request,
        HttpServletResponse response,
        String title,
        String author
    ) throws IOException {}
}
