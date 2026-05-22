package pt.goncalves.daniel.grpc.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.grpc.protobuf.services.ProtoReflectionService;

@Configuration
public class GrpcConfig {

    @Bean
    public ProtoReflectionService protoReflectionService() {
        return (ProtoReflectionService) ProtoReflectionService.newInstance();
    }
}
