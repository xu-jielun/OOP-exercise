import java.util.Scanner;

public class baitap {
    public static void main(String[] args) {

        while(true){
            Scanner scanner = new Scanner(System.in);
            System.out.println("Nhap vao 1 so: ");
        try{
        int so = scanner.nextInt();
        System.out.println ("Ban da nhap: " + so);
        scanner.close();
        break;
        } catch(Exception e){
            System.out.println("Pls input again");
        }
    }
        

        
    }
}
