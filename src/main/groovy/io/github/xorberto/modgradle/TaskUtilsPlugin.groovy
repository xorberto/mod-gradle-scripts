package io.github.xorberto.modgradle

import org.gradle.api.Project

class TaskUtilsPlugin extends ScriptResourcePlugin {
    @Override
    void apply(Project project) {
        applyBundledScript(project, 'taskutils.gradle')
    }
}
