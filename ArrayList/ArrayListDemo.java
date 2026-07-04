package ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListDemo {
    static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>(10);
//
//        list.add(1);
//        list.add(1);
//        list.add(1);
//        list.add(1);
//        list.add(1);
//        list.add(1);
//        list.add(1);

        for (int i = 0; i <5 ; i++) {
            list.add(sc.nextInt());
        }

        for (int i = 0; i <list.size(); i++) {
            System.out.println(list.get(i));
        }
        System.out.print(list);


    }
}
