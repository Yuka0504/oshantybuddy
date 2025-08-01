# バック／フロント インターフェース仕様書

## 1. 対象ファイル

| 区分 | ファイル名 | 説明 |
|------|--------------------------|------|
| HTML | `detail.html` | ユーザー詳細画面 |
| Controller | `UpdateController.java`<br>`InsertController.java`| ユーザー情報の表示・更新を制御する |

---



## 2. フロント → バック パラメータ

### POST `/user/update` (UpdateController)

| パラメータ名 | データ型  | バックでの受け取り方| 説明 |
|--------------|----------|----------|------|
| id | Long  | @PathVariable| ユーザーID |
| name | String |@PathVariable| 氏名 |
| email | String  |@RequestParam| メールアドレス |

### POST `/user/insert` (InsertController)

| パラメータ名 | データ型  | バックでの受け取り方| 説明 |
|--------------|----------|----------|------|
| id | Long  | @PathVariable| ユーザーID |
| name | String |@PathVariable| 氏名 |
| email | String  |@RequestParam| メールアドレス |



---

## 3. バック → フロント パラメータ

| パラメータ名 | データ型 | バックでの渡し方  | 説明 |
|--------|----------|-----------------|------|
| user | `UserDto` | `model.addAttribute(...)` | ユーザー情報 |
| successMessage | `String` | `model.addAttribute(...)` | 更新成功メッセージなど |

---
