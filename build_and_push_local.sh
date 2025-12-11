#!/bin/bash
set -e

# Get branch name and short SHA
BRANCH_NAME=$(git rev-parse --abbrev-ref HEAD | sed 's#[^a-zA-Z0-9_\-]#-#g')
SHORT_SHA=$(git rev-parse --short HEAD)

# 📦 Define Docker tag (image)
TAG_DOCKER="registry.gitlab.com/ais-io/saleportal/saleportal_backend:${BRANCH_NAME}_${SHORT_SHA}"

echo "BRANCH_NAME: $BRANCH_NAME"
echo "SHORT_SHA: $SHORT_SHA"
echo "Building🔧 & Pushing➡️ Docker image: $TAG_DOCKER"

# 🐳 Build + Push image with Jib
./mvnw compile -Pprod -DskipTests jib:build \
  -Djib.to.image=${TAG_DOCKER} \
  -Djib.to.auth.username=<username> \
  -Djib.to.auth.password=<password>
