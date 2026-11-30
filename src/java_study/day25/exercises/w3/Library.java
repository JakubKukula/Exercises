package java_study.day25.exercises.w3;

import java.util.ArrayList;
import java.util.List;

public class Library {

    private List<Member> memberList = new ArrayList<>();
    private List<Item> itemList = new ArrayList<>();

    public List<Member> whoRentSomething() {
        List<Member> result = new ArrayList<>();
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
            System.out.println(item + " do not exist in library");
            return false;
        }
        if (!memberList.contains(member)) {
            System.out.println("Member do not attend to our Library");
            return false;
        }
        if (item.isAvailable()) {
            if (member.addItem(item)) {
                item.setAvailable(false);
                return true;
            }
        }
        return false;
    }

    public boolean refoundItem(Item item, Member member) {
        if (!itemList.contains(item)) {
            return false;
        }
        if (!member.refoundItem(item)) {
            item.setAvailable(true);
            return true;
        }
        return false;
    }

    public void addMember(Member member) {
        if (!member.isAttendToLibrary()) {
            memberList.add(member);
            member.setAttendToLibrary(true);
        } else {
            System.out.println(member + " attend to another library");
        }
    }

    public void deleteMember(Member member) {
        if (!member.isAttendToLibrary()) {
            System.out.println(member + " do not attend to any library");
        } else {
            memberList.remove(member);
            member.setAttendToLibrary(false);
        }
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
