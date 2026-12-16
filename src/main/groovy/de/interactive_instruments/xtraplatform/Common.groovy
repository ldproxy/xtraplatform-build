package de.interactive_instruments.xtraplatform

import org.gradle.api.Project
import org.gradle.api.publish.PublishingExtension

class Common {

    static void addPublishingRepos(Project project) {
        PublishingExtension publishing = project.extensions.publishing

        publishing.with {
            repositories {
                maven {
                    url MavenRepositories.writeUrl(project.rootProject.version)
                    credentials {
                        username project.rootProject.findProperty('deployUser') ?: ''
                        password project.rootProject.findProperty('deployPassword') ?: ''
                    }
                }
            }
        }
    }

}
