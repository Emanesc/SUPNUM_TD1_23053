package com.example.middle.soap;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {"status"})
@XmlRootElement(name = "getServerStatusResponse", namespace = "http://example.com/demo/soap")
public class GetServerStatusResponse {
    @XmlElement(required = true) private Boolean status;
    public Boolean getStatus() { return status; }
    public void setStatus(Boolean status) { this.status = status; }
}

