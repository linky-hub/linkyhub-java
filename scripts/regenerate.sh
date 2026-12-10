#!/usr/bin/env bash
# Regenerates src/main/java/net/linkyhub/{api,model,client} and docs/ from the OpenAPI spec.
# Needs Node (npx) and a JDK 11+. Hand-written code lives in net.linkyhub and is never touched.
set -euo pipefail
cd "$(dirname "$0")/.."
# Fetch the latest spec: the linkyhub-openapi repo first, the live API as a fallback.
curl -fsSL https://raw.githubusercontent.com/linky-hub/linkyhub-openapi/main/openapi.json -o spec/openapi.json \
  || curl -fsSL https://linkyhub.net/api/v3/openapi.json -o spec/openapi.json
tmp=$(mktemp -d); trap 'rm -rf "$tmp"' EXIT
node scripts/prepare-spec.js spec/openapi.json "$tmp/spec.json"
npx -y @openapitools/openapi-generator-cli generate -i "$tmp/spec.json" -g java --library okhttp-gson -o "$tmp/out" \
  --global-property apiTests=false,modelTests=false \
  --additional-properties=invokerPackage=net.linkyhub.client,apiPackage=net.linkyhub.api,modelPackage=net.linkyhub.model,hideGenerationTimestamp=true,artifactId=linkyhub,groupId=net.linkyhub
for d in api model client; do rm -rf src/main/java/net/linkyhub/$d; mkdir -p src/main/java/net/linkyhub; cp -R "$tmp/out/src/main/java/net/linkyhub/$d" src/main/java/net/linkyhub/; done
rm -rf docs && cp -R "$tmp/out/docs" docs
