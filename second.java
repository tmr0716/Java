// Make a program that prints the table of a number that is input by the user.
import java.util.Scanner;
class Table{
    int n;
    public void Input(){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a number: ");
        n = s.nextInt();
    }
    public void Output(){
        System.out.println("Table of "+(n)+" is:");
        for(int i=1; i<=10; i++){
            System.out.println(n+" * "+i+" = "+(n*i));
        }
    }
}
public class second{
    public static void main(String[] args){
        Table t = new Table();
        t.Input();
        t.Output();
    }
}