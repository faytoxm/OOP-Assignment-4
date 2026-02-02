package model;
import exceptions.InvalidDataException;
import interfaces.Workable;

public class Veterinarian extends Person implements Workable {
    private String specialization;

    public Veterinarian(int id, String name, String spec) throws InvalidDataException {
        super(id, name);
        setSpecialization(spec);
    }

    public void setSpecialization(String spec) throws InvalidDataException {
        if (spec == null || spec.isEmpty()) throw new InvalidDataException("Specialization cannot be null");
        this.specialization = spec;
    }

    @Override
    public String getDescription() {
        return specialization;
    }

    @Override
    public void performDuty() {
        System.out.println("Vet" + getName() + "is treating an animal");
    }
}