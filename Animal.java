public class Animal {
    private String name = "";


    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }

    public Animal(){
        System.out.println("My Animal name is "+name);
    }
    public Animal(String name){
        this.name = name;
    }

    public void eat(){
        System.out.println(name+" is Eating");
    }
    public void makeNoise(){
        System.out.println(name+" Makes noise");
    }
    public void sleep(){
        System.out.println(name+" is Sleeping");
    }
    public void roam(){
        System.out.println(name+" is Roaming");
    }
}

