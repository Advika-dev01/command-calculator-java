
import java.util.Scanner;

class Calculator{
    public int ADD(int a,int b) {return a + b; }
    public int SUB(int a,int b) {return a - b; }
    public int MUL(int a,int b) {return a * b; }
    public int MOD(int a,int b) {return a % b; }
    public int POW(int a,int b) {return (int)Math.pow(a,b); }
}
class CommandProcessor{
     public void Process(String str){
         try{
             Calculator calc = new Calculator();
             String[] data = str.split(" ");
             if (data.length != 3) {
                 System.out.println("Invalid input ");
                 return;
             }
             String command = data[0];
             int N1 = Integer.parseInt(data[1]);
             int N2 = Integer.parseInt(data[2]);
             int result;

             switch (command) {
                 case "ADD":
                     result = calc.ADD(N1, N2);
                     break;
                 case "SUB":
                     result = calc.SUB(N1, N2);
                     break;
                 case "MUL":
                     result = calc.MUL(N1, N2);
                     break;
                 case "MOD":
                     result = calc.MOD(N1, N2);
                     break;
                 case "POW":
                     result = calc.POW(N1, N2);
                     break;
                 default:
                     throw new IllegalArgumentException("Invalid command");

             }
             System.out.println("Result " + result);
         }catch (NumberFormatException e){
             System.out.println("Invalid Input");
         }catch (IllegalArgumentException  e){
             System.out.println(e.getMessage());
         }
     }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CommandProcessor command = new CommandProcessor();
        System.out.println("enter command eg: 'ADD 10 20 ");
        System.out.println("enter EXIT to stop.....");
        while (true){
            String str = sc.nextLine();
            if(str.equalsIgnoreCase("EXIT")) break;

            command.Process(str);
        }
        System.out.println("closed....");
    }
}
