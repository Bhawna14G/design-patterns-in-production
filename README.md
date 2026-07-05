# design-patterns-in-production
Real world implementations of software design patterns inspired by production system. 
Each explains the problem, architecture, UML diagrams, code and the reasoning behind 
choosing the design pattern instead of simply demonstrating the implementation.

# Problem Statement
Our Application needs an access token before validating a request.
Initially, the authentication was performed through a legacy Thrift service. 
As the system evolved, a new gRPC-based authentication service was introduced.
The challenge was to migrate from Thrift to gRPC without modifying the business logic inside.
The validator should only be concerned with validating the token, not with how or where it is retrieved from.

# Solution

This problem is solved by combining two design patterns:

- **Adapter Pattern** – Provides a common interface for different authentication implementations.
- **Factory Pattern** – Decides which adapter should be used at runtime.


## Architecture
<The validator communicates only with the `AccessTokenRetriever` interface. 
Each adapter translates the validator's request into the 
appropriate authentication service./>

(Adapter Pattern)

                     AccessTokenValidator
                              │
                              ▼
                     AccessTokenRetriever
                         (Interface)
                             ▲
               ┌─────────────┴─────────────┐
               │                           │
               ▼                           ▼
             ThriftAdapter             GrpcAdapter
               │                           │
               ▼                           ▼
         LegacyAuthService             ModernGrpcClient


## Factory Pattern

                        FeatureFlag
                            |
                            ▼
                AccessTokenRetrieverFactory
              ┌─────────────┴─────────────┐
              ▼                           ▼
        ThriftAdapter                   GrpcAdapter
              |                           |
              └─────────----┬----─────────┘
                   AccessTokenRetriever


## Why Adapter?
Without Adapters, `AccessTokenValidator` would depend on directly specific authentication 
technologies such as Thrift or gRPC. 

By introducing the `AccessTokenRetriever` interface:
* Validator only knows AccessTokenRetriever. Validator remains independent of the underlying implementation.
* Does not know about Thrift
* Does not know about gRPC
* New authentication providers can be added without modifying business logic. 

## Why Factory?
* Factory decides which adapter to return.
* Business logic never changes.
* New adapters can be introduced without changing the validator.

# Sequence Diagram
        Application Startup
                │
                ▼
     AccessTokenRetrieverFactory
                │
                ▼
        Creates GrpcAdapter
                │
                ▼
        AccessTokenValidator
                │
                ▼
        getAccessToken(...)
                │
                ▼
            GrpcAdapter
                │
                ▼
            GrpcClient
                │
                ▼
            Access Token


# Key Takeaways

- Program to interfaces, not implementations.
- Adapter hides incompatible APIs.
- Factory centralizes object creation.
- Business logic remains independent of implementation details.
- New authentication providers can be introduced with minimal changes.

## How to Run

1. Clone the repository
2. Open in IntelliJ IDEA (or any Java IDE)
3. Run `Main.java`
4. Toggle feature flag in `Main`:

    - `true` → gRPC Adapter
    - `false` → Thrift Adapter
