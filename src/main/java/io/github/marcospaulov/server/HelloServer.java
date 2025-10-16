package io.github.marcospaulov.server;

import io.grpc.Server;
import io.grpc.ServerBuilder;

import java.io.IOException;

public class HelloServer {
    public static final int PORT = 50051;
    static void main() throws IOException, InterruptedException {
        //Cria e builda o servidor para escutar na porta 50051
        Server server = ServerBuilder.forPort(PORT)
                .addService(new HelloService())
                .build();

        server.start();

        IO.println(String.format("O server está rodando na porta: " + PORT));

        // Toda vez que nossa aplicação receber uma solicitação de desligamento, o shutdown vai desligar o servidor.
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("Solicitação de desligamento!");
            server.shutdown();
            System.out.println("Servidor desligado com sucesso!");
        }));

        server.awaitTermination();
    }
}
