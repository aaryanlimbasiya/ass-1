git remote add origin https://github.com/aaryanlimbasiya/ass-1.gitpackage EI_Assignment_DesignPatterns.behavioura;

public class ObserverDemo {
    public static void main(String[] args) {
        Newsletter newsletter = new Newsletter();

        User alice = new User("Alice");
        User bob = new User("Bob");

        newsletter.subscribe(alice);
        newsletter.subscribe(bob);

    newsletter.publish("Welcome to the Monthly Tech Newsletter!");
    // Second use case: publish another message
    newsletter.publish("Don't miss our special edition next week!");
    }
}

