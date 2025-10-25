# dummy-Backend-myp

## 起動方法

### 1. バッチファイルを使用（推奨）
```cmd
start-myp.bat
```

### 2. PowerShellスクリプトを使用
```powershell
.\start-myp.ps1
```

### 3. 直接Javaコマンドを使用
```cmd
java -jar target\dummy-Backend-myp-1.0.0.jar
```

### 4. Mavenを使用
```cmd
mvn spring-boot:run
```

## ビルド方法
実行可能JARファイルを作成するには：
```cmd
mvn clean package spring-boot:repackage -DskipTests
```

## アクセスURL
- http://localhost:8082/myp/

## ポート設定
- デフォルトポート: 8082
- 設定ファイル: src/main/resources/application.properties

## トラブルシューティング
- JARファイルが見つからない場合は、上記のビルドコマンドを実行してください
- アプリケーション起動後、ブラウザで http://localhost:8082/myp/ にアクセスしてください