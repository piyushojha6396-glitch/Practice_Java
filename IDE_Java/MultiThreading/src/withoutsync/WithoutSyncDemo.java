//package withoutsync;
//
//public class BankAccount{
//    int balance=10000;
//    public void withdraw(int amount){
//        if(balance>=amount){
//            //System.out.println("Withdraw Successful");
//            System.out.println(Thread.currentThread().getName()+" is going to withdraw Rs "+amount);
//            try {
//                Thread.sleep(100);
//            }
//            catch (InterruptedException e) {
//                System.out.println("Thread interrupted");
//            }
//            balance=balance-amount; // critical section
//            System.out.println(Thread.currentThread().getName()+" completed withdraw:  Remaining bal = Rs"+balance);
//        }
//        else{
//            System.out.println("Not enough balance for "+Thread.currentThread().getName());
//        }
//    }
//}
//
//class Person extends Thread{
//    BankAccount account;
//    Person(String name,BankAccount account){
//        super(name);
//        this.account=account;
//    }
//    @Override
//    public void run() {
//        account.withdraw(5000);
//    }
//}
//public class WithoutSyncDemo {
//    public static void main(String[] args) {
//        BankAccount account = new BankAccount();
//        Person p1 = new Person("P1",account); //t1
//        Person p2 = new Person("P2",account); //t2
//        p1.start();
//        p2.start();
//    }
//}
