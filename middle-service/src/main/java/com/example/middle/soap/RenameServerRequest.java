package com.example.middle.soap;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {"id", "newName"})
@XmlRootElement(name = "renameServerRequest", namespace = "http://example.com/demo/soap")
public class RenameServerRequest {
    @XmlElement(required = true) private Long id;
    @XmlElement(required = true) private String newName;
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNewName() { return newName; }
    public void setNewName(String newName) { this.newName = newName; }
}

