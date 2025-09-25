package coom.pluralsight;

public class MathApplication {
    public static void main(String[] args) {
 int bobSalary=40000;
 int garySalary=67000;
 int highestSalary=Math.max(67000,40000);
        System.out.println("The highest salary is  "+highestSalary);

        int carPrice=48841;
        int truckPrice=59680;
      int smallestVariable=Math.min(48841,59680);
        System.out.println("The smallest price is "+smallestVariable);

double Radius=7.25;
double variable=5.0;
double circleRadius=Math.PI* Radius* Radius;
double squareRoot= Math.sqrt(variable);
        System.out.println(circleRadius);
        System.out.println(squareRoot);

        int point1=5;
        int point2=10;
        int point3=85;
        int point4=50;
        int distance1= 5-10;
        int distance2= 85-50;
        System.out.println(distance1);
        System.out.println(distance2);

      double negValue=-3.8;
        System.out.println(Math.abs(negValue));


        int Number1=0;
        int Number2=1;
        double randomNumber=Math.random();
        System.out.println("The random number generated is  "+randomNumber);

int days =24;
int hours=24;
int minutes=60;
int minutes_a_day=(minutes*hours);
        System.out.println("There are " +minutes_a_day+ " minutes in a day");











    }
}
