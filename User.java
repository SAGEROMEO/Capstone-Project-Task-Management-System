import java.util.Objects;

public record User(int id, String name) {
    public User {
        assert name != null && !name.isBlank() : "User name must not be null or blank";

    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        } else if (o instanceof User) {
            User u = (User) o;
            return this.id == u.id;
        } else {
            return false;
        }
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.id});
    }

    public String toString() {
        return "User{id=" + this.id + ", name='" + this.name + "'}";
    }
}
