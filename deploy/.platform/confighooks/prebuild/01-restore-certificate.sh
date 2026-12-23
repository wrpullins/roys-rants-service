#!/bin/bash
set -euo pipefail

BUCKET="roys-rants-sslbackup-728573468444"
KEY="certificates/api.roys-rants.com/letsencrypt.tar.gz"
BACKUP="/tmp/roys-rants-letsencrypt.tar.gz"

echo "Restoring Let's Encrypt certificate..."

# Ensure AWS CLI and Certbot are available
command -v aws >/dev/null || {
    echo "ERROR: AWS CLI is not installed"
    exit 1
}

if ! command -v certbot >/dev/null; then
    dnf install -y certbot
fi

# Download the encrypted certificate backup
aws s3 cp \
    "s3://${BUCKET}/${KEY}" \
    "${BACKUP}" \
    --region us-east-1

chmod 600 "${BACKUP}"

# Restore certificates and renewal configuration
tar -xzf "${BACKUP}" -C /etc \
    --no-same-owner

chmod 700 /etc/letsencrypt
rm -f "${BACKUP}"

# Check that the certificate was restored
test -s /etc/letsencrypt/live/api.roys-rants.com/fullchain.pem
test -s /etc/letsencrypt/live/api.roys-rants.com/privkey.pem

echo "Let's Encrypt certificate restored successfully."