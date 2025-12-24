package main.java.changes;

import java.util.LinkedList;
import java.util.List;

public class ChangeLists {

    public static void showListContents(List l) {
        for (Object obj : l) {
            System.out.println("> " + obj);
        }
    }

    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        ll.add("One");
        ll.add("Two");
        ll.add("Three");
        ll.add(1234L);

        System.out.println(ll.get(3));
        showListContents(ll);
    }
}
