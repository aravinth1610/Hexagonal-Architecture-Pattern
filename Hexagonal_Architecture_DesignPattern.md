## Hexagonal Architecture:

```Java

src/
├── main/
│   ├── java/
│   │   ├── com.example.demo/
│   │       ├── adapter/
│   │       │   ├── incoming/
│   │       │   │   ├── web/                       # Input adapters (REST API) For the Rest APIs
│   │       │   │   │   ├── dto/                   # DTOs for request/response
│   │       │   │   │   │   ├── UserRequestDto.java
│   │       │   │   │   │   └── UserResponseDto.java
│   │       │   │   │   ├── mapper/                # Mappers for DTO-to-entity conversion
│   │       │   │   │   │   └── UserMapper.java
│   │       │   │   │   ├── Controller/            # REST controllers
│   │       │   │   │   │   └── UserController.java
│   │       │   │   ├── kafka/                     # Input adapters For Kafka 
│   │       │   │   │   └── UserKafkaConsumer.java
│   │       │   ├── outgoing/
│   │       │   │   ├── persistence/               # Output adapters (database) 
│   │       │   │   │   ├── UserEntity.java        # Entity for database
│   │       │   │   │   ├── JpaUserRepositoryAdapter.java   # UserRepositoryPort implementation
│   │       │   │   │   └── SpringDataUserRepository.java   # JPA Repository
│   │       ├── domain/
│   │       │   ├── port/
│   │       │   │   ├── incoming/                  # Input ports (use case interfaces), This is used service interface
│   │       │   │   │   └── UserUseCase.java
│   │       │   │   ├── outgoing/                  # Output ports (repository interfaces), This is used Repository interface
│   │       │   │   │   └── UserRepositoryPort.java
│   │       │   ├── service/
│   │       │   │   └── UserService.java           # Use case implementation
│   │       ├── model/
│   │       │   │   └── User.java                  # Domain entity
│   │       │   ├── exception/
│   │       │   │   └── UserNotFoundException.java
│   │       ├── configuration/
│   │       │   └── SpringConfig.java              # Spring configuration
│   │       └── DemoApplication.java               # Spring Boot main class
│   ├── resources/
│   │   └── application.yml                        # Spring Boot configuration
└── test/
    ├── java/
    │   ├── com.example.demo/
    │   │   ├── adapter/
    │   │   │   ├── in/
    │   │   │   │   └── web/
    │   │   │   │       └── UserControllerTest.java  # Controller tests
    │   │   │   └── out/
    │   │   │       └── persistence/
    │   │   │           └── JpaUserRepositoryAdapterTest.java  # Repository adapter tests
    │   │   ├── application/
    │   │   │   └── service/
    │   │   │       └── UserServiceTest.java         # Service tests
    │   │   └── DemoApplicationTests.java            # Spring Boot application tests
    └── resources/
        └── application-test.yml                      # Test configuration
        
        
```        
