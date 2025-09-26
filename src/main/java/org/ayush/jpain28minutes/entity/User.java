package org.ayush.jpain28minutes.entity;

import jakarta.persistence.*;
import org.ayush.jpain28minutes.consts.Tag;
import org.hibernate.annotations.DialectOverride;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import java.util.List;

@Entity
@SQLDelete(sql = "update user set is_deleted=true where id =?")
@Where(clause = "is_deleted=false")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    @Enumerated(value = EnumType.STRING)
    private Tag tag;

    private List<String> stringLists;

    private boolean is_deleted;
    public Long getId() {
        return id;
    }

    public List<String> getStringLists() {
        return stringLists;
    }

    public void setStringLists(List<String> stringLists) {
        this.stringLists = stringLists;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", tag=" + tag +
                ", stringLists=" + stringLists +
                ", is_deleted=" + is_deleted +
                '}';
    }

    public Tag getTag() {
        return tag;
    }

    public void setTag(Tag tag) {
        this.tag = tag;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean isIs_deleted() {
        return is_deleted;
    }

    public void setIs_deleted(boolean is_deleted) {
        this.is_deleted = is_deleted;
    }
}
