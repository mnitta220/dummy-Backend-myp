@echo off
echo Starting dummy-Backend-myp application...
echo.

REM プロジェクトディレクトリに移動
cd /d "%~dp0"

REM JARファイルの存在確認
if not exist "target\dummy-Backend-myp-1.0.0.jar" (
    echo Error: JAR file not found. Please run 'mvn clean package' first.
    pause
    exit /b 1
)

echo JAR file found. Starting application...
echo Access URL: http://localhost:8082/myp/
echo.

REM Javaコマンドでアプリケーションを起動
java -jar target\dummy-Backend-myp-1.0.0.jar

echo.
echo Application stopped.
pause
