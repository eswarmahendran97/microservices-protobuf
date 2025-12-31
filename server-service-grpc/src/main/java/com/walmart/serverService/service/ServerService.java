package com.walmart.serverService.service;

import com.walmart.serverService.generated.ServerNameRequest;
import com.walmart.serverService.generated.ServerNameResponse;
import com.walmart.serverService.generated.ServerServiceGrpc;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService
public class ServerService extends ServerServiceGrpc.ServerServiceImplBase {

    @Override
    public void getByName(ServerNameRequest request,
                          StreamObserver<ServerNameResponse> responseObserver) {
        String customerName = request.getName();
        String accountName = findById(1);
//        Metadata.Key<String> key = Metadata.Key.of("responseMetadata", Metadata.ASCII);
        //Sending reponse header
//        responseObserver.setOnCompleteMetadata(metadata -> metadata.put(Metadata.Key.of("WMT-KEY", Metadata.ASCII_STRING_MARSHALLER), "responseMetadata"));
        ServerNameResponse response = ServerNameResponse.newBuilder().setName(accountName).build();
        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    public String findById(int id) {
        return "Eswar";
    }
}