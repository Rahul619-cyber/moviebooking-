import java.util.*;
class viewer{
    String name, pass, status;
    int ticket, price;
    viewer(String name,String pass){
        this.name = name;
        this.pass = pass;
        this.ticket = 0;
        this.price = 0;
    }
}
public class Main{
    static Scanner sc=new Scanner(System.in);
    static ArrayList<viewer> viewers = new ArrayList<viewer>();
    static int TicketCount = 30;
    static void Approval(){
        boolean f=true;
        int i=0;
        for(viewer view: viewers)
        {
            if(view.status.equals("pending"))
            {
                f=false;
                i++;
                view.status = "conformed";
            }
        }
        if(f==false){
            System.out.println(" "+i+" - conformed tickets ....");
        }
        else{
            System.out.println("No conformed tickets available ....");
        }
    }
    static void ConformTicket(){
        boolean f=true;
        for(viewer view: viewers)
        {
            if(view.status.equals("conformed"))
            {
                f=false;
                System.out.println("viewer name : "+view.name);
                System.out.println("viewer ticket : "+view.ticket);
                System.out.println("viewer price : "+view.price);
                System.out.println("viewer status : "+view.status);
                System.out.println();    
            }
        }
        if(f){
            System.out.println("No conformed tickets available ....");
        }
    }
    static void Report(){
        for(viewer view: viewers)
        {
            System.out.println("viewer name : "+view.name);
            System.out.println("viewer ticket : "+view.ticket);
            System.out.println("viewer price : "+view.price);
            System.out.println("viewer status : "+view.status);
            System.out.println();
        }
    }
    static void cashier(){
        while(true){
            System.out.println("1.Approval\n2.Conform ticket\n3.Report\n4.exit");
            System.out.print("Enter a choice : ");
            int n=sc.nextInt();
            if(n==1)
                Approval();
            else if(n==2)
                ConformTicket();
            else if(n==3)
                Report();
            else{
                break;
            }
        }
    }
    static void signup(){
        System.out.print("Enter your name : ");
        String name=sc.next();
        System.out.print("Enter your pass : ");
        String pass=sc.next();
        viewer v=new viewer(name,pass);
        viewers.add(v);
        System.out.println("your id is : "+(viewers.size()+100));
    }
    static void checkTicket(){
        System.out.println("No of tickets available : "+TicketCount);
    }
    static void bookTicket(viewer person){
        System.out.print("Enter no.of tickets : ");
        int ticket=sc.nextInt();
        if(TicketCount>=ticket)
        {
            System.out.println("payable Amt : "+(ticket*150));
            System.out.print("Enter payable Amt : ");
            int price=sc.nextInt();
            TicketCount -= ticket;
            person.ticket = ticket;
            person.price = ticket*150;
            person.status = "pending";
            System.out.println("Your ticket has booked successfully ...");
        }
        else{
            System.out.println("Not available tickets...");
        }
        
    }
    static void cancelTicket(viewer person){
        System.out.print("Do you wanna cancel Your...\n say => (yes/no) : ");
        String check=sc.next();
        if(check.equals("yes"))
        {
            TicketCount+=person.ticket;
            person.ticket = 0;
            person.price = 0;
            person.status = "canceled";
            System.out.println("Your ticket has canceled successfully ...");
        }
        else{
            System.out.println("Not available tickets...");
        }
    }
    static void status(viewer person){
        System.out.println("viewer name : "+person.name);
        System.out.println("viewer ticket : "+person.ticket);
        System.out.println("viewer price : "+person.price);
        System.out.println("viewer status : "+person.status);
    }
    static void viewerDetails(viewer person){
        while(true){
            System.out.println("1.check ticket\n2.book ticket\n3.cancel ticket\n4.status\n5.exit");
            System.out.print("Enter a choice : ");
            int n=sc.nextInt();
            if(n==1)
                checkTicket();
            else if(n==2)
                bookTicket(person);
            else if(n==3)
                cancelTicket(person);
            else if(n==4)
                status(person);
            else{
                break;
            }
        }
    }
    static void signin(){
        System.out.print("Enter your Id : ");
        int id=sc.nextInt();
        System.out.print("Enter your pass : ");
        String pass=sc.next();
        viewer person=viewers.get(id-101);
        if(person.pass.equals(pass))
        {
            System.out.println("Login successfully....");
            viewerDetails(person);
        }
        else{
            System.out.println("Invalid Id / pass");
        }
    }
    static void viewer(){
        while(true){
            System.out.println("1.signup\n2.signin\n3.exit");
            System.out.print("Enter a choice : ");
            int n=sc.nextInt();
            if(n==1)
                signup();
            else if(n==2)
                signin();
            else{
                break;
            }
        }
    }
    public static void main (String[] args) {
        while(true){
            System.out.println("1.cashier\n2.viewer\n3.exit");
            System.out.print("Enter a choice : ");
            int n=sc.nextInt();
            if(n==1)
                cashier();
            else if(n==2)
                viewer();
            else{
                System.out.println("Thank for Comming ...");
                break;
            }
        }
    }
}