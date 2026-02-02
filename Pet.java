package model;
import exceptions.InvalidDataException;

public class Pet {
    private int petId;
    private String name;
    private int age;

    public Pet(int petId, String name, int age) throws InvalidDataException {
        setPetId(petId);
        setName(name);
        setAge(age);
    }

    public void setPetId(int petId) throws InvalidDataException {
        if (petId < 0) throw new InvalidDataException("ID must be positive");
        this.petId= petId;
    }

    public void setName(String name) throws InvalidDataException {
        if (name == null || name.trim().isEmpty()) throw new InvalidDataException("Pet name cannot be empty");
        this.name = name;
    }

    public void setAge(int age) throws InvalidDataException {
        if (age < 0) throw new InvalidDataException("Pet age cannot be negative");
        this.age= age;
    }

    @Override
    public String toString() {
        return "Pet [ID=" + petId + "Name=" + name + "Age=" + age + "]";
    }
}