package com.airtribe.meditrack.criteria;

import com.airtribe.meditrack.enums.Specialization;

public class DoctorSearchCriteria {

    private Integer id;
    private String name;
    private Specialization specialization;

    // Constructors
    public DoctorSearchCriteria() {}

    public DoctorSearchCriteria(Integer id, String name, Specialization specialization) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
    }

    // Getters & Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Specialization getSpecialization() {
        return specialization;
    }

    public void setSpecialization(Specialization specialization) {
        this.specialization = specialization;
    }
}