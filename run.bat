@echo off
chcp 65001 > nul
setlocal enabledelayedexpansion

set LIB_DIR=lib
set BIN_DIR=bin

set SQLITE_JAR=sqlite-jdbc-3.45.3.0.jar
set SQLITE_URL=https://repo1.maven.org/maven2/org/xerial/sqlite-jdbc/3.45.3.0/sqlite-jdbc-3.45.3.0.jar

set SLF4J_API_JAR=slf4j-api-2.0.13.jar
set SLF4J_API_URL=https://repo1.maven.org/maven2/org/slf4j/slf4j-api/2.0.13/slf4j-api-2.0.13.jar

set SLF4J_NOP_JAR=slf4j-nop-2.0.13.jar
set SLF4J_NOP_URL=https://repo1.maven.org/maven2/org/slf4j/slf4j-nop/2.0.13/slf4j-nop-2.0.13.jar

set FLATLAF_JAR=flatlaf-3.4.1.jar
set FLATLAF_URL=https://repo1.maven.org/maven2/com/formdev/flatlaf/3.4.1/flatlaf-3.4.1.jar

echo =============================================
echo    KHOI TAO DU AN JAVA 21 ^& SQLITE (WINDOWS)
echo =============================================

if not exist %LIB_DIR% (
    mkdir %LIB_DIR%
)

call :download_if_missing %SQLITE_JAR% %SQLITE_URL%
call :download_if_missing %SLF4J_API_JAR% %SLF4J_API_URL%
call :download_if_missing %SLF4J_NOP_JAR% %SLF4J_NOP_URL%
call :download_if_missing %FLATLAF_JAR% %FLATLAF_URL%

echo [-] Dang lam sach thu muc build...
if exist %BIN_DIR% (
    rmdir /s /q %BIN_DIR%
)
mkdir %BIN_DIR%

echo [-] Dang bien dich ma nguon Java...
dir /s /b src\main\java\*.java > sources.txt
javac -encoding UTF-8 -cp "%LIB_DIR%\*" -d %BIN_DIR% @sources.txt
del sources.txt
echo [+] Bien dich thanh cong!

echo [-] Dang khoi chay ung dung...
java -cp "%BIN_DIR%;%LIB_DIR%\*" com.ptit.Main
pause
goto :eof

:download_if_missing
set file_name=%1
set download_url=%2
if not exist "%LIB_DIR%\%file_name%" (
    echo [-] Dang tai thu vien: %file_name%...
    curl -L -s -o "%LIB_DIR%\%file_name%" "%download_url%"
    echo [+] Tai thanh cong!
) else (
    echo [✔] Da co thu vien: %file_name%
)
goto :eof
