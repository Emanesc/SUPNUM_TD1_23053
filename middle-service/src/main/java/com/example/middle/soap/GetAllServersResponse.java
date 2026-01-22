package com.example.middle.soap;

import jakarta.xml.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {"servers"})
@XmlRootElement(name = "getAllServersResponse", namespace = "http://example.com/demo/soap")
public class GetAllServersResponse {
    @XmlElementWrapper(name = "servers")
    @XmlElement(name = "server")
    private List<ServerInfo> servers = new ArrayList<>();
    public List<ServerInfo> getServers() { return servers; }
    public void setServers(List<ServerInfo> servers) { this.servers = servers; }
}

