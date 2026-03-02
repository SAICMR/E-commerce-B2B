#!/bin/sh
DIRNAME=$(cd "$(dirname "$0")"; pwd)
exec java -jar "$DIRNAME/.mvn/wrapper/maven-wrapper.jar" "$@"

