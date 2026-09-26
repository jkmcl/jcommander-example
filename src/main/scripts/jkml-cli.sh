#!/bin/bash

APP_HOME="${APP_HOME:-${BASH_SOURCE%/*}}"

if [[ -z "$JAVA_HOME" ]]; then
	echo 'The required JAVA_HOME environment variable is not defined' >&2
	exit 1
fi

exec "$JAVA_HOME/bin/java" -jar "$APP_HOME/@project.build.finalName@.jar" "$@"
