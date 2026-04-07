package Basic;

import java.util.Scanner;

public class Mang {
    public static void nhapGiaTriMang(int []a,int n,Scanner sc ){
        for (int i = 0; i <= n - 1; i++) {
            System.out.print("a["+i+"]=");
            a[i]=sc.nextInt();

        }
    }
    public static int tongMang(int [] a,int n){
        int s=0;
        for (int i = 0; i <=n-1; i++) {
            s+=a[i];
        }
        return s;
    }
    public static int giaTriNho(int a[],int n){
        int min=a[0];
        for (int i = 1; i <n; i++) {
            if(a[i]<min)
                min =a[i];
        }
        return min;
    }

    public static int giaTriLon(int a[],int n){
        int max=a[0];
        for (int i = 1; i < n; i++) {
            if(a[i]>max)
                max=a[i];
        }
        return max;
    }

    public static int demSoChan(int[]a,int n){
        int dem=0;
        for (int i = 0; i < n; i++) {
            if(a[i]%2==0)
                dem++;
        }
        return dem;
    }

    public static void sapXepTang(int[]a,int n){
        for (int i = 0; i < n-1; i++) {
            for (int j = i+1; j <n ; j++) {
                if(a[j]<a[i]){
                    int temp=a[i];
                    a[i]=a[j];
                    a[j]=temp;
                }
            }
        }
    }

    public static int demPtuXuatHienNhieuNhat(int []a,int n){
        int dem=0;
        int giaTriDau=a[0];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if(a[i]==a[j])
                    dem++;
            }
            if(dem>giaTriDau){
                giaTriDau=a[i];
            }
        }
        return giaTriDau;
    }

    public static void sapXepGiam(int[]a,int n){
        for (int i = 0; i < n-1; i++) {
            for (int j = i+1; j <n ; j++) {
                if(a[j]>a[i]){
                    int temp=a[i];
                    a[i]=a[j];
                    a[j]=temp;
                }
            }
        }
    }
    public static int demSoLe(int[]a,int n){
        int dem2=0;
        for (int i = 0; i < n; i++) {
            if(a[i]%2!=0)
                dem2++;
        }
        return dem2;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);


        System.out.println("Nhâp số lượng mảng: ");
        int n=sc.nextInt();
        int []a=new int[n];

        System.out.println("Nhập giá trị mảng");
        nhapGiaTriMang(a,n,sc);
        System.out.println("Tổng các phần từ mảng");
        System.out.println("Tổng = "+tongMang(a,n));

        System.out.println("Giá trị nhỏ nhất trong mảng:"+giaTriNho(a,n));
        System.out.println("Giá trị lớn nhất trong mảng:"+giaTriLon(a,n));

        System.out.println("Sổ lẻ trong mảng ="+demSoLe(a,n));
        System.out.println("Sổ chan trong mảng ="+demSoChan(a,n));

        System.out.println("Giá trị xuất hiện nhiều nhất là ="+demPtuXuatHienNhieuNhat(a,n));
    }
}
