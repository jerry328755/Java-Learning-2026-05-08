package tset2;

public class PingPangSporter extends Sporter implements English{
    
    public PingPangSporter(String name, int age) {
        super(name, age);
    }

    public PingPangSporter() {
    }

    @Override
    public void study() {
        // TODO Auto-generated method stub
        System.out.println("乒乓球运动员在学习如何打乒乓球");
        
    }

    @Override
    public void speakEnglish() {
        // TODO Auto-generated method stub
        System.out.println("乒乓球运动员在说英语");
        
    }
    
}
