# バック／フロント インターフェース仕様書

## 1. 対象ファイル

| 区分 | ファイル名 | 説明 |
|------|--------------------------|------|
| HTML | `set-goal.html` | 目標設定画面 |
| Controller | `GoalController.java`| 目標の設定・更新する |

---



## 2. フロント → バック パラメータ

### POST `/goal/set` (GoalController)

| パラメータ名 | データ型  | バックでの受け取り方| 説明 |
|--------------|----------|----------|------|
| goalDto | EditedGoalDto  | @PathVariable| ユーザーID |




---

## 3. バック → フロント パラメータ

| パラメータ名 | データ型 | バックでの渡し方  | 説明 |
|--------|----------|-----------------|------|
| userGoal | `EditedGoalDto` | `model.addAttribute(...)` | 既存の目標 |

---

## 4.EditedGoalDtoについて

public class EditedGoalDto {
    
    private Long goalId;
    private String userId;
    private String goalDuration;
    private Integer weeklyFrequency;
    private String exerciseType;
    private Integer sessionTimeMinutes;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
} 
