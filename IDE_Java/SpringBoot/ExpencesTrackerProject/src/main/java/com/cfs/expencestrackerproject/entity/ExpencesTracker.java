package com.cfs.expencestrackerproject.entity;

import jakarta.persistence.*;
import lombok.Setter;

/*
create table expense_table(
ID int primary key,
DATE date not null,
Description varchar(30) not null,
Amount double not null
);
 */
@Entity
@Table(name="expense_table")
public class ExpencesTracker {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Integer ID;

    @Setter
    @Column(nullable = false, length = 30)
    private String Description;


    @Setter
    @Column(nullable = false)
    private String DATE;

    @Setter
    @Column(nullable = false)
    private Double amount;

    public ExpencesTracker(){

    }

    public ExpencesTracker(Integer ID, String DATE, String Description, Double amount) {
        this.ID = ID;
        this.Description = Description;
        this.DATE = DATE;
        this.amount = amount;
    }

    public Integer getId() {
        return ID;
    }

    public void setId(Integer ID) {
        this.ID = ID;
    }



    public String getDescription() {
        return Description;
    }


    public String getDATE() {
        return DATE;
    }

    public Double getAmount() {
        return amount;
    }

}
