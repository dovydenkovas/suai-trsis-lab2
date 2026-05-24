package asd.library;

import java.util.Objects;

public class Book {

    private Integer book_id;
    private String title;
    private String author;

    private String loremIpsum = """
        <p>
        Lorem ipsum dolor sit amet, consectetur adipiscing elit. Ut mattis ipsum a pulvinar fermentum. Fusce vitae aliquet ligula. Suspendisse leo turpis, mattis eu nunc vel, imperdiet ultrices sem. Vestibulum vulputate id mauris sit amet consectetur. Vestibulum ac pellentesque elit, sit amet finibus magna. Mauris accumsan lobortis pellentesque. Aenean semper diam ante, non tempus ex mollis eu. Fusce id lorem nec lacus dignissim varius ac in orci. Nam vulputate tempus tincidunt. Nulla facilisi.
        </p>
        <p>
        Class aptent taciti sociosqu ad litora torquent per conubia nostra, per inceptos himenaeos. Donec hendrerit, nunc ut ornare bibendum, diam ligula semper dui, sit amet bibendum metus mauris eget justo. Fusce lacinia sem quis erat elementum, vel dapibus purus maximus. Suspendisse accumsan porta magna non sollicitudin. Curabitur tincidunt justo molestie, lacinia libero vel, pellentesque erat. In scelerisque, nunc eget facilisis malesuada, mi sapien euismod nisi, a venenatis nulla ipsum in quam. Donec ac nunc sit amet eros rutrum tempus ac id nisl. Mauris sed congue urna, a porta velit. Aenean at cursus libero. Nullam tristique non nisi at commodo. Cras fringilla erat ac libero egestas mollis. Aliquam sit amet feugiat sapien, ut convallis ligula.
        </p>
        <p>
        Proin dictum euismod quam, sit amet mollis metus volutpat eleifend. Phasellus fringilla nisi ante, sed aliquet ex semper eget. Quisque placerat hendrerit quam id maximus. Lorem ipsum dolor sit amet, consectetur adipiscing elit. Aenean arcu magna, facilisis quis porttitor ut, vulputate in nisl. In dictum posuere turpis, pretium tincidunt leo hendrerit at. Etiam scelerisque finibus consequat. Etiam ut sapien pulvinar, tempus lorem eget, vehicula odio. Duis congue elementum consectetur. In vel ipsum bibendum, consequat risus quis, condimentum augue.
        </p>
            """;

    public Book(Integer book_id, String title, String author) {
        this.book_id = book_id;
        this.title = title;
        this.author = author;
    }

    public Integer getId() {
        return book_id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getDescription() {
        return loremIpsum;
    }

    public boolean isValid() {
        return title != null && author != null;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book)) return false;
        Book that = (Book) o;
        return (
            Objects.equals(title, that.title) &&
            Objects.equals(author, that.author)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.title, this.author);
    }

    @Override
    public String toString() {
        return "(" + title + ", " + author + ')';
    }
}
