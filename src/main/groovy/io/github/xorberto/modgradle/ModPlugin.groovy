package io.github.xorberto.modgradle

import org.gradle.api.Project

class ModPlugin extends ScriptResourcePlugin {
    @Override
    void apply(Project project) {
        applyBundledScript(project, 'mod.gradle')
    }
}
