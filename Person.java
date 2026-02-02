package model;
import exceptions.InvalidDataException;

public abstract class Person {
    private int id;
    private String name;

    public Person(int id, String name) throws InvalidDataException {
        setId(id);
        setName(name);
    }

    public void setId(int id) throws InvalidDataException {
        if (id <= 0) throw new InvalidDataException("ID must be positive.");
        this.id = id;
    }

    public void setName(String name) throws InvalidDataException {
        if (name == null || name.isEmpty()) throw new InvalidDataException("Name cannot be empty.");
        this.name = name;
    }

    public int getId() { return id; }
    public String getName() { return name; }

    public abstract String getDescription();

    public String getInfo() {
        return "ID: " + id + ", Name: " + name;
    }
}