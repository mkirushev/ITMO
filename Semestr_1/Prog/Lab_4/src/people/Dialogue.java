package src.people;

import java.util.List;

public class Dialogue {
    private List<BePeople> members;

    public Dialogue(List<BePeople> members) {
        this.members = members;
    }

    public boolean canBeHeared(BePeople listener) {
        if (listener.getPlace().canGo(members.getFirst().getPlace())) {
            return true;
        } else {
            return false;
        }
    }

    public List<BePeople> getMembers() {
        return members;
    }

    public String getDialogueMessage() {
        return this.getMembers() + "общаются";
    }
}
