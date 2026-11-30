package java_study.day25.exercises.w3;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Library {

    private List<Member> memberList = new ArrayList<>();
    private List<Item> itemList = new ArrayList<>();

    public Set<Member> whoRentSomething() {
        Set<Member> result = new HashSet<>();
        for (Member member : memberList) {
            if (!member.getItemList().isEmpty()) {
                result.add(member);
            }
        }
        return result;
    }

    public List<Item> availableItem() {
        List<Item> result = new ArrayList<>();
        for (Item item : itemList) {
            if (item.isAvailable()) {
                result.add(item);
            }
        }
        return result;
    }

    public double calculatePenaltyLate(Member member, int days) {
        double sum = 0;
        for (Item item : member.getItemList()) {
            sum += item.penaltyLate(days);
        }
        return sum;
    }

    public boolean rentItem(Item item, Member member) {
        if (!itemList.contains(item)) {
            return false;
        }
        if (!memberList.contains(member)) {
            return false;
        }
        if (member.borrow(item)) {
            return true;
        }
        return false;
    }

    public boolean returnItem(Item item, Member member) {
        if (!itemList.contains(item)) {
            return false;
        }
        if (member.returnItem(item)) {
            return true;
        }
        return false;
    }

    public boolean addMember(Member member) {
        if (member == null) {
            throw new IllegalArgumentException("Member cannot be null");
        }
        if (!memberList.contains(member)) {
            memberList.add(member);
            return true;
        }
        return false;
    }

    public boolean deleteMember(Member member) {
        if (member == null) {
            throw new IllegalArgumentException("Member cannot be null");
        }
        if (memberList.contains(member)) {
            memberList.remove(member);
            return true;
        }
        return false;
    }

    public void addItem(Item item) {
        itemList.add(item);
    }

    public void deleteItem(Item item) {
        if (!itemList.contains(item)) {
            System.out.println(item + " do not exist in library");
        } else {
            itemList.remove(item);
        }
    }

    public List<Member> getMemberList() {
        return new ArrayList<>(memberList);
    }

    public List<Item> getItemList() {
        return new ArrayList<>(itemList);
    }

    @Override
    public String toString() {
        return memberList + " " + itemList;
    }
}
