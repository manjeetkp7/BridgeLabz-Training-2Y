package Lab_Practice.Linked_List;

import java.util.LinkedList;

public class rough {
    public static void main(String[] args){
        LinkedList<Integer> list = new LinkedList<>();
        list.add(106);
        list.add(5);
        list.add(6);
        System.out.println(list);
        for(int i=0;i<list.size();i++){
            System.out.println(list.get(i));
        }

    }
}
