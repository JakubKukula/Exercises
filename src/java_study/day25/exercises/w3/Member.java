package java_study.day25.exercises.w3;

import java.util.ArrayList;
import java.util.List;

public class Member {

    private String name;
    private final int uniqueNumber;
    private boolean attendToLibrary = false;
    private static int numberOfMembers = 1;

    private List<Item> itemList = new ArrayList<>();

    public Member(String name) {
        this.name = name;
        this.uniqueNumber = numberOfMembers;
        numberOfMembers++;
    }

    public boolean addItem(Item item) {
        if (itemList.size() == 3) {
            return false;
        }
        itemList.add(item);
        return true;
    }

    public boolean refoundItem(Item item) {
        if (itemList.contains(item)) {
            itemList.remove(item);
            return true;
        }
        return false;
    }

    public String getName() {
        return name;
    }

    public int getUniqueNumber() {
        return uniqueNumber;
    }

    public boolean isAttendToLibrary() {
        return attendToLibrary;
    }

    public void setAttendToLibrary(boolean attendToLibrary) {
        this.attendToLibrary = attendToLibrary;
    }

    public static int getNumberOfMembers() {
        return numberOfMembers;
    }

    public List<Item> getItemList() {
        return new ArrayList<>(itemList);
    }

    @Override
    public String toString() {
        return name + " " + uniqueNumber;
    }
}
