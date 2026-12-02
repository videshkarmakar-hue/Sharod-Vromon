# Deployment — Sharad Vromon (শারদ ভ্রমণ)

This project is **not** a Gradle project. It is a decompiled/rebuilt APK tree
(`apktool-output/`) that is built with `apktool`, aligned with `zipalign` and
signed with `apksigner`. Releases are published on GitHub Releases, and the app's
in-app updater reads them directly.

## 1. Prerequisites

| Tool | Purpose | Typical location |
| --- | --- | --- |
| JDK 17 | `keytool`, `apksigner` runtime | system path |
| apktool 2.9+ | rebuild `/` decode | `apktool` on `PATH` |
| Android build-tools 34+ | `zipalign`, `apksigner`, `dexdump` | `%LOCALAPPDATA%\Android\Sdk\build-tools\<ver>` |

The build scripts expect `apktool`, `zipalign`, `keytool` and `apksigner` on
`PATH`. In Git Bash you can prepend the build-tools folder:

```bash
export PATH="/c/Users/$USER/AppData/Local/Android/Sdk/build-tools/36.0.0:$PATH"
```

## 2. Version rules (important)

Version information lives in `apktool-output/apktool.yml`:

```yaml
versionCode: 5110
versionName: V5.1.1.0
```

The in-app updater compares the **versionCode** of the newest GitHub release with
the installed app:

* release `versionCode` **greater** than the installed one → update offered;
* equal or lower → "you are up to date" (or the APK is rejected with
  *"downloaded APK version … is not newer than current"*).

So **every release must bump `versionCode`** (e.g. `5110` → `5111` → `5112`).
`versionName` is display-only; the release tag is derived from it (`V5.1.1.0` →
tag `v5.1.1.0`).

Edit `apktool-output/apktool.yml` before building:

```bash
sed -i 's/versionCode: 5110/versionCode: 5111/; s/versionName: V5.1.1.0/versionName: V5.1.1.1/' apktool-output/apktool.yml
```

### How the app decides now

* The installed `versionCode` is read from `PackageManager` at runtime, so the app
  can never "believe" it is an older build than it really is. That mismatch is
  exactly what made an update download and then get rejected as *not newer*,
  forever.
* `versionCode` in `apktool.yml` **must equal the digits of the release tag**
  (`V5.1.1.3` → `5113`). The workflow now refuses to publish when they differ,
  and writes `versionCode: <n>` into the release body itself.
* Upload the **signed** APK as the asset (`…-signed.apk`). The updater prefers a
  signed asset and never picks `unsigned` / `unaligned` build artifacts.

## 3. Local debug build (Windows)

Double-click `build-debug-apk.bat`, or run the equivalent steps:

```bash
rm -rf build/debug && mkdir -p build/debug
apktool b apktool-output -o build/debug/unsigned.apk
zipalign -p -f 4 build/debug/unsigned.apk build/debug/aligned.apk
apksigner sign --ks "$USERPROFILE/.android/debug.keystore" \
  --ks-pass pass:android --key-pass pass:android \
  --out build/debug/Sharod-Vromon-debug.apk build/debug/aligned.apk
apksigner verify --print-certs build/debug/Sharod-Vromon-debug.apk
```

Output: `build/debug/Sharod-Vromon-debug.apk`.

## 4. Signing key — the one thing that breaks in-app updates

Android only installs an update over an existing app if **both APKs are signed
with the same key**. If the keys differ the install fails with
`INSTALL_FAILED_UPDATE_INCOMPATIBLE`.

`.github/workflows/release-apk.yml` currently creates a **brand-new debug
keystore on every run**, so every published APK has a different signature and
can never update an installed copy. To make in-app updates work, use one fixed
keystore for all releases:

1. Create (or reuse) a release keystore and keep it out of git:

   ```bash
   keytool -genkeypair -v -keystore sharod-release.jks \
     -alias sharod -keyalg RSA -keysize 2048 -validity 10000 \
     -dname "CN=Sharad Vromon, O=Sharad Vromon, C=BD"
   ```

2. Base64-encode it:
   `base64 -w0 sharod-release.jks > keystore.b64`
3. Add repository secrets: `KEYSTORE_BASE64`, `KEYSTORE_PASSWORD`,
   `KEY_ALIAS`, `KEY_PASSWORD`.
4. In the workflow, replace the "create debug keystore if missing" block with a
   decode-sign using those secrets:

   ```yaml
   - name: Decode keystore
     run: echo "$KEYSTORE_BASE64" | base64 -d > "$RUNNER_TEMP/release.jks"
     env:
       KEYSTORE_BASE64: ${{ secrets.KEYSTORE_BASE64 }}
   ```

   ```bash
   apksigner sign --ks "$RUNNER_TEMP/release.jks" \
     --ks-pass "pass:$KEYSTORE_PASSWORD" \
     --ks-key-alias "$KEY_ALIAS" \
     --key-pass "pass:$KEY_PASSWORD" \
     --out "$SIGNED" "$ALIGNED"
   ```

**Users who installed the current debug-signed build must uninstall it once**
before they can install a release-signed build.

## 5. Publishing a release

### Option A — GitHub Actions (recommended)

`.github/workflows/release-apk.yml`, manual trigger (`workflow_dispatch`):

* optional inputs: `version` (e.g. `5.1.1.1`), `release_notes`;
* builds `apktool-output`, aligns, signs, writes `SHA256SUMS.txt`;
* creates release tag `v<version>` with asset
  `Sharod-Vromon-<version>-DEBUG.apk`.

Steps: bump `versionCode`/`versionName` in `apktool-output/apktool.yml` → commit
→ Actions → **Build & Publish Android APK Release** → Run workflow. The tag must
not already exist (the workflow fails if it does).

> Note: `.github/workflows/release.yml` is byte-identical to
> `release-apk.yml`. Keep one (delete the other) so the same workflow does not
> appear twice in the Actions list.

### Option B — manual, from a local build

```bash
gh release create "v5.1.1.1" \
  build/debug/Sharod-Vromon-debug.apk \
  --title "Sharod Vromon v5.1.1.1" \
  --notes "versionCode: 5111"
```

## 6. Release format the in-app updater expects

The app calls `https://api.github.com/repos/videshkarmakar-hue/Sharod-Vromon/releases/latest`
and parses the GitHub release object (`GithubReleaseParser`) as follows:

| Field | Source |
| --- | --- |
| versionName | `tag_name`, leading `v` stripped |
| versionCode | `versionCode: <number>` in the release **body**; if absent, digits in the tag (`v5.1.1.1` → `5111`); default `1` |
| downloadUrl | first release asset whose name ends in `.apk` with an `https://` URL |
| releaseNotes | up to the first 10 lines of the body |
| mandatory | the release JSON's `mandatory` flag; absent → `false`, so a broken release can never wall the app |

**Always put `versionCode: <n>` in the release body** — it is the most reliable
source. A release without it falls back to tag digits, which can be lower than
the installed `versionCode` and silently produce "already up to date".

Example release body:

```
versionCode: 5111
- Fixed in-app update check
- Performance improvements
```

## 7. Verifying a release

```bash
# what the updater sees
curl -s https://api.github.com/repos/videshkarmakar-hue/Sharod-Vromon/releases/latest \
  | grep -E '"tag_name"|"browser_download_url"'

# installed vs released signature (must match for updates to install)
apksigner verify --print-certs build/debug/Sharod-Vromon-debug.apk

# install and check the dialog
adb install -r build/debug/Sharod-Vromon-debug.apk
```

## 8. Troubleshooting

| Symptom | Cause / fix |
| --- | --- |
| "Unable to check for updates: Missing 'versionName'" | GitHub release JSON was parsed as an app manifest — fixed by the `tag_name` branch in `UpdateRepository.parseManifestJson`. Rebuild required. |
| "Release is missing a valid versionCode" | No `versionCode:` in body and tagging unsupported — add `versionCode: <n>` to the release notes. |
| "You are up to date" right after publishing | Release `versionCode` ≤ installed `versionCode`. Bump `apktool.yml` and re-release. |
| `INSTALL_FAILED_UPDATE_INCOMPATIBLE` | Different signing key — see section 4 (uninstall once, or sign with the same keystore). |
| "downloaded APK version … is not newer than current" | The published asset is older than the tag claims. Bump `versionCode` together with `versionName`, upload the **signed** APK and put `versionCode: <n>` in the release body (the workflow now does the last two and blocks the first). |
| Workflow: "Release v… already exists" | Delete the release/tag or bump the version. |
| `apktool b` smali errors | Fix the offending `.smali` — do not bypass; apktool validates registers/labels at build time. |
