package org.example.designsplitwise.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "user_group")
public class Group extends BaseModel {
    private String name;
    private String description;
    @ManyToOne
    @JoinColumn(name = "admin_id")
    private User admin;
    @ManyToMany
    private List<User> members;
    @OneToMany(mappedBy = "group")
    private List<Expense> expenses;
}
