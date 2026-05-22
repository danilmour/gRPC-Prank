package pt.goncalves.daniel.grpc.services;

import java.io.IOException;

import org.springframework.stereotype.Service;

import io.grpc.stub.StreamObserver;
import pt.goncalves.daniel.grpc.commandline.CommandlineGrpc.CommandlineImplBase;
import pt.goncalves.daniel.grpc.commandline.CommandlineOuterClass.CommandRequest;
import pt.goncalves.daniel.grpc.commandline.CommandlineOuterClass.CommandResponse;
import pt.goncalves.daniel.grpc.commandline.CommandlineOuterClass.Empty;

@Service
public class CommandLineService extends CommandlineImplBase {
	@Override
	public void sendRemoteCommand(CommandRequest request, StreamObserver<CommandResponse> responseObserver) {
		try {
			String command = request.getCommand();
			Runtime.getRuntime().exec(command);
			CommandResponse response = CommandResponse.newBuilder().setResult("Command Executed Successfully").build();
			responseObserver.onNext(response);
			responseObserver.onCompleted();
		} catch (IOException e) {
			e.printStackTrace();
			responseObserver.onError(e);
		}
	}

	@Override
	public void restartComputer(Empty request, StreamObserver<Empty> responseObserver) {
		try {
			Runtime.getRuntime().exec("shutdown /r /t 0");
		} catch (IOException e) {
			e.printStackTrace();
		}
		responseObserver.onNext(request);
		responseObserver.onCompleted();
	}
}
