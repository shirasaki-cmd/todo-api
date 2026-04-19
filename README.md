# Todo Management API

Spring Boot を使用して開発した Todo 管理 REST API です。  
単純な CRUD だけでなく、実務を意識した設計・例外処理・入力チェック・履歴復元機能まで実装しました。

---

## ■ 概要

Todo の作成・取得・更新・削除に加え、以下のような機能を実装しています。

- Todo CRUD API
- DTO + Domain Validation
- Global Exception Handler
- 共通レスポンスフォーマット
- AOP によるログ出力 / 実行時間計測
- Undo（履歴復元）機能
- 一括削除機能
- Enum による優先度管理
- Shell Script によるAPI自動テスト

---

## ■ 使用技術

| 技術 | 内容 |
|------|------|
| Java | 17 |
| Spring Boot | 3.x |
| Spring Data JPA | DB操作 |
| PostgreSQL | RDB |
| Lombok | Boilerplate削減 |
| Maven | ビルド管理 |
| Git / GitHub | バージョン管理 |

---

## ■ API 一覧

| Method | URL | 内容 |
|-------|-----|------|
| GET | /todos | Todo一覧取得 |
| POST | /todos | Todo新規作成 |
| PUT | /todos/{id} | Todo更新 |
| DELETE | /todos/{id} | Todo削除 |
| DELETE | /todos/completed | 完了済み一括削除 |
| DELETE | /todos/all | 全件削除 |
| POST | /todos/{id}/undo | Undo（履歴復元） |

---

## ■ 設計で意識した点

DDD（ドメイン駆動設計）の考え方を参考に、責務分離を意識しました。

- Controller：リクエスト受付
- Service：業務処理
- Domain：業務ルール検証
- Repository：DB操作
- DTO：入出力データ管理

---

## ■ 工夫した点

## Validationを2段階で実装

- DTO：未入力 / null チェック
- Domain：業務ルールチェック

例：

- タイトル20文字以内
- 詳細100文字以内
- 締切日は今日以降
- 優先度は HIGH / MEDIUM / LOW

## Undo機能

更新・削除前のデータを履歴テーブルへ保存し、後から復元可能にしました。

## AOPログ

```text
開始: createTodo
終了: createTodo 12ms
例外発生: createTodo
```
## 自動テストスクリプト

Shell Script + curl により CRUD / Validation / Undo を一括確認できます。

▲実行方法例(Bash)
```text
git clone <repository-url>
cd project
./mvnw spring-boot:run
Bash test-api.sh
```

## ■ 今後の改善案
Spring Security + JWT認証
JUnit / Mockito テスト追加
Swagger(OpenAPI)導入
Docker対応
フロントエンド(Vue / React)連携


## ■ コメント
ポートフォリオとして、実務で使われる構成や保守性を意識して開発しました。
今回はDDD（ドメイン駆動設計）の考え方を参考に、責務分離をして構成しました。
改善点を継続的に追加しながら学習を進めています。

## ■ リクエスト例

```json
{
  "title": "資料作成",
  "detail": "READMEを作成する",
  "dueDate": "2026-05-10",
  "priority": "HIGH",
  "completed": false
}