package classroom;

import java.util.Scanner;

class first{
    String name;
    int rollno;

    void print(){
        System.out.println(name + " " + rollno);
    }
}

public class student {
    public static void main(String[] args) {
        first s1 = new first();
        Scanner sc = new Scanner(System.in);
        s1.name = sc.nextLine();
        s1.rollno = sc.nextInt();

        s1.print();
    }
}
