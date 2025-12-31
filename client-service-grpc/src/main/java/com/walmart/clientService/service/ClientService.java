package com.walmart.clientService.service;

import com.walmart.serverService.generated.ServerNameRequest;
import io.grpc.Metadata;
import org.springframework.stereotype.Service;

@Service
public class ClientService {

    ServerConfig serverConfig;
    
    public ClientService(ServerConfig serverConfig){
        this.serverConfig = serverConfig;
    }

    public String getAccountNameByCustomerName() {
        return sendRequest("Moorthy");
    }

    public String sendRequest(String customerName) {
        var request = ServerNameRequest.newBuilder().setName(customerName).build();
        return serverConfig.sendRequest(request, frameMetaData());
    }

    public Metadata frameMetaData() {
        var metadata = new Metadata();
        metadata.put(Metadata.Key.of("WMT-KEY", Metadata.ASCII_STRING_MARSHALLER), "WMT-Value");
        return metadata;
    }
}