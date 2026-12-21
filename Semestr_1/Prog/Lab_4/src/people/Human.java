package src.people;

import src.place.Place;

final public class Human extends BePeople{
    private Emotion emotion;

    public Human(String name, Place place, Emotion emotion) {
        super(name, place);

        this.emotion = emotion;
    }

    public Emotion getEmotion() {
        return emotion;
    }

    public String hear(Dialogue dialogue) {
        if (dialogue.canBeHeared(this) == true) {
            return this.getName() + " подслушал разговор " + dialogue.getMembers();
        } else {
            return "Диалог не удалось услышать";
        }
    }

    public String getEmotionMessage() {
        return this.getName() + " имеет насторение " + this.emotion.toString();
    }

    @Override
    public String toString() {
        return this.getName();
    }
}
