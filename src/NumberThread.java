public class NumberThread extends Thread{
    private String threadName;

    public NumberThread(String threadName)
    {
        this.threadName = threadName;
    }

    @Override
    public void run(){
        for(int i=0; i<=5; i++)
        {
            System.out.println(threadName + " : " + i);
            try{
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted");
            }
        }
    }



}
