import java.util.Scanner;
    class Calculater{
        int add(int i,int j){
            int a =i+j;
            return a;

        }
        int multiply(int w,int e){
            int r =w*e;
            return r;

        }
        int square(int m){
            int b =m*m;
            return b;

        }

    }


public class Question5{

    public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    int num1 =3;
    int num2 =4;
    int num3 =5;
    int num4 =7;
    int num5 =8;
    
    Calculater object = new Calculater();
    int p =object.multiply(num1,num2);
    int q = object.multiply(num3,num4);
    int r =object.add(p,q);
    int s =object.square(r);

    System.out.println("(3*4+5*7)^2 = "+s);

    int t =object.add(num2,num4);
    int u =object.add(num1,num5);
    int v =object.square(t);
    int w =object.square(u);
    int x =object.add(v,w);

    System.out.println("(4+7)^2 +(8+3)^2 = "+x);


    }
}
