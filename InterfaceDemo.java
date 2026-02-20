interface Animal {
    // An interface can have abstract methods (implicitly public and abstract)
    void sound(); 
    // An interface can have constant fields (implicitly public, static, and final)
    String TYPE = "Vertebrate"; 
}

//  Implement the interface
// The 'implements' keyword is used to implement an interface
class Dog implements Animal {
    // Provide the implementation for the abstract method 'sound'
    @Override
    public void sound() {
        System.out.println("The dog barks: Woof Woof");
    }
    
    // You can also add other methods specific to the class
    public void fetch() {
        System.out.println("The dog fetches the ball.");
    }
}

// Create a main class to run the program
public class InterfaceDemo {
    public static void main(String[] args) {
        // Create an instance of the implementing class
        Dog myDog = new Dog();
        
        // Call the method defined in the interface
        myDog.sound(); 
        
        // Access the constant field from the interface
        System.out.println("Type of animal: " + Animal.TYPE); 
        
        // Call a method specific to the Dog class
        myDog.fetch(); 
        
        // You can also reference the object using the interface type
        Animal anotherAnimal = new Dog();
        anotherAnimal.sound();
        // anotherAnimal.fetch(); // This would cause a compile error because fetch() is not in the Animal interface
    }
}
