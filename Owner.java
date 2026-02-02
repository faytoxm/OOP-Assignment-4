package model;
import exceptions.InvalidDataException;

public class Owner extends Person {
    private String phone;
    private int numberOfPets;

    public Owner(int id, String name, String phone, int numberOfPets) throws InvalidDataException {
        super(id, name);
        setPhone(phone);
        setNumberOfPets(numberOfPets);
    }

    public void setPhone(String phone) throws InvalidDataException {
        if (phone == null || phone.isEmpty()) throw new InvalidDataException("Phone required.");
        this.phone = phone;
    }

    public void setNumberOfPets(int num) throws InvalidDataException {
        if (num < 0) throw new InvalidDataException("Pets count cannot be negative.");
        this.numberOfPets = num;
    }
    public String getPhone() { return this.phone; }
    public int getNumberOfPets() { return this.numberOfPets; }

    @Override
    public String getDescription() {
        return "Owner | Contact: " + phone + " | Pets: " + numberOfPets;
    }
}