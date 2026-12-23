# Service Info Library

[![Validation](https://img.shields.io/github/actions/workflow/status/kso-fabric/lib-service-info/validate.yml?event=pull_request&label=validation&style=flat&logo=githubactions&logoColor=white)](https://github.com/kso-fabric/lib-service-info/actions/workflows/validate.yml) [![Release](https://img.shields.io/github/actions/workflow/status/kso-fabric/lib-service-info/release.yml?branch=main&label=release&style=flat&logo=githubactions&logoColor=white)](https://github.com/kso-fabric/lib-service-info/actions/workflows/release.yml) [![Release version](https://img.shields.io/github/v/tag/kso-fabric/lib-service-info?sort=semver&filter=v%2A.%2A.%2A&label=version&color=b91c1c&style=flat)](https://github.com/kso-fabric/lib-service-info/tags) ![Java: 25](https://img.shields.io/badge/Java-25-b45309?style=flat) ![Spring Boot: 4.1.1](https://img.shields.io/badge/Spring%20Boot-4.1.1-43853d?style=flat&logo=springboot&logoColor=white) ![Build: Maven](https://img.shields.io/badge/Build-Maven-b91c1c?style=flat&logo=apachemaven&logoColor=white)

Contains maven plugin for generating `.revision` file in `jar` and Spring starter for opening revision endpoint.

```xml
<!-- Starter -->
<dependency>
    <groupId>cz.kso.fabric</groupId>
    <artifactId>service-info-spring-boot-starter</artifactId>
</dependency>
```

```xml
<!-- Plugin -->
<plugin>
    <groupId>cz.kso.fabric</groupId>
    <artifactId>service-info-maven-plugin</artifactId>
    <executions>
        <execution>
            <goals>
                <goal>generate-revision</goal>
            </goals>
        </execution>
    </executions>
</plugin>
```

## Configuration

Fully optional. Shown default values.

```yaml
cz:
  kso:
    fabric:
      service-info:
        path: /info
        enabled: true
```

## Build Metadata

The API version is specified in the consuming project's `pom.xml`:

```xml
<properties>
    <api.version>1.2.3</api.version>
</properties>
```

The `.revision` file is generated during the `generate-resources`
phase and included in the resulting JAR.

## Endpoint

`GET /info`

```json
{
    "name": "Storage",
    "version": "0.3.4",
    "apiVersion": "0.2.1",
    "buildTime": "2026-12-01T22:20:42Z",
    "commit": "a3b57af488d1b47e9da9fe652faf718f760460c7"
}
```
