#!/bin/bash

# ---- Parse arguments
for i in "$@"
do
case $i in
    --token=*)
    CI_TRIGGER_TOKEN="${i#*=}"
    shift
    ;;
    --project=*)
    PROJECT_ID="${i#*=}"
    shift
    ;;
    --branch=*)
    FEATURE_BRANCH="${i#*=}"
    shift
    ;;
    --sha=*)
    SHORT_SHA="${i#*=}"
    shift
    ;;
    *)
    echo "❌ Unknown option: $i"
    exit 1
    ;;
esac
done

# ---- Validate input
if [[ -z "$CI_TRIGGER_TOKEN" || -z "$PROJECT_ID" || -z "$FEATURE_BRANCH" || -z "$SHORT_SHA" ]]; then
  echo "❌ Missing required parameters."
  echo "Usage: ./trigger_deploy_to_dev.sh --token=xxx --project=123456 --branch=current-your-branch --sha=abc1234"
  exit 1
fi

# ---- Compose TAG_DOCKER
BRANCH_NAME=$(git rev-parse --abbrev-ref HEAD | sed 's#[^a-zA-Z0-9_\-]#-#g')
SHORT_SHA=$(git rev-parse --short HEAD)
TAG_DOCKER="registry.gitlab.com/ais-io/saleportal/saleportal_backend:${BRANCH_NAME}_${SHORT_SHA}"

# ---- Trigger CI pipeline on 'develop'
curl -X POST \
     -F token="$CI_TRIGGER_TOKEN" \
     -F ref=develop \
     -F "variables[TAG_DOCKER_OVERRIDE]=$TAG_DOCKER" \
     https://gitlab.com/api/v4/projects/$PROJECT_ID/trigger/pipeline

echo "✅ Triggered pipeline on 'develop' using image from '$FEATURE_BRANCH'"