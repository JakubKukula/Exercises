package java_study.day25.exercises.w3;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Member {

    private String name;
    private final int uniqueNumber;
    private static int numberOfMembers = 1;

    private List<Item> itemList = new ArrayList<>();

    public Member(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        this.name = name;
        this.uniqueNumber = numberOfMembers;
        numberOfMembers++;
    }

    public boolean borrow(Item item) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null");
        }
        if (itemList.contains(item)){
            return true;
        }
        if (item.assignTo(this)) {
            itemList.add(item);
            return true;
        }
        return false;
    }

    public boolean returnItem(Item item) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null");
        }
        if (itemList.contains(item)) {
            itemList.remove(item);
            item.returnItem(this);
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

    public static int getNumberOfMembers() {
        return numberOfMembers;
    }

    public List<Item> getItemList() {
        return new ArrayList<>(itemList);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Member member)) return false;
        return uniqueNumber == member.uniqueNumber;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(uniqueNumber);
    }

    @Override
    public String toString() {
        return name + " " + uniqueNumber;
    }
}
