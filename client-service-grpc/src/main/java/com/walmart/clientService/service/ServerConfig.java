package com.walmart.clientService.service;

import com.walmart.clientService.interceptors.MetadataInterceptor;
import com.walmart.serverService.generated.ServerNameRequest;
import com.walmart.serverService.generated.ServerNameResponse;
import com.walmart.serverService.generated.ServerServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.Metadata;
import io.grpc.StatusRuntimeException;
import io.grpc.stub.MetadataUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

@Service
public class ServerConfig {

    private ManagedChannel channel;
    private ServerServiceGrpc.ServerServiceBlockingStub serverStub;

    @PostConstruct
    public void init(){
        String host = "localhost";
        int port = 9090;
        channel = ManagedChannelBuilder.forAddress(host, port).usePlaintext().build();
        serverStub = ServerServiceGrpc.newBlockingStub(channel);
    }

    @PreDestroy
    public void shutDown(){
        channel.shutdown();
    }
    
    public String sendRequest(ServerNameRequest request, Metadata metadata) {
        MetadataInterceptor interceptor = new MetadataInterceptor(metadata);
        ServerNameResponse response = null;
        try{
            response = serverStub.withInterceptors(MetadataUtils.newAttachHeadersInterceptor(metadata)).getByName(request);
//            ServerNameResponse response = serverStub.withInterceptors(interceptor).getByName(request);
        } catch (StatusRuntimeException e){
            System.out.printf(e.getMessage());
            return null;
        }
//        response.getMetadata();
        return response.getName();
    }
}
