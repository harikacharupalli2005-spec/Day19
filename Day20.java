import java.util.Scanner;

public class Day20 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
        int y=sc.nextInt();
        int sp=6;
        int jp=5;
        double total1=x*(0.5)*(sp);
        double total2=y*(0.4)*jp;
        double total=total1+total2;
        System.out.printf("%.2f",total);
    }
}
/* 
senior salary(x)=200
junior salary(y)=100
senior players(sp)=6
junior players(jp)=5
50% of 200=100 => 6*100=600
40% of 100=40 =>5*40=200
total=600+200 => 800
*/