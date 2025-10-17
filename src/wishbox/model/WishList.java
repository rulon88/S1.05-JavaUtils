package wishbox.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.time.format.DateTimeFormatter;

public class WishList implements Serializable {
    private final String name;
    private final List<Wish> wishes = new ArrayList<>();
    private final LocalDateTime createdAt = LocalDateTime.now();

    public WishList(String name) {
        this.name = name;
    }

    public void addWish(Wish wish) { wishes.add(wish); }

    public String getName() { return name; }

    public List<Wish> getWishes() { return wishes; }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        StringBuilder sb = new StringBuilder();
        sb.append(" Wish List: ").append(name)
                .append("\nCreated: ").append(createdAt).append("\n\n");
        for (Wish w : wishes) sb.append(w).append("\n");
        return sb.toString();
    }
}
