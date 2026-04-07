package OOP;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        Student An= new Student();
        An.dtb= 3.5f;
        An.hoVaTen="Tran Thanh An";
        An.tuoi=5;

        System.out.println("Tên: "+An.hoVaTen);
        System.out.println("Tuổi: "+An.tuoi);
        System.out.println("Điểm trung bình: "+An.dtb);
        An.hoc();

        System.out.println("Nhập số lượng mảng: ");
        int n=sc.nextInt();
        Student []a=new Student[n];

        for (int i = 0; i < a.length; i++) {
            a[i]= new Student();
            System.out.println("Nhập thông tin học sinh thứ "+(i+1));
            sc.nextLine();
            System.out.println("Nhập họ và tên:");
            a[i].hoVaTen=sc.nextLine();
            System.out.println("Nhập tuổi:");
            a[i].tuoi=sc.nextInt();
            System.out.println("Nhập DTB:");
            a[i].dtb=sc.nextFloat();

        }

        for (int i = 0; i < a.length; i++) {
            System.out.println("Học sinh thứ "+i);
            System.out.println(a[i].hoVaTen);
            System.out.println(a[i].tuoi);
            System.out.println(a[i].dtb);
        }
    }
}
