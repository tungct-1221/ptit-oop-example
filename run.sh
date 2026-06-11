#!/bin/bash

set -e

LIB_DIR="lib"
BIN_DIR="bin"

SQLITE_JAR="sqlite-jdbc-3.45.3.0.jar"
SQLITE_URL="https://repo1.maven.org/maven2/org/xerial/sqlite-jdbc/3.45.3.0/sqlite-jdbc-3.45.3.0.jar"

SLF4J_API_JAR="slf4j-api-2.0.13.jar"
SLF4J_API_URL="https://repo1.maven.org/maven2/org/slf4j/slf4j-api/2.0.13/slf4j-api-2.0.13.jar"

SLF4J_NOP_JAR="slf4j-nop-2.0.13.jar"
SLF4J_NOP_URL="https://repo1.maven.org/maven2/org/slf4j/slf4j-nop/2.0.13/slf4j-nop-2.0.13.jar"

FLATLAF_JAR="flatlaf-3.4.1.jar"
FLATLAF_URL="https://repo1.maven.org/maven2/com/formdev/flatlaf/3.4.1/flatlaf-3.4.1.jar"

echo "============================================="
echo "   KHỞI TẠO DỰ ÁN JAVA 21 & SQLITE"
echo "============================================="

mkdir -p "$LIB_DIR"

download_if_missing() {
    local file_name=$1
    local download_url=$2
    if [ ! -f "$LIB_DIR/$file_name" ]; then
        echo "[-] Đang tải thư viện: $file_name..."
        curl -L -s -o "$LIB_DIR/$file_name" "$download_url"
        echo "[+] Tải thành công!"
    else
        echo "[✔] Đã có thư viện: $file_name"
    fi
}

download_if_missing "$SQLITE_JAR" "$SQLITE_URL"
download_if_missing "$SLF4J_API_JAR" "$SLF4J_API_URL"
download_if_missing "$SLF4J_NOP_JAR" "$SLF4J_NOP_URL"
download_if_missing "$FLATLAF_JAR" "$FLATLAF_URL"

echo "[-] Đang làm sạch thư mục build..."
rm -rf "$BIN_DIR"
mkdir -p "$BIN_DIR"

echo "[-] Đang biên dịch mã nguồn Java..."
JAVA_FILES=$(find src/main/java -name "*.java")
javac -encoding UTF-8 -cp "$LIB_DIR/*" -d "$BIN_DIR" $JAVA_FILES
echo "[+] Biên dịch thành công!"

# 5. Run the Application
echo "[-] Đang khởi chạy ứng dụng..."
java -cp "$BIN_DIR:$LIB_DIR/*" com.ptit.Main
