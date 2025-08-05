public class Cat extends Animal{
    public Cat(){}

    public Cat(String name){
        super(name);
    }

    public void jump(){
        System.out.println(getName()+" is jumping....!");
    }

    public void MakeNoise(){
        System.out.println(getName()+" says meow meow..");
    }

}
