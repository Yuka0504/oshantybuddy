# バック／フロント インターフェース仕様書

## 1. 対象ファイル

| 区分 | ファイル名 | 説明 |
|------|--------------------------|------|
| HTML | `register.html` | ユーザー登録画面 |
| Controller | `AuthController.java`| ユーザー情報の登録をする |

---



## 2. フロント → バック パラメータ

### POST `/register` (AuthController)

| パラメータ名 | データ型  | バックでの受け取り方| 説明 |
|--------------|----------|----------|------|
| userName | String  | @RequestParam| ユーザーの名前 |
| userId | String |@RequestParam| ID |
| password | String  |@RequestParam|パスワード |
| confirmPassword | String  |@RequestParam|パスワード(確認用) |

---

## 3. バック → フロント パラメータ

なし
---
