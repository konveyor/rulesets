#!/bin/sh
# extracts the Spring Boot layers using the (removed) layertools jarmode
java -Djarmode=layertools -jar app.jar extract
