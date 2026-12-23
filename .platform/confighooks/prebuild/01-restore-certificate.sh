#!/bin/bash
set -euo pipefail

DOMAIN="api.roys-rants.com"
BUCKET="roys-rants-sslbackup-728573468444"
KEY="certificates/${DOMAIN}/letsencrypt.tar.gz"
BACKUP="$(umask 077; mktemp /tmp/roys-rants-ssl-XXXXXX.tar.gz)"

trap 'rm -f "$BACKUP"' EXIT

echo "Checking Let's Encrypt certificate..."

CERT="/etc/letsencrypt/live/${DOMAIN}/fullchain.pem"
KEYFILE="/etc/letsencrypt/live/${DOMAIN}/privkey.pem"

if [[ -s "$CERT" && -s "$KEYFILE" ]] &&
   openssl x509 -in "$CERT" -noout -checkend 2592000 >/dev/null 2>&1; then
    echo "Existing certificate is valid for at least 30 days. Skipping restore."
    exit 0
fi

echo "Restoring Let's Encrypt certificate from S3..."

command -v aws >/dev/null || {
    echo "ERROR: AWS CLI is not installed"
    exit 1
}

if ! command -v certbot >/dev/null; then
    dnf install -y certbot
fi

aws s3 cp "s3://${BUCKET}/${KEY}" "$BACKUP" --region us-east-1

tar -tzf "$BACKUP" >/dev/null
tar -xzf "$BACKUP" -C /etc --no-same-owner

chmod 700 /etc/letsencrypt

test -s "$CERT"
test -s "$KEYFILE"

echo "Let's Encrypt certificate restored successfully."