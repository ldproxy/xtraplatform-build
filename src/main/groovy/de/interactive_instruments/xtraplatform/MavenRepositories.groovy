package de.interactive_instruments.xtraplatform

class MavenRepositories {

    static final String RELEASES_READ = "https://mvn.iide.io/releases"
    static final String SNAPSHOTS_READ = "https://mvn.iide.io/snapshots"

    static final String RELEASES_WRITE = "https://dl.interactive-instruments.de/repository/maven-releases/"
    static final String SNAPSHOTS_WRITE = "https://dl.interactive-instruments.de/repository/maven-snapshots/"

    static String writeUrl(Object version) {
        version.toString().endsWith('SNAPSHOT') ? SNAPSHOTS_WRITE : RELEASES_WRITE
    }
}
