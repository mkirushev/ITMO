package src.place;

import src.people.BePeople;

public record Action(BePeople people, ActionType type, Place place) {
    public String getMessage() {
        if (type == ActionType.WATCH) {
            return people.getName() + " осмотрел " + place.getName();
        } else if (type == ActionType.OPEN_DOOR) {
            return people.getName() + " открыл дверь в " + place.getName();
        } else if (type == ActionType.GO) {
            return people.getName() + " пошёл в " + place.getName();
        } else if (type == ActionType.PLAY) {
            return people.getName() + " играют";
        } else if (type == ActionType.FIGHT) {
            return  people.getName() + " дерутся";
        } else {
            return "Ошибка компиляции";
        }
    }
}
