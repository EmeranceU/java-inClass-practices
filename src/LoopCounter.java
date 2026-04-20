import java.util.Scanner;

public class LoopCounter {
    public static void main(String[] args){
        oop person = new oop("Eme" ,16 ,"female");

        person.message();
        person.Gender();

        Scanner scanner = new Scanner(System.in);
        System.out.println("provide your name :");
        String name= scanner.next();
        System.out.println("Welcome, " + name);



//        System.out.println(countEvenNumbers(1,10));

    }
//    public static void countUp(int start , int end){
//        for(int i = start ; i <= end; i++){
//            System.out.println(i + " ");
//        }
//    }
//    public static void countdown(int start , int end){
//        if (start < end){
//            System.out.println("");
//        }else{
//            for(int i = start ; i <= end; i--){
//                System.out.println(i + " ");
//            }
//        }
//
//    }
//    public static int countEvenNumbers(int start , int end){
//        int count=0;
//        for(int i = start ; i <= end; i++){
//            if(i%2 == 0){
//                count++;
//            }
//        }
//        return count;
// }

}

