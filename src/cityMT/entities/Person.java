package cityMT.entities;

public class Person implements Runnable{
    private final String name;

    public Person(String name) {
        this.name = name;
    }

    @Override
    public void run() {
        walk();
    }

    private void walk() {
        System.out.println(this.name + " walking");
    }
}
