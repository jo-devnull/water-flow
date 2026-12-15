$BRANCH = "1.20.1-forge"
$MOD_ID = "waterflow"
$VERSION = Select-String -Path "gradle.properties" -Pattern 'mod_version=(.*)' | % { $_.matches.groups[1].Value }
# push to github releases
gh release create "v$VERSION" "build/libs/$MOD_ID-$VERSION.jar" --target "$BRANCH" --title "v$VERSION" --fail-on-no-commits --generate-notes