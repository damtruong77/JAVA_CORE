package Basic;

import java.util.Scanner;

public class Bien_ToanTu {
    public static int tong(int a,int b){
        int tong;
        return tong=a+b;
    }
    public static int hieu(int a,int b){
        int hieu;
        return hieu=a-b;
    }
    public static int tich(int a,int b){
        int tich;
        return tich=a*b;
    }
    public static int thuong(int a,int b){
        int thuong;
        return thuong=a/b;
    }
    public static double chuViHinhTron(double r){
        double pi=3.14;
        double c;
        return c=2*pi*r;

    }
    public static double dienTichHinhTron(double r){
        double s;
        double pi=3.14;
        return s=pi*r*r;

    }
    public static void kTra(int n){
        if(n%2==0)
            System.out.print("Đây là số chẵn");
        else
            System.out.print("Đây là số lẻ");

        if(n%3==0 && n%5==0)
            System.out.println(", và số chia hết cho 3 và 5");
        else
            System.out.println(", và số không chia hết cho 3 và 5");
    }


    public static void main(String[] args) {
        int n;
        double r1,r2 ;
        Scanner sc=new Scanner(System.in);


        System.out.println("Nhập một số nguyên: ");
         n=sc.nextInt();
        kTra(n);

        System.out.println("Nhập bán kính tính chu vi hình tròn: ");
        r1=sc.nextDouble();
        System.out.println("Chu vi hình tròn"+chuViHinhTron(r1));

        System.out.println("Nhập bán kính tính diện tích hình tròn: ");
        r2=sc.nextDouble();
        System.out.println("Diện tích chu vi hình tròn: "+dienTichHinhTron(r2));

        System.out.println("Nhập số a: ");
        int a=sc.nextInt();
        System.out.println("Nhập số b: ");
        int b=sc.nextInt();

        System.out.println("a+b= "+tong(a,b));
        System.out.println("a-b= "+hieu(a,b));
        System.out.println("a*b= "+tich(a,b));
        System.out.println("a/b= "+thuong(a,b));
    }
}
