package Basic;

import java.util.Scanner;

public class VongLap {
    public static void in1den100 (int n){
        System.out.println("IN RA TỪ 1 ĐẾN "+n);
        for (int i = 1; i <= n; i++) {
            System.out.print(i+"\t");
        }
        System.out.println("");
    }
    public static void inSoChan(int n){
        System.out.println("CÁC SỐ CHẴN");
        for (int i = 1; i < n; i++) {
            if(i%2==0)
                System.out.print(i+"\t");
        }
    }

    public static int tong(int n){
        int s=0;
        for (int i = 1; i <= n; i++) {
            s+=i;
        }
        return s;
    }

    public static void bangCuuChuong(int a){
            for (int j = 1; j <=10 ; j++) {
                System.out.println(a+"x"+j+ "="+(a*j));
            }

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Nhập mốt số nguyên: ");
        int n=sc.nextInt();

        in1den100(n);
        inSoChan(n);

        System.out.println("Tổng = "+tong(n));

        System.out.println("Nhập bảng cửu chương từ 1-9 ");
        int a=sc.nextInt();
        bangCuuChuong(a);
    }
}
