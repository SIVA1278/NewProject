import java.util.Scanner;

interface Taxable{
    double salesTax=0.07;
    double incomeTax=0.105;

     double calTax();
        }

class Employee implements Taxable{

    int empId;
    String name;
    double salary;

    Employee(int empId,String name,double salary){

        this.empId=empId;
        this.name=name;
        this.salary=salary;
    }
    @Override
    public double calTax(){
        double Yearsalary=salary*12;
        return Yearsalary*incomeTax;

    }
}

class Product implements Taxable{
    int pid;
    double price;
    int quantity;

    Product(int pid,double price,int quantity){

        this.pid=pid;
        this.price=price;
        this.quantity=quantity;
    }

    @Override
    public double calTax() {
        return price*salesTax;

    }
    }

public class DriverMain {

    public static void main(String[] args) {

        Scanner tex=new Scanner(System.in);
        System.out.println("Enter Employee id : ");
        int id =tex.nextInt();
        System.out.println("Enter Employee Name : ");
        String nam=tex.next();
        System.out.println("Enter Employee Salary : ");
        double sal=tex.nextDouble();

        Employee EMP=new Employee(id,nam,sal);
        double incometexs=EMP.calTax();

        Scanner SAL=new Scanner(System.in);
        System.out.println("Enter Product id : ");
        int pid =SAL.nextInt();
        System.out.println("Enter product price : ");
        double Price=SAL.nextDouble();
        System.out.println("Enter Quantity: ");
        int quantity=SAL.nextInt();

        Product PRD=new Product(pid,Price,quantity);
        double Saless=PRD.calTax();

        System.out.println("Income tax :" + incometexs);
        System.out.println("sales tax : "+ Saless);

    }
}
