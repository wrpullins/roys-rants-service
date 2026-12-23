#!/bin/bash
set -euo pipefail

echo "Configuring automatic Let's Encrypt renewal..."

mkdir -p /etc/letsencrypt/renewal-hooks/deploy
mkdir -p /var/www/letsencrypt/.well-known/acme-challenge

cat > /etc/letsencrypt/renewal-hooks/deploy/reload-and-backup.sh <<'HOOK'
#!/bin/bash
set -euo pipefail

systemctl reload nginx

BACKUP="$(umask 077; mktemp /tmp/roys-rants-ssl-XXXXXX.tar.gz)"
trap 'rm -f "$BACKUP"' EXIT

tar -C /etc -czf "$BACKUP" letsencrypt

aws s3 cp \
    "$BACKUP" \
    s3://roys-rants-sslbackup-728573468444/certificates/api.roys-rants.com/letsencrypt.tar.gz \
    --sse AES256 \
    --region us-east-1
HOOK

chmod 700 /etc/letsencrypt/renewal-hooks/deploy/reload-and-backup.sh

# Remove the old reload-only hook to avoid duplicate reloads.
rm -f /etc/letsencrypt/renewal-hooks/deploy/reload-nginx.sh

systemctl enable --now certbot-renew.timer

echo "Certificate renewal configured."
