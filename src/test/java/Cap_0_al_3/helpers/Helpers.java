package Cap_0_al_3.helpers;

public class Helpers {

    public void sleepSeconds(int seconds){
        try{
            Thread.sleep(seconds*1000);
        }catch (InterruptedException e){
            // Todo Auto-generated catch block
            e.printStackTrace();
        }

    }

}
