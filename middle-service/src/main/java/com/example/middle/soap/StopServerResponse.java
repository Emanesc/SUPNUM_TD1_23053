package com.example.middle.soap;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {"server"})
@XmlRootElement(name = "stopServerResponse", namespace = "http://example.com/demo/soap")
public class StopServerResponse {
    @XmlElement(required = true) private ServerInfo server;
    public ServerInfo getServer() { return server; }
    public void setServer(ServerInfo server) { this.server = server; }
}

