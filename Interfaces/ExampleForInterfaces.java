package Interfaces;
class mobile
{
    public void call()
    {
        System.out.println("we can call from this mobile");
    }
    public void sms()
    {
        System.out.println("we can send message from this mobile");
    }
}
interface camara
{
    public void click();
    public void record();
}
interface MusicPlayer
{
    public void play();
    public void pause();
    public void stop();
}
class SmartPhone extends mobile implements camara,MusicPlayer
{
    void videocall()
    {
        System.out.println("we can make video call in smartphone");
    }
    @Override
    public void click()
    {
        System.out.println("we can click pictures in Smartphone");
    }

    @Override
    public void record()
    {
        System.out.println("we can record the videos in the smartphone");
    }
    @Override
    public void play()
    {
        System.out.println("music starts");
    }
    public void pause()
    {
        System.out.println("music stops for a while");
    }
    public void stop()
    {
        System.out.println("music stops permanently");
    }
}
public class ExampleForInterfaces {
    public static void main(String[] args) {
        SmartPhone s=new SmartPhone();
        mobile m=s;
        m.call();
        m.sms();
        //m.play();  //not possible-only methods which are possible in mobile are called
        camara c=s;
        c.click();
        c.record();
        MusicPlayer M=s;
        M.play();
        M.pause();
        M.stop();


    }
}
