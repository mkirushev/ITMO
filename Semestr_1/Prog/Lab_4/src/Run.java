package src;

import java.util.ArrayList;
import java.util.List;

import src.people.Emotion;
import src.people.Human;
import src.people.Group;
import src.people.Dialogue;
import src.place.ActionType;
import src.place.Place;

public class Run {
    public static void main(String[] args) {
        List<Place> kitchenRoutes = new ArrayList<>();
        List<Place> babyRoomRoutes = new ArrayList<>();
        List<Place> stadionRoutes = new ArrayList<>();
        List<Place> windowRoutes = new ArrayList<>();
        List<Place> outRoutes = new ArrayList<>();
        List<Place> cinemaRoutes = new ArrayList<>();

        Place kitchen = new Place("кухня", kitchenRoutes, List.of(ActionType.GO));
        Place babyRoom = new Place("десткая", babyRoomRoutes, List.of(ActionType.GO, ActionType.WATCH, ActionType.OPEN_DOOR));
        Place stadion = new Place("стадион", stadionRoutes, List.of(ActionType.GO));
        Place window = new Place("окно", windowRoutes, List.of(ActionType.WATCH, ActionType.GO));
        Place out = new Place("улица", outRoutes, List.of(ActionType.GO, ActionType.PLAY, ActionType.FIGHT));
        Place cinema = new Place("кино", cinemaRoutes, List.of(ActionType.GO));


        kitchenRoutes.add(babyRoom);
        babyRoomRoutes.addAll(List.of(window, kitchen));
        stadionRoutes.addAll(List.of(cinema, out));
        windowRoutes.add(babyRoom);
        outRoutes.addAll(List.of(kitchen, stadion, cinema));
        cinemaRoutes.addAll(List.of(stadion, out));


        Human betan = new Human("Бетан", kitchen, Emotion.ANGRY);
        Human mom = new Human("мама", out, null);
        Human dad = new Human("папа", out, null);
        Group momAndDad = new Group("мама и папа", out, List.of(mom, dad));
        Human bosse = new Human("Боссе", out, null);
        Human baby = new Human("малыш", babyRoom, null);
        Human pelle = new Human("Пелле", kitchen, null);
        Human krister = new Human("Кристер", out, null);
        Human gunilla = new Human("Гунилла", out, null);
        Group guys = new Group("Ребята", out, List.of(krister, gunilla));

        System.out.println(betan.getEmotionMessage());
        System.out.println(momAndDad.move(cinema));
        System.out.println(bosse.move(stadion));
        System.out.println(baby.action(ActionType.OPEN_DOOR, kitchen));
        Dialogue dialog_1 = betan.talkTo(pelle);
        dialog_1.getDialogueMessage();
        System.out.println(baby.hear(dialog_1));
        System.out.println(baby.move(window));
        System.out.println(baby.action(ActionType.WATCH, out));
        System.out.println(guys.action(ActionType.PLAY, out));
        System.out.println(guys.action(ActionType.FIGHT, out));
    }
}