package src.people;

public enum Emotion {
    ANGRY,
    BORED;

    @Override
    public String toString() {
        if (this == ANGRY) {
            return "злой";
        } else {
            return "добрый";
        }
    }
}