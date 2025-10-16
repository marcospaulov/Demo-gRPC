package io.github.marcospaulov.server;

import io.github.marcospaulov.Hello;
import io.github.marcospaulov.HelloRequest;
import io.github.marcospaulov.HelloResponse;
import io.github.marcospaulov.HelloServiceGrpc;
import io.grpc.Server;
import io.grpc.ServerBuilder;
import io.grpc.stub.StreamObserver;

import java.io.IOException;

public class HelloService extends HelloServiceGrpc.HelloServiceImplBase {
    @Override
    public void hello(HelloRequest request, StreamObserver<HelloResponse> responseObserver) {
        Hello hello = request.getHello();
        String name = hello.getName();

        // Criação da response
        String response = "Olá " + name;

        IO.println(response);

        HelloResponse helloResponse = HelloResponse.newBuilder()
                .setResponse(response)
                .build();

        //Enviando a resposta para o cliente
        responseObserver.onNext(helloResponse);

        //Completa a chamada RPC
        responseObserver.onCompleted();
    }
}
