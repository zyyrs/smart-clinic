package com.clinic.entity;

import jakarta.persistence.*;

@Entity
public class Prescription {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    private Appointment appointment;

    @Column(length=2000)
    private String content;

    // getters/setters
    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}
    public Appointment getAppointment(){return appointment;}
    public void setAppointment(Appointment appointment){this.appointment=appointment;}
    public String getContent(){return content;}
    public void setContent(String content){this.content=content;}
}
