# バック／フロント インターフェース仕様書

## 1. 対象ファイル

| 区分 | ファイル名 | 説明 |
|------|--------------------------|------|
| HTML | `login.html` | ログイン画面 |
| Controller | `AuthController.java`| ログインする |

---



## 2. フロント → バック パラメータ

### POST `/login` (AuthController)

| パラメータ名 | データ型  | バックでの受け取り方| 説明 |
|--------------|----------|----------|------|
| userId | String  |@RequestParam| ユーザーID |
| password | String |@RequestParam| パスワード |



---

## 3. バック → フロント パラメータ

なし　

---
