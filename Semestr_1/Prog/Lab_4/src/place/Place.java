package src.place;
import java.util.List;

public class Place {
    private final String name;
    private List<Place> placesToGo;
    private List<ActionType> actions;   

    public Place(String name, List<Place> placesToGo, List<ActionType> actions) {
        this.name = name;
        this.placesToGo = placesToGo;
        this.actions = actions;
    }

    public String getName() {
        return name;
    }

    public boolean canGo(Place place) {
        return placesToGo.contains(place);
    }

    public boolean canDo(ActionType action) {
        return actions.contains(action);
    }
}
