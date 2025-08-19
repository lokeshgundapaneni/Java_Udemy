package Inheritance;
class Tv
{
    void SwitchOn()
    {
        System.out.println("switching on the Tv");
    }
    void changeChannel()
    {
        System.out.println("changing the channel on the tv");
    }
}
class SmartTv extends Tv
{
    @Override
    void SwitchOn()
    {
        System.out.println("switching on the SmartTv");
    }
    @Override
    void changeChannel()
    {
        System.out.println("changing the channel in smartTv");
    }
    void browse()
    {
        System.out.println("browsing on smartTv");
    }
}
public class MethodOverriding {
    public static void main(String[] args) {
    SmartTv st=new SmartTv();
    st.SwitchOn();
    st.changeChannel();
    st.browse();
        System.out.println();
    Tv t=new Tv();
    t.SwitchOn();
    t.changeChannel();
        System.out.println();
    Tv T=new SmartTv();
    T.SwitchOn();
    T.changeChannel();
    }
}
