package tset2;

public abstract class Sporter extends Person{
    public Sporter(String name, int age) {
        super(name, age);
    }
    public Sporter() {
    }
    public abstract void study();//为什么要定义为抽象的?因为下面的运动员的行为不一样
    
}
