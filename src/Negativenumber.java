import java.util.Scanner;
public class Negativenumber {
    public static void main(String[] args){
        Scanner obj=new Scanner(System.in);
        System.out.println("enter n: ");
        int n=obj.nextInt();
        if(n<0){
            System.out.println("negative number");
        }else {
            for (int i = 0; i < n; i++) {
                System.out.println("number is:" + i);
            }
        }
    }
}
