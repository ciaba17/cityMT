package cityMT.entities;

public class Person implements Runnable{
    private final String name;

    Person(String name) {
        this.name = name;
    }

    @Override
    public void run() {
        walk();
    }

    private void walk() {

    }


}
