package com.example.middle.soap;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {"id"})
@XmlRootElement(name = "startServerRequest", namespace = "http://example.com/demo/soap")
public class StartServerRequest {
    @XmlElement(required = true) private Long id;
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
}

