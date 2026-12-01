package cz.kso.fabric;

import org.apache.maven.plugin.AbstractMojo;
import org.apache.maven.plugins.annotations.LifecyclePhase;
import org.apache.maven.plugins.annotations.Mojo;
import org.apache.maven.plugins.annotations.Parameter;
import org.apache.maven.project.MavenProject;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.concurrent.TimeUnit;

@Mojo(name = "generate-revision", defaultPhase = LifecyclePhase.GENERATE_RESOURCES)
public class GenerateRevisionMojo extends AbstractMojo {

    @Parameter(defaultValue = "${project}", readonly = true, required = true)
    private MavenProject project;

    @Override
    public void execute() {
        getLog().info("Name: " + project.getName());
        getLog().info("Version: " + project.getVersion());
        getLog().info("Artifact ID: " + project.getArtifactId());
        getLog().info("Group ID: " + project.getGroupId());
        getLog().info("Output directory: " + project.getBuild().getOutputDirectory());
        getLog().info("API version: " + project.getProperties().getProperty("api.version"));
        getLog().info("Build time: " + Instant.now());
        getLog().info("Commit: " + getGitCommit());
    }

    private String getGitCommit() {
        try {
            var process = new ProcessBuilder("git", "rev-parse", "HEAD")
                    .directory(project.getBasedir())
                    .redirectErrorStream(true)
                    .start();

            if (!process.waitFor(5, TimeUnit.SECONDS)) {
                process.destroyForcibly();
                getLog().warn("Git command timed out");
                return null;
            }

            if (process.exitValue() != 0) {
                getLog().warn("Unable to resolve Git commit");
                return null;
            }

            return new String(
                    process.getInputStream().readAllBytes(),
                    StandardCharsets.UTF_8
            ).trim();

        } catch (IOException e) {
            getLog().warn("Git is unavailable", e);
            return null;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return null;
        }
    }
}
