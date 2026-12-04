#!/usr/bin/env bash
set -eu
mkdir -p build/student build/grader reports
javac -d build/grader tests/CompetencyRunner.java
if timeout 30s javac -d build/student src/*.java > reports/compile.log 2>&1; then
  compiled=true
else
  compiled=false
fi
# A separate process bounds hangs in student code. No credentials are passed by checkout.
timeout 40s java -cp build/grader:build/student CompetencyRunner "$compiled"
