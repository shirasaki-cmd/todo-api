#!/bin/bash

export LANG=en_US.UTF-8
export LC_ALL=en_US.UTF-8

BASE_URL="http://localhost:8080/todos"
TEMPLATE_FILE="payload-create.json"

PRIORITIES=("HIGH" "MEDIUM" "LOW")

GREEN='\033[0;32m'
RED='\033[0;31m'
YELLOW='\033[1;33m'
NC='\033[0m'

echo "======================================="
echo " Todo API Full Auto Test Script"
echo " Dynamic ID / UTF-8 / Validation"
echo "======================================="

# -----------------------------
# JSON生成して新規登録
# -----------------------------
create_todo() {

  local num=$1

  local priority_index=$((RANDOM % 3))
  local priority=${PRIORITIES[$priority_index]}

  local completed=$((RANDOM % 2))

  local month=$((RANDOM % 3 + 5))
  local day=$((RANDOM % 20 + 10))

  local dueDate="2026-0${month}-${day}"

  sed \
    -e "s/__NUM__/$num/g" \
    -e "s/__PRIORITY__/$priority/g" \
    -e "s/__COMPLETED__/$completed/g" \
    -e "s/__DUEDATE__/$dueDate/g" \
    "$TEMPLATE_FILE" | \
  curl -s -X POST $BASE_URL \
    -H "Content-Type: application/json; charset=UTF-8" \
    --data-binary @-
}

# -----------------------------
# タイトル表示
# -----------------------------
section() {
  echo ""
  echo "---------------------------------------"
  echo -e "${YELLOW}$1${NC}"
}

# -----------------------------
# 開始
# -----------------------------

section "1. 正常系 新規登録 6件"

for i in {1..6}
do
  echo "create #$i"
  RESULT=$(create_todo $i)
  echo "$RESULT"
done

# -----------------------------
# ID取得
# -----------------------------
FIRST_ID=$(curl -s $BASE_URL | sed -n 's/.*"id":\([0-9]*\).*/\1/p' | head -1)

echo ""
echo -e "${GREEN}取得した対象ID: $FIRST_ID${NC}"

# -----------------------------
section "2. 全件取得"
curl -s $BASE_URL
echo ""

# -----------------------------
section "3. 更新(id=$FIRST_ID)"
curl -s -X PUT $BASE_URL/$FIRST_ID \
-H "Content-Type: application/json; charset=UTF-8" \
--data-binary @payload-update.json
echo ""

# -----------------------------
section "4. Undo(id=$FIRST_ID)"
curl -s -X POST $BASE_URL/$FIRST_ID/undo
echo ""

# -----------------------------
section "5. DTOエラー title空"
curl -s -X POST $BASE_URL \
-H "Content-Type: application/json; charset=UTF-8" \
--data-binary @payload-invalid-title.json
echo ""

# -----------------------------
section "6. DTOエラー dueDate null"
curl -s -X POST $BASE_URL \
-H "Content-Type: application/json; charset=UTF-8" \
--data-binary @payload-invalid-null-date.json
echo ""

# -----------------------------
section "7. Domainエラー 過去日付"
curl -s -X POST $BASE_URL \
-H "Content-Type: application/json; charset=UTF-8" \
--data-binary @payload-invalid-date.json
echo ""

# -----------------------------
section "8. Domainエラー title文字数超過"
curl -s -X POST $BASE_URL \
-H "Content-Type: application/json; charset=UTF-8" \
--data-binary @payload-invalid-title-length.json
echo ""

# -----------------------------
section "9. Domainエラー detail文字数超過"
curl -s -X POST $BASE_URL \
-H "Content-Type: application/json; charset=UTF-8" \
--data-binary @payload-invalid-detail.json
echo ""

# -----------------------------
section "10. Enumエラー priority不正"
curl -s -X POST $BASE_URL \
-H "Content-Type: application/json; charset=UTF-8" \
--data-binary @payload-invalid-priority.json
echo ""

# -----------------------------
section "11. 削除(id=$FIRST_ID)"
curl -s -X DELETE $BASE_URL/$FIRST_ID
echo ""

# -----------------------------
section "12. Undo(id=$FIRST_ID)"
curl -s -X POST $BASE_URL/$FIRST_ID/undo
echo ""

# -----------------------------
section "13. 完了済み削除"
curl -s -X DELETE $BASE_URL/completed
echo ""

# -----------------------------
section "14. 全件取得"
curl -s $BASE_URL
echo ""

# -----------------------------
section "15. 全件削除"
curl -s -X DELETE $BASE_URL/all
echo ""

# -----------------------------
section "16. 最終確認"
curl -s $BASE_URL
echo ""

echo ""
echo "======================================="
echo -e "${GREEN} Test Finished ${NC}"
echo "======================================="