package asd.library;

public class User {

    private Integer user_id;
    private String name;
    private String ticket;

    public User(Integer user_id, String name, String ticket) {
        this.user_id = user_id;
        this.name = name;
        this.ticket = ticket;
    }

    public Integer getId() {
        return user_id;
    }

    public String getName() {
        return name;
    }

    public String getTicket() {
        return ticket;
    }

    public boolean isValid() {
        return name != null && ticket != null;
    }

    @Override
    public String toString() {
        return "(" + name + ", " + ticket + ')';
    }
}
