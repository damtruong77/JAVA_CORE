package Basic;

import java.util.Scanner;

public class DieuKien {
    public static void xepHang(float diem){
        if(diem<5)
            System.out.println("Học sinh yếu");
        else if (diem>=5&&diem<=6.4)
            System.out.println("Học sinh trung bình");
        else if (diem>=6.5&&diem<8)
            System.out.println("Học sinh khá");
        else
            System.out.println("Học sinh giỏi");
    }
    public static void main(String[] args) {
        float diem;
        Scanner sc=new Scanner(System.in);

        System.out.println("Nhập số điểm: ");
         diem=sc.nextFloat();

        System.out.println("=====Xếp loại học sinh=====");
        xepHang(diem);
    }
}
