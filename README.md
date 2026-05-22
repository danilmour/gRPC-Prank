# gRPC Prank

A Spring Boot gRPC server that exposes remote shell execution and reboot capabilities — designed as a prank tool for Windows machines.

## ⚠️ Disclaimer

This project is intended **for educational/entertainment purposes only**. It has **no authentication or authorization**. Any client that can reach the gRPC port can execute arbitrary commands or reboot the machine. Use at your own risk and only on machines you own or have explicit permission to test.

## Features

- **Remote command execution** — Execute arbitrary shell commands on the server
- **Remote restart** — Trigger a system reboot of the server machine
- **gRPC reflection** — Compatible with tools like `grpcurl` for easy debugging

## RPCs

| RPC | Input | Output | Description |
|-----|-------|--------|-------------|
| `sendRemoteCommand` | `CommandRequest { string command }` | `CommandResponse { string result }` | Executes a shell command on the server |
| `restartComputer` | `Empty` | `Empty` | Immediately reboots the server (Windows `shutdown /r /t 0`) |

## Requirements

- Java 17+
- Maven 3.8+

## Build

```bash
mvn clean package
```

## Run

```bash
mvn spring-boot:run
```

Or run the packaged JAR:

```bash
java -jar target/grpc-0.0.1-SNAPSHOT.jar
```

The gRPC server starts on port **9090** by default.

## Usage (with `grpcurl`)

List services:

```bash
grpcurl -plaintext localhost:9090 list
```

Execute a command:

```bash
grpcurl -plaintext -d '{"command": "msg * hello from gRPC"}' localhost:9090 pt.goncalves.daniel.grpc.commandline.Commandline/sendRemoteCommand
```

Reboot the machine:

```bash
grpcurl -plaintext localhost:9090 pt.goncalves.daniel.grpc.commandline.Commandline/restartComputer
```

## Project Structure

```
├── pom.xml                          # Maven build (Spring Boot + gRPC + protobuf)
├── src/
│   ├── main/
│   │   ├── proto/
│   │   │   └── Commandline.proto    # gRPC service & message definitions
│   │   └── java/pt/goncalves/daniel/grpc/
│   │       ├── Main.java            # Spring Boot entry point
│   │       ├── configuration/
│   │       │   └── GrpcConfig.java  # gRPC reflection bean config
│   │       └── services/
│   │           └── CommandLineService.java  # Service implementation
│   └── test/                        # (test dependencies declared but no tests yet)
```

## Tech Stack

- **Java 17** — Language
- **Spring Boot 4.0.4** — Framework
- **gRPC 1.77.1** — RPC framework
- **Protobuf 4.33.4** — Serialization
- **spring-grpc 1.0.2** — Spring gRPC integration

## Notes

- The `restartComputer` RPC uses `shutdown /r /t 0` (Windows-specific). It will not work on Linux/macOS.
- The `sendRemoteCommand` RPC does not capture command output — it returns a static success message.
- Test dependencies are declared in `pom.xml` but no tests have been implemented yet.
