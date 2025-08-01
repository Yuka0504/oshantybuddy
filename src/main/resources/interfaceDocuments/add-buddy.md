# バック／フロント インターフェース仕様書

## 1. 対象ファイル

| 区分 | ファイル名 | 説明 |
|------|--------------------------|------|
| HTML | `add-buddy.html` | ユーザー詳細画面 |
| Controller | `BuddyController.java`| バディ追加画面の表示 |

---



## 2. フロント → バック パラメータ

### POST `/buddy/serch` (BuddyController)

| パラメータ名 | データ型  | バックでの受け取り方| 説明 |
|--------------|----------|----------|------|
| searchTerm | `String`
  | model.addAttribute(...)| 検索条件（ユーザーID） |

### POST `/buddy/add` (BuddyController)

| パラメータ名 | データ型  | バックでの受け取り方| 説明 |
|--------------|----------|----------|------|
| searchId | `String`  | model.addAttribute(...)| 追加するユーザーID |



---

## 3. バック → フロント パラメータ

### `BuddyController`

| パラメータ名 | データ型 | バックでの渡し方  | 説明 |
|--------|----------|-----------------|------|
| searchTer | `String` | `model.addAttribute(...)` | ユーザー情報 |


---
