package com.walmart.serverService.interceptor;

import io.grpc.*;
import net.devh.boot.grpc.server.interceptor.GrpcGlobalServerInterceptor;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
@GrpcGlobalServerInterceptor
public class DataValidationInterceptor implements ServerInterceptor {

    @Override
    public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(ServerCall<ReqT, RespT> serverCall, Metadata metadata, ServerCallHandler<ReqT, RespT> serverCallHandler) {
            String customHeaderValue = Objects.requireNonNull(metadata.get(
                    Metadata.Key.of("WMT-KEY", Metadata.ASCII_STRING_MARSHALLER))).intern();
            if (!isValid(customHeaderValue)) {
                throw Status.INVALID_ARGUMENT.withDescription("Invalid header value").asRuntimeException();
            }
            return serverCallHandler.startCall(serverCall, metadata);
    }

    private boolean isValid(String value) {
        return Objects.equals(value, "WMT-Value");
    }
    
    
}