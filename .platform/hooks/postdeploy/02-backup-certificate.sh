#!/bin/bash
set -euo pipefail

BUCKET="roys-rants-sslbackup-728573468444"
KEY="certificates/api.roys-rants.com/letsencrypt.tar.gz"
BACKUP="$(umask 077; mktemp /tmp/roys-rants-ssl-XXXXXX.tar.gz)"

trap 'rm -f "$BACKUP"' EXIT

echo "Backing up Let's Encrypt certificates to S3..."

tar -C /etc -czf "$BACKUP" letsencrypt
chmod 600 "$BACKUP"

aws s3 cp \
    "$BACKUP" \
    "s3://${BUCKET}/${KEY}" \
    --sse AES256 \
    --region us-east-1

echo "Certificate backup uploaded successfully."
