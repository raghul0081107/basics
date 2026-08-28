class Animal{
    void eat(){
        System.out.println("Dog is eating");

    }
}

class Dog extends Animal{
    void bark(){
        System.out.println("Dog is barking");
    }
}

public class Single {
    public static void main() {


        Dog ob1 = new Dog();
        ob1.bark();
    }
}
