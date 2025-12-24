//program is a calculator

public class Calculator{
  public int add(int a, int b){
    return a+b;
  }

  public int subtract(int a, int b){
    return a-b;
  }
  
  public int multiply(int a, int b){
    return a*b;
  }
  
  public int divide(int a, int b){
    return a/b;
  }

  public int modulo(int a, int b){
    return a%b;
  }

  public static void main(String args[]){

    int x = 8;
    int y = 4;

   Calculator myCalculator = new Calculator();

  System.out.println("Addition: " + myCalculator.add(x, y));
 
  }
}
