package org.project4.core.domain;

public class Book {
    private Long id;
    private String name;

    public Book(){

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
        System.out.println("ID set to : " + id);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
        System.out.println("Name set to : " + name);
    }
}
