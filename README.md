# Service Info Library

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
