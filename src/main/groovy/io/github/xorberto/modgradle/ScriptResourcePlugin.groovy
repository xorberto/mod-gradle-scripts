package io.github.xorberto.modgradle

import org.gradle.api.Plugin
import org.gradle.api.Project

import java.nio.charset.StandardCharsets
import java.security.MessageDigest

abstract class ScriptResourcePlugin implements Plugin<Project> {

    protected void applyBundledScript(Project project, String scriptName) {
        String resourcePath = "/io/github/xorberto/modgradle/${scriptName}"
        byte[] scriptBytes
        try (InputStream stream = getClass().getResourceAsStream(resourcePath)) {
            if (stream == null) {
                throw new IllegalStateException("Bundled Gradle script not found: ${resourcePath}")
            }
            scriptBytes = stream.readAllBytes()
        }

        String hash = MessageDigest.getInstance('SHA-256')
                .digest(scriptBytes)
                .collect { String.format('%02x', it) }
                .join()

        File cacheDir = new File(project.gradle.gradleUserHomeDir, "caches/io.github.xorberto.modgradle/${hash}")
        File cachedScript = new File(cacheDir, scriptName)
        if (!cachedScript.exists()) {
            cacheDir.mkdirs()
            File tempFile = new File(cacheDir, "${scriptName}.${UUID.randomUUID()}.tmp")
            tempFile.write(new String(scriptBytes, StandardCharsets.UTF_8), 'UTF-8')
            tempFile.renameTo(cachedScript)
            if (!cachedScript.exists()) {
                cachedScript.write(new String(scriptBytes, StandardCharsets.UTF_8), 'UTF-8')
            }
        }

        project.apply(from: cachedScript)
    }
}
