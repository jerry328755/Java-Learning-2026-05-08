public class Person {
    private int age;
    private String name;
    public Person(int age, String name) {
        this.age = age;
        this.name = name;
    }
    public Person() {
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    /* public void keepPet(Dog dog,String something){
        System.out.println("年龄为"+age+"岁的"+name+"养了一"+dog.getColor()+"颜色的"+dog.getAge()+"岁的狗");
        dog.eat(something);
    }
    public void keepPet(Cat cat,String something){
        System.out.println("年龄为"+age+"岁的"+name+"养了一"+cat.getColor()+"颜色的"+cat.getAge()+"岁的狗");
        cat.eat(something);
    } */
    public void keepPet(Animal a,String something){
        if(a instanceof Dog dog){
            System.out.println("年龄为"+age+"岁的"+name+"养了一"+dog.getColor()+"颜色的"+dog.getAge()+"岁的狗");
            dog.eat(something);
        }else if(a instanceof Cat cat){
            System.out.println("年龄为"+age+"岁的"+name+"养了一"+cat.getColor()+"颜色的"+cat.getAge()+"岁的猫");
            cat.eat(something);
        }else{
            System.out.println("无效输入");
        }
    }
}
