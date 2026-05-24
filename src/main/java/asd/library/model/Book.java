package asd.library.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.net.URI;
import java.time.OffsetDateTime;
import java.util.*;
import java.util.Objects;
import javax.annotation.Generated;

/**
 * Book
 */

public class Book {

    private Integer id;

    private String title;

    private String author;

    private Integer reservedBy;

    public Book() {
        super();
    }

    /**
     * Constructor with only required parameters
     */
    public Book(Integer id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    public Book id(Integer id) {
        this.id = id;
        return this;
    }

    /**
     * Book identifier
     * @return id
     */
    @NotNull
    @Schema(
        name = "id",
        description = "Book identifier",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    @JsonProperty("id")
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Book title(String title) {
        this.title = title;
        return this;
    }

    /**
     * Get title
     * @return title
     */
    @NotNull
    @Schema(name = "title", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("title")
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Book author(String author) {
        this.author = author;
        return this;
    }

    /**
     * Get author
     * @return author
     */
    @NotNull
    @Schema(name = "author", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("author")
    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Book reservedBy(Integer reservedBy) {
        this.reservedBy = reservedBy;
        return this;
    }

    /**
     * User ID who reserved the book, null if free
     * @return reservedBy
     */

    @Schema(
        name = "reservedBy",
        description = "User ID who reserved the book, null if free",
        requiredMode = Schema.RequiredMode.NOT_REQUIRED
    )
    @JsonProperty("reservedBy")
    public Integer getReservedBy() {
        return reservedBy;
    }

    public void setReservedBy(Integer reservedBy) {
        this.reservedBy = reservedBy;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Book book = (Book) o;
        return (
            Objects.equals(this.id, book.id) &&
            Objects.equals(this.title, book.title) &&
            Objects.equals(this.author, book.author) &&
            Objects.equals(this.reservedBy, book.reservedBy)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, title, author, reservedBy);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class Book {\n");
        sb.append("    id: ").append(toIndentedString(id)).append("\n");
        sb.append("    title: ").append(toIndentedString(title)).append("\n");
        sb.append("    author: ").append(toIndentedString(author)).append("\n");
        sb.append("    reservedBy: ")
            .append(toIndentedString(reservedBy))
            .append("\n");
        sb.append("}");
        return sb.toString();
    }

    /**
     * Convert the given object to string with each line indented by 4 spaces
     * (except the first line).
     */
    private String toIndentedString(Object o) {
        if (o == null) {
            return "null";
        }
        return o.toString().replace("\n", "\n    ");
    }
}
