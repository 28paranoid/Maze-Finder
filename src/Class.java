import java.util.Scanner;
class Name{
    public static void main(String args[]){
        String Name;
        int age;
        Scanner input=new Scanner(System.in);
        System.out.println("Enter your name: ");
        Name=input.nextLine();
        System.out.println("Enter your age: ");
        age=input.nextInt();
        System.out.println("Hello  "+Name+" and you have been alive for "+age+" Years");

    }
}