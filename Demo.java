import java.util.Scanner;

class Demo {
    public static void main (String args[]){
            Scanner input = new Scanner(System.in);

            int[] ar = new int[];

            for(int i=0;i<10;i++){
                System.out.print("Enter number 1:");
                ar[i] = input.nextInt();
            }

            int total = 0;

            for(int i=0;i<10; i++){
                total +=ar[i];
            }
            System.out.println("Total:"+total);
    }
}
