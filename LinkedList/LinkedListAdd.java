import java.util.LinkedList;

public class LinkedListAdd{
    public static void main(String[] args) {
        LinkedList<Integer> friend = new LinkedList<Integer>();
        friend.addLast(15);
        friend.add(12);
        friend.add(13);
        friend.add(14);
                friend.addFirst(11);


        friend.removeLast();
        friend.removeFirst();

        System.out.println("first : " + friend.getFirst());//15  if remove method is not there 11
        System.out.println("Last : " + friend.getLast());//13     14

    }
}