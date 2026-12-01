package cz.kso.fabric.serviceinfo;

import org.apache.maven.plugin.AbstractMojo;
import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugins.annotations.LifecyclePhase;
import org.apache.maven.plugins.annotations.Mojo;
import org.apache.maven.plugins.annotations.Parameter;
import org.apache.maven.project.MavenProject;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.util.concurrent.TimeUnit;

@Mojo(name = "generate-revision", defaultPhase = LifecyclePhase.GENERATE_RESOURCES)
public class GenerateRevisionMojo extends AbstractMojo {

    @Parameter(defaultValue = "${project}", readonly = true, required = true)
    private MavenProject project;

    @Override
    public void execute() throws MojoExecutionException {
        var revision = new Revision(
                project.getName(),
                project.getVersion(),
                project.getProperties().getProperty("api.version"),
                Instant.now().toString(),
                getGitCommit()
        );

        var outputDirectory = Path.of(
                project.getBuild().getOutputDirectory()
        );

        var revisionFile = outputDirectory.resolve(".revision");

        try {
            Files.createDirectories(outputDirectory);

            var mapper = new ObjectMapper();

            mapper.writerWithDefaultPrettyPrinter()
                    .writeValue(revisionFile.toFile(), revision);

            getLog().info("Revision generated: " + revisionFile);

        } catch (IOException | JacksonException e) {
            throw new MojoExecutionException(
                    "Unable to generate revision file", e
            );
        }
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
