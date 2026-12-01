package cz.kso.fabric.serviceinfo;

public record Revision(String name,
                       String version,
                       String apiVersion,
                       String buildTime,
                       String commit) {
}
