package DSAwithJAVA;
import java.util.*;
public class PrintPattern {
    public static void Hollow_Renctuglar(int totalRow,int TotlColm){
        for(int i=1;i<=totalRow;i++){
            for(int j=1;j<=TotlColm;j++){
                if(i==1||i==totalRow||j==1||j==TotlColm){
                    System.out.print("*");
                }
                else
                    System.out.print(" ");
            }
            System.out.println();
        }
    }
    public static void printPyramid1(int row){
        for(int i=1;i<=row;i++){
            for(int j=1;j<=row-i;j++) {
                System.out.print(" ");
            }
                for (int k = 1; k<=i; k++) {
                    System.out.print("*");
                }
            System.out.println();
            }


        }
        public static void printPyramid2(int row){
        for(int i=1;i<=row;i++){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        }
        public static void printPyramid3(int row){
        for(int i=0;i<row;i++){
            for(int j=0;j<row-i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        }
        public static void printPyramid4(int row){
        for(int i=0;i<row;i++){
            for(int j=0;j<i;j++){
                System.out.print(" ");
            }
            for(int k=0;k<row-i;k++){
                System.out.print("*");
            }
            System.out.println();
        }
        }
        public static void printPyramid5(int row){
        int count=1;
        for(int i=1;i<=row;i++){
            for(int j=0;j<row-i;j++){
                System.out.print(" ");
            }
            for(int k=0;k<count;k++){
                System.out.print("*");
            }
            System.out.println();
            count=count+2;
        }
        }

    public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
int x=sc.nextInt();
//int y=sc.nextInt();
//printPyramid(x);
        printPyramid5(x);
    }
}
