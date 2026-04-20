#!/bin/bash

RUNS=20
TIMEOUT=30        # segundos antes de considerar que está bloqueado
CONFIG="vars.txt"
OUTPUT="resultados.csv"

# Compilar
echo "Compilando..."
javac -d bin Main.java Config.java model/Event.java buzones/BuzonIlimitado.java buzones/BuzonLimitado.java threads/Sensor.java threads/Broker.java threads/Admin.java threads/Clasifier.java threads/Server.java
if [ $? -ne 0 ]; then
    echo "Error de compilacion. Abortando."
    exit 1
fi

echo "intento,bloqueado" > "$OUTPUT"

for i in $(seq 1 $RUNS); do
    java -cp bin Main "$CONFIG" > /dev/null 2>&1 &
    PID=$!

    bloqueado="no"
    for ((t=0; t<TIMEOUT; t++)); do
        sleep 1
        if ! kill -0 $PID 2>/dev/null; then
            break
        fi
        if [ $t -eq $((TIMEOUT - 1)) ]; then
            bloqueado="si"
            kill $PID 2>/dev/null
            wait $PID 2>/dev/null
        fi
    done

    echo "$i,$bloqueado" >> "$OUTPUT"
    echo "Intento $i: $( [ "$bloqueado" = "si" ] && echo "BLOQUEADO" || echo "OK" )"
done

echo ""
echo "=== Resultados en $OUTPUT ==="
cat "$OUTPUT"
