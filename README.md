# 勤怠管理システム（Attendance Management System）

従業員の出退勤・有給休暇・残業申請を管理するREST APIバックエンドです。

## 使用技術

| カテゴリ | 技術 |
|---|---|
| バックエンド | Java 17, Spring Boot 3.5 |
| ORM | Spring Data JPA / Hibernate |
| データベース | MySQL 8.0 |
| インフラ | Docker, Docker Compose |
| API仕様 | Swagger UI (springdoc-openapi) |
| テスト | JUnit 5, Mockito |
| ビルド | Maven |

## 機能一覧

- 部署管理（CRUD）
- 社員管理（CRUD）
- 出退勤打刻・月次勤怠照会
- 有給休暇申請・承認・却下
- 残業申請・承認・却下
- 有給残日数管理

## データベース設計（7テーブル）

```
departments        - 部署マスタ
users              - 社員情報
attendance_records - 出退勤記録
leave_types        - 休暇種別マスタ
leave_balances     - 有給残日数
leave_requests     - 休暇申請
overtime_requests  - 残業申請
```

## 起動方法

### 必要な環境

- Java 17以上
- Docker / Docker Compose
- Maven（またはプロジェクト内のmvnwを使用）

### 手順

**1. リポジトリをクローン**
```bash
git clone <repository-url>
cd attendance
```

**2. データベースを起動**
```bash
docker-compose up -d
```

**3. アプリケーションを起動**
```bash
./mvnw spring-boot:run
```

起動後、`http://localhost:8080` でアクセス可能です。

### API仕様の確認

```
http://localhost:8080/swagger-ui/index.html
```

## 主なAPIエンドポイント

| メソッド | エンドポイント | 説明 |
|---|---|---|
| GET | /api/users | 社員一覧取得 |
| POST | /api/users | 社員登録 |
| GET | /api/attendance/user/{userId} | 勤怠記録取得 |
| POST | /api/attendance/clock-in/{userId} | 出勤打刻 |
| PUT | /api/attendance/clock-out/{recordId} | 退勤打刻 |
| GET | /api/leave-requests/pending | 未承認の休暇申請一覧 |
| PUT | /api/leave-requests/{id}/approve | 休暇申請承認 |
| PUT | /api/leave-requests/{id}/reject | 休暇申請却下 |

## テスト実行

```bash
./mvnw test
```

JUnit 5 + Mockito によるサービス層のユニットテストを実装しています。

## プロジェクト構成

```
attendance/
├── src/
│   ├── main/
│   │   ├── java/com/example/attendance/
│   │   │   ├── config/        # Swagger設定
│   │   │   ├── controller/    # REST APIコントローラー
│   │   │   ├── entity/        # JPAエンティティ（7テーブル）
│   │   │   ├── repository/    # Spring Data JPAリポジトリ
│   │   │   └── service/       # ビジネスロジック
│   │   └── resources/
│   │       └── application.properties
│   └── test/                  # JUnitテスト
├── docker-compose.yml
└── pom.xml
```
