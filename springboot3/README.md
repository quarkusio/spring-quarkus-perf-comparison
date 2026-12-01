## JVM Mode
To compile for JVM mode:
`./mvnw clean package`

To run in JVM Mode:
`java -jar target/app.jar`

## AOT on JVM mode
To compile for AOT mode:
`./mvnw clean compile spring-boot:process-aot package`

To run in AOT mode:
`java -Dspring.aot.enabled=true -jar target/springboot3.jar`

## Native Mode
To compile for native mode:
`./mvnw clean native:compile -Pnative`

To run in native mode:
`./target/springboot3`

## Virtual Threads
Spring Boot can run the application on virtual threads (Tomcat request handling included) without any code changes. This is how the `spring3-virtual` benchmark runtimes are built.

To compile with virtual threads enabled:
`./mvnw clean package -Pvirtual`

To run with virtual threads (no extra flags needed):
`java -jar target/springboot3.jar`

The `virtual` Maven profile bakes the `virtual` Spring profile into the packaged [`application.yml`](src/main/resources/application.yml) through `spring.profiles.include`, so the settings in [`application-virtual.yml`](src/main/resources/application-virtual.yml) apply whenever the jar runs:
- `spring.threads.virtual.enabled=true`: Tomcat, task execution, and scheduling use virtual threads

Because it uses `spring.profiles.include` rather than `spring.profiles.active`, any profiles activated at run time (e.g. `-Dspring.profiles.active=...`) are added to `virtual` instead of replacing it.

The profile also runs the tests with the `virtual` Spring profile.

It can be combined with the AOT and native builds: `./mvnw clean compile spring-boot:process-aot package -Pvirtual` or `./mvnw clean native:compile -Pnative,virtual`
