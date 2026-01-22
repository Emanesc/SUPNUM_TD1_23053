package com.example.middle.soap;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {"name", "status"})
@XmlRootElement(name = "createServerRequest", namespace = "http://example.com/demo/soap")
public class CreateServerRequest {
    @XmlElement(required = true) private String name;
    @XmlElement(required = true) private Boolean status;
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Boolean getStatus() { return status; }
    public void setStatus(Boolean status) { this.status = status; }
}

