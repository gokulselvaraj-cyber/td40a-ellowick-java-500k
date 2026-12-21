#!/bin/sh
# Compiles a few packages per javac run, to keep the memory of each run small.
# Usage: sh tools/compile.sh [output folder]; JAVAC may name another compiler command.
set -eu
OUT="${1:-out}"
JAVAC="${JAVAC:-javac}"
mkdir -p "$OUT"
echo "contracts, topics and archive"
$JAVAC -d "$OUT" platform-contracts/src/main/java/com/vantersea/contracts/*.java src/main/java/com/vantersea/app/Topics.java $(find src/main/java/com/vantersea/archive -name "*.java")
# A package only calls packages that come after it, so they are compiled last first, 5 at a time.
echo "packages revenuecharter loungecharter controlcharter maintenancecharter ticketingcharter"; $JAVAC -cp "$OUT" -d "$OUT" src/main/java/com/vantersea/revenuecharter/*.java src/main/java/com/vantersea/loungecharter/*.java src/main/java/com/vantersea/controlcharter/*.java src/main/java/com/vantersea/maintenancecharter/*.java src/main/java/com/vantersea/ticketingcharter/*.java
echo "packages loyaltycharter turnaroundcharter baggagecharter crewcharter flightopscharter"; $JAVAC -cp "$OUT" -d "$OUT" src/main/java/com/vantersea/loyaltycharter/*.java src/main/java/com/vantersea/turnaroundcharter/*.java src/main/java/com/vantersea/baggagecharter/*.java src/main/java/com/vantersea/crewcharter/*.java src/main/java/com/vantersea/flightopscharter/*.java
echo "packages revenuecargo loungecargo controlcargo maintenancecargo ticketingcargo"; $JAVAC -cp "$OUT" -d "$OUT" src/main/java/com/vantersea/revenuecargo/*.java src/main/java/com/vantersea/loungecargo/*.java src/main/java/com/vantersea/controlcargo/*.java src/main/java/com/vantersea/maintenancecargo/*.java src/main/java/com/vantersea/ticketingcargo/*.java
echo "packages loyaltycargo turnaroundcargo baggagecargo crewcargo flightopscargo"; $JAVAC -cp "$OUT" -d "$OUT" src/main/java/com/vantersea/loyaltycargo/*.java src/main/java/com/vantersea/turnaroundcargo/*.java src/main/java/com/vantersea/baggagecargo/*.java src/main/java/com/vantersea/crewcargo/*.java src/main/java/com/vantersea/flightopscargo/*.java
echo "packages revenue lounge control maintenance ticketing"; $JAVAC -cp "$OUT" -d "$OUT" src/main/java/com/vantersea/revenue/*.java src/main/java/com/vantersea/lounge/*.java src/main/java/com/vantersea/control/*.java src/main/java/com/vantersea/maintenance/*.java src/main/java/com/vantersea/ticketing/*.java
echo "packages loyalty turnaround baggage crew flightops"; $JAVAC -cp "$OUT" -d "$OUT" src/main/java/com/vantersea/loyalty/*.java src/main/java/com/vantersea/turnaround/*.java src/main/java/com/vantersea/baggage/*.java src/main/java/com/vantersea/crew/*.java src/main/java/com/vantersea/flightops/*.java
echo "wiring and programs"; $JAVAC -cp "$OUT" -d "$OUT" src/main/java/com/vantersea/app/*.java src/main/java/com/vantersea/batch/*.java
echo "tests"; $JAVAC -cp "$OUT" -d "$OUT" $(find src/test/java -name "*.java")
