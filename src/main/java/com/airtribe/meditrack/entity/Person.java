package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.interfaces.Searchable;
import com.airtribe.meditrack.util.Validator;

/**
 * Abstract Person class extending MedicalEntity.
 * Represents shared attributes and behaviors of human entities (Doctors, Patients).
 * Demonstrates inheritance, constructor chaining, encapsulation, and Searchable interface.
 */
public abstract class Person extends MedicalEntity implements Searchable<Person> {
    private static final long serialVersionUID = 1L;

    protected String name;
    protected int age;
    protected String gender;
    protected String contactNumber;
    protected String email;

    // Default constructor
    public Person() {
        super();
        this.name = "Unknown";
        this.age = 0;
        this.gender = "Unspecified";
        this.contactNumber = "0000000000";
        this.email = "unknown@meditrack.com";
    }

    // Single-arg constructor delegating via constructor chaining
    public Person(String id) {
        super(id);
    }

    // Chained constructor with full arguments
    public Person(String id, String name, int age, String gender, String contactNumber, String email) {
        this(id); // Calls Person(String id) -> super(id)
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.contactNumber = contactNumber;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        Validator.validateStringNotEmpty(name, "Person Name");
        this.name = name;
        touch();
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        Validator.validateAge(age);
        this.age = age;
        touch();
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        Validator.validateStringNotEmpty(gender, "Gender");
        this.gender = gender;
        touch();
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        Validator.validatePhone(contactNumber);
        this.contactNumber = contactNumber;
        touch();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        Validator.validateEmail(email);
        this.email = email;
        touch();
    }

    @Override
    public void validate() {
        Validator.validateStringNotEmpty(name, "Name");
        Validator.validateAge(age);
        Validator.validatePhone(contactNumber);
        Validator.validateEmail(email);
    }

    @Override
    public boolean matches(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) return true;
        String lower = keyword.toLowerCase().trim();
        return (getId() != null && getId().toLowerCase().contains(lower)) ||
               (name != null && name.toLowerCase().contains(lower)) ||
               (email != null && email.toLowerCase().contains(lower)) ||
               (contactNumber != null && contactNumber.contains(lower)) ||
               String.valueOf(age).equals(lower);
    }
}
