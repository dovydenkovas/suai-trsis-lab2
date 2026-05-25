package asd.library.api;

import asd.library.model.Book;
import asd.library.model.NewBook;
import asd.library.model.ReservationRequest;
import asd.library.model.ReservationResponse;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import javax.annotation.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("${openapi.uULibrary.base-path:}")
public class BooksApiController implements BooksApi {

    private final NativeWebRequest request;
    private final asd.library.service.LibraryService svc;

    @Autowired
    public BooksApiController(
        NativeWebRequest request,
        asd.library.service.LibraryService svc
    ) {
        this.request = request;
        this.svc = svc;
    }

    @Override
    public Optional<NativeWebRequest> getRequest() {
        return Optional.ofNullable(request);
    }

    @Override
    public ResponseEntity<Book> addBook(@RequestBody NewBook newBook) {
        Book b = svc.addBook(newBook);
        return new ResponseEntity<>(b, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<Void> deleteBook(Integer bookId) {
        boolean ok = svc.deleteBook(bookId);
        return ok
            ? new ResponseEntity<>(HttpStatus.NO_CONTENT)
            : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @Override
    public ResponseEntity<Book> getBook(Integer bookId) {
        return svc
            .getBook(bookId)
            .map(ResponseEntity::ok)
            .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @Override
    public ResponseEntity<List<Book>> listBooks() {
        return ResponseEntity.ok(svc.listBooks());
    }
}
