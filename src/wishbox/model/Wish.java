package wishbox.model;

import java.io.Serializable;

public class Wish implements Serializable {
    private final String text;

    public Wish(String text) {
        this.text = text;
    }

    public String getText() { return text; }

    @Override
    public String toString() {
        return "• " + text;
    }
}
