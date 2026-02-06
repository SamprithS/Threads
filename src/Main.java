public class Main {
    public static void main(String[] args){
        NumberThread t1 = new NumberThread("thread 1");
        NumberThread t2 = new NumberThread("thread 2");

        t1.start();
        t2.start();
    }

}