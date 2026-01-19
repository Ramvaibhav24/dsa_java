package oops;
//import java.util.*;
public class countbits{
    public static int count(int n){
        int ct=0;
        for(int i=n;i>0;i=i/2){
            if(i%2==1){
                ct++;
            }
        }
        return ct;
    }
    public static void main(String[] args) {
       // Scanner sc=new Scanner(System.in);
        int a=108;
        System.out.println(count(a));
    }
    
}
