package tset2;

public class Test {
    public static void main(String[] args) {
        // 创建运动员或教练的对象
        PingPangSporter pps=new PingPangSporter("樊振东", 29);
        System.out.println(pps.getName()+", "+pps.getAge());
        pps.study();
        pps.speakEnglish();
    }
}
