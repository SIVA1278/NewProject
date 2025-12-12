class T1 extends Thread{
    public void run(){
        for(int i=1; i<=30;i+=3){
            System.out.print(i+" ");

            try {
                Thread.sleep(200);
            }catch (Exception e){}
        }
    }
}
class T2 extends Thread{
    public void run(){
        for(int i=2; i<=30;i+=3){
            System.out.print(i+" ");

            try {
                Thread.sleep(100);
            }catch (Exception e){}

        }
    }
}
class T3 extends Thread{
    public void run(){
        for(int i=3; i<=30;i+=3){
            System.out.print(i+" ");

            try {
                Thread.sleep(50);
            }catch (Exception e){}



        }

    }

}
public class Threadss {

    public static void main(String[] args) {

        new T1().start();
        new T2().start();
        new T3().start();
    }
}
