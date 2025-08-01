# バック／フロント インターフェース仕様書

## 1. 対象ファイル

| 区分 | ファイル名 | 説明 |
|------|--------------------------|------|
| HTML | `home.html` | ホーム画面 |
| Controller | `HomeController.java`<br>`BuddyController.java`<br>`WorkoutController.java`<br>`GoalController.java`<br>`RecordController.java`<br>`NotificationController.java`| 画面の表示および遷移 |

---



## 2. フロント → バック パラメータ

### なし



---

## 3. バック → フロント パラメータ

| パラメータ名 | データ型 | バックでの渡し方  | 説明 |
|--------|----------|-----------------|------|
| userName | `String` | `model.addAttribute(...)` | ユーザーの名前 |
| progress | `ProgressDto` | `model.addAttribute(...)` | ユーザーの進捗状況 |
| buddyNames | `List<String>` | `model.addAttribute(...)` | バディの名前 |
| buddyProgresses | `List<ProgressDto>` | `model.addAttribute(...)` | バディ進捗状況 |

## 4.progressDtoについて
#### フィールド一覧
- completedWorkouts
    - 進捗のパーセンテージ
- userName
    - 励ましのメッセージ

---
