package src.people;

import src.place.Place;
import src.place.Action;
import src.place.ActionType;

import java.util.ArrayList;
import java.util.List;

public abstract sealed class BePeople permits Group, Human{
    private final String name;
    private Place place;

    public BePeople(String name, Place place) {
        this.name = name;
        this.place = place;
    }

    public String getName() {
        return name;
    }

    public Place getPlace() {
        return place;
    }

    public String move(Place placeToGo) {
        if (place.canGo(placeToGo) == true) {
            this.place = placeToGo;
            Action action = new Action(this, ActionType.GO, placeToGo);
            return action.getMessage();
        } else {
            return "В это место нельзя пройти";
        }
    }
    
    public String action(ActionType actionType, Place actionplace) {
        if (place.canDo(actionType) == true) {
            Action action = new Action(this, actionType, actionplace);
            return action.getMessage();
        } else {
            return "Действие сделать нельзя";
        }
    }

    public Dialogue talkTo(BePeople people) {
        List<BePeople> members = new ArrayList<>();
        members.add(this);
        if (people instanceof Human) {
            members.add(people);
        } else if (people instanceof Group group) {
            for (Human human: group.getMembers()) {
                members.add(human);
            }
        }
        Dialogue dialogue = new Dialogue(members);
        return dialogue;
    }
}
