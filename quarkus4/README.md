## JVM Mode
To compile for JVM mode:
`./mvnw clean package`

To run in JVM Mode:
`java -jar target/quarkus-app/quarkus-run.jar`

## Native Mode
To compile for native mode:
`./mvnw clean package -Pnative`

To run in native mode:
`target/app-runner`

## Virtual Threads
Quarkus 4 can run all blocking REST endpoints on virtual threads without any code changes. This is how the `quarkus4-virtual` benchmark runtimes are built.

To compile with virtual threads enabled:
`./mvnw clean package -Pvirtual`

To run with virtual threads (no extra flags needed):
`java -jar target/quarkus-app/quarkus-run.jar`

The `virtual` Maven profile builds with the `prod,virtual` Quarkus config profiles. The build-time profile becomes the packaged application's default runtime profile, so the settings in the `%virtual` section of [`application.yml`](src/main/resources/application.yml) apply both at build time and at run time:
- `quarkus.rest.blocking.signatures.execution.mode=virtual-thread` (build time): blocking REST endpoints run on virtual threads
- `quarkus.vertx.event-loops-pool-size=1` (run time): a single event loop acts as the poller for the virtual threads (see [#479](https://github.com/quarkusio/spring-quarkus-perf-comparison/pull/479))

The profile also runs the tests with the `virtual` config profile: `@QuarkusTest` uses `test,virtual` and `@QuarkusIntegrationTest` uses `prod,virtual`.

It can be combined with native builds: `./mvnw clean package -Pnative,virtual`
