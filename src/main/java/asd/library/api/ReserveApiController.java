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
public class ReserveApiController implements ReserveApi {

    private final NativeWebRequest request;
    private final asd.library.service.LibraryService svc;

    @Autowired
    public ReserveApiController(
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
    public ResponseEntity<ReservationResponse> cancelReservation(
        Integer bookId,
        @RequestBody ReservationRequest reservationRequest
    ) {
        Optional<String> err = svc.cancelReservation(
            bookId,
            reservationRequest
        );
        if (err.isEmpty()) {
            return ResponseEntity.ok(
                new ReservationResponse(true, "Cancelled")
            );
        }
        String e = err.get();
        if (
            e.equals("not_found") || e.equals("user_not_found")
        ) return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        if (e.equals("not_reserved")) return new ResponseEntity<>(
            HttpStatus.BAD_REQUEST
        );
        if (e.equals("forbidden")) return new ResponseEntity<>(
            HttpStatus.BAD_REQUEST
        );
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    @Override
    public ResponseEntity<ReservationResponse> reserveBook(
        Integer bookId,
        @RequestBody ReservationRequest reservationRequest
    ) {
        Optional<String> err = svc.reserveBook(bookId, reservationRequest);
        if (err.isEmpty()) return ResponseEntity.ok(
            new ReservationResponse(true, "Reserved")
        );
        String e = err.get();
        if (
            e.equals("not_found") || e.equals("user_not_found")
        ) return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        if (e.equals("already_reserved")) return new ResponseEntity<>(
            HttpStatus.BAD_REQUEST
        );
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }
}
