public class Demo {

    public static void main(String[] args) throws InterruptedException {
        

       final employee in = new employee(10);

        Thread t1 = new Thread(() -> methodA(in));
        Thread t2 = new Thread(() -> methodB(in));

        t1.start();
         t1.join();
        t2.start();

       
        t2.join();
    }

    private static void methodA(employee in){
        System.out.println("Changed");
        in.marks = 12;
    }

    private static void methodB(employee in){
        System.out.println(in.marks);
    }


    public static class employee{
        int marks ;

        public employee(int marks){
            this.marks = marks;
        }
    }

}
