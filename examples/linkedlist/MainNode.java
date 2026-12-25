package examples.linkedlist;

import LinkedList.Entity;
import LinkedList.SinglyLinkedList;

class Anime extends Entity {
    public Anime(Object data) {
        super(data);
    }

    public void genre(Object data) {
        System.out.println(data);
    }
}

class Digimon extends Entity {
    public Digimon(Object data) {
        super(data);
    }

    public void aksi(Object data) {
        System.out.println(data);
    }
}

public class MainNode {
    public static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();

        Anime aku = new Anime("Digimon");
        Digimon kau = new Digimon("Omnimon");

        list.append(new Anime("Kakkoi"));
        list.append(new Digimon("Fly"));
        list.append(new Anime("Kawaii"));
        list.append(new Digimon("Roar"));
        list.removeLast();

        System.out.print("Linked list: ");
        list.printList();
        aku.genre("Tanoshii");
        kau.aksi("Blast");
    }
}
