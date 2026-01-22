package com.example.middle.soap;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {"success", "message"})
@XmlRootElement(name = "deleteServerResponse", namespace = "http://example.com/demo/soap")
public class DeleteServerResponse {
    @XmlElement(required = true) private Boolean success;
    @XmlElement(required = true) private String message;
    public Boolean getSuccess() { return success; }
    public void setSuccess(Boolean success) { this.success = success; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}

