## Change log
----------------------

Version 3.1-SNAPSHOT
-------------

CHANGED:

- update of gradle to new version 9.9.4
- update of gradle plugins: lombok to version 9.8.3, own-display and test-results-complete to 1.1, spotless to 8.12.0,
  version-catalog-update to 1.1.3 and versions to 0.67.0
- update of dependency lombok to new version 1.18.48, which is needed at compile time only
- update of test dependencies junit-jupiter to version 6.1.3 and junit-jupiter-extensions to 2
- the javadoc jar holds no web fonts any more, which made it about 4 MB larger; the pages use the fonts of the system

Version 3
-------------

**roboter 3 requires JDK 25 or newer, at build and at runtime.** Its classes are compiled for JDK 25 (class
file major 69) and do not load on an older JVM; stay on 2.1 for JDK 17 (#13).

CHANGED:

- the source of 2.1 is on GitHub (#7): the three commits it was built from had never been pushed, and
  five of its build files (gradle/apply-gradle-files.gradle, gradle-files.list, libs.versions.toml,
  tagging.gradle, version-catalog-update.gradle) had never been committed, because .gitignore hid
  /gradle. They are merged into develop as they were built
- a pre-commit hook refuses a commit whose files Spotless would format (#1)
- CI submits the Gradle dependency graph to GitHub (#3)
- .gitignore no longer hides /gradle (#5)
- randomizer 10.7, from 10.1, whose default generator was seeded with the current time
  (GHSA-395w-fmf5-xfj3, #9)
- publishing as in the rest of the family (#11): the Central Portal through the nmcp settings plugin, a
  release waiting for the maintainer (USER_MANAGED), the signing subkey through GPG_KEY_ID, signing that
  follows the key so a snapshot run rehearses the signature, a refused upload when only half of the key is
  set, and uploads only from CI, a release only from its RELEASE-* tag
- the README names the family's funding channels, GitHub Sponsors, Liberapay, Ko-fi and PayPal, and no
  cryptocurrency address any more (#15); its dead badges and links are replaced (#17)

Version 2.1
-------------

Released to Maven Central on 2026-08-24, built with Gradle 9.7.0 for JDK 17 (roboter-2.1.module).

CHANGED:

- built from a Gradle version catalog with bundles, and published through the Central Portal
- Gradle 9.7.0
- randomizer 10.1 at runtime (roboter-2.1.pom). randomizer before 10.5 seeds its default generator
  with the current time (GHSA-395w-fmf5-xfj3); raising it is planned for the next release

Version 2
-------------

CHANGED:

- update of jdk to version 17
- update of gradle to new version 8.4-rc-1
- update of lombok version to 1.18.30
- update of gradle plugin dependency io.freefair.gradle:lombok-plugin to new version 8.3
- update of com.github.ben-manes.versions.gradle.plugin to new version 0.48.0
- update of gradle-plugin dependency of 'com.diffplug.spotless:spotless-plugin-gradle' in version 6.21.0
- update of dependency randomizer to new minor version 10.1

Version 1
-------------

ADDED:

- new CHANGELOG.md file created

Notable links:
[keep a changelog](http://keepachangelog.com/en/1.0.0/) Don’t let your friends dump git logs into changelogs
