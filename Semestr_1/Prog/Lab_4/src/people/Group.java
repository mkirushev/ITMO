package src.people;

import java.util.List;

import src.place.Place;

final public class Group extends BePeople {
    private List<Human> members;
    
    public Group(String name, Place place, List<Human> members) {
        super(name, place);

        this.members = members;
    }

    public List<Human> getMembers() {
        return members;
    }
}
