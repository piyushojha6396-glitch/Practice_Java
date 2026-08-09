import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        try {
            System.out.println("Welcome to rehman dekaait garage");

            // Customer details
            System.out.println("Enter customer name: ");
            String name= sc.nextLine();

            System.out.println("Enter customer car Number: ");
            String carNumber= sc.nextLine();

            System.out.println("Enter car Type");
            String carType= sc.nextLine();

            Customer customer= new Customer(name,carNumber,carType);

            // Available Service
            Service[] services={
                    new Service(1,"Car Wash",300),
                    new Service(2, "Oil Chanage", 400),
                    new Service(3,"Brake Check",150),
                    new Service(4,"Coolant Chng",500),
                    new Service(5,"Full Service", 10000),

            };
            boolean[] selected= new boolean[services.length];

            // Service selection
            while(true){
                System.out.println("\n 🚗 Available Services: ");
                for (Service s: services) {
                    System.out.println(s.getId()+". "+ s.getName()+" - "+s.getPrice());

                }
                System.out.println("0. Generate Bill");
                System.out.println("Selected Services ID: ");
                int choice = sc.nextInt();

                if(choice<0 || choice>services.length){
                    throw new Exception("Invalid service selection");
                }


                if (choice==0){
                    int total = BillCalculator.calculateTotal(services,selected);


                    // final billing...
                    System.out.println("\n----------------Final Billing--------------------");
                    System.out.println("Customer: "+ customer.getCustomerName());
                    System.out.println("Car Number: "+ customer.getCarNumber());
                    System.out.println("Car Type: "+ customer.getCarType());
                    System.out.println("\n Services Availed:");

                    for(int i=0;i<selected.length;i++){
                        if(selected[i]){
                            System.out.println("- "+services[i].getName()+": rupees"+ services[i].getPrice());

                        }
                    }
                    System.out.println("-----------------------------------");
                    System.out.println("Total Amount: "+ total);
                    System.out.println("Thank you! Visit Again 🚗");
                    break;

                }

                System.out.println("Services Added: "+ services[choice-1].getName());
                selected[choice-1]=true;

            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
