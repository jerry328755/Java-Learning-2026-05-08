package tset2;

public class PingPangCoach extends Coach implements English{

    public PingPangCoach() {
    }

    public PingPangCoach(String name, int age) {
        super(name, age);
    }

    @Override
    public void teach() {
        // TODO Auto-generated method stub
        System.out.println("乒乓球教练在教如何打乒乓球");
    }

    @Override
    public void speakEnglish() {
        // TODO Auto-generated method stub
        System.out.println("乒乓球教练在说英语");
    }
    
}
