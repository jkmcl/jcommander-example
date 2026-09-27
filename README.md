# Overview

This project demonstrates how to create a command-line tool in Java with the following features:
- Parse arguments using JCommander
- Return meaningful exit code to facilitate scripting
- Include Bash and Windows launcher scripts
- Use Maven Assembly Plugin to create a binary/distribution package

# Logging

[tinylog](https://tinylog.org/) is used for logging but logging is disabled by default in `src/main/resources/tinylog.properties`.

Specify an alternative configuration file location to enable logging at run-time. For example:

```shell
java -Dtinylog.configuration=./src/test/resources/tinylog-test.properties -jar ./target/jkml-cli-0.0.1-SNAPSHOT.jar copy -s README.md -t README.copy.md
```
