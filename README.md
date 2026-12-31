# Eclipse Ignore Helper Maven Plugin

[![OpenSSF Best Practices](https://www.bestpractices.dev/projects/11316/badge)](https://www.bestpractices.dev/projects/11316)
[![OpenSSF Scorecard](https://api.scorecard.dev/projects/github.com/ronnypolley/ecliseignorehelper/badge)](https://scorecard.dev/viewer/?uri=github.com/ronnypolley/ecliseignorehelper)

This project is a Apache Maven plugin, which can be used to make the Eclipse IDE ignore some warnings on (generated) code.
Using the Eclipse IDE buildin functionality of ignore unwanted warnings on some folders in the classpath, this plugin adds the desired folders to the .classpath file.

## Quality status

Displays the quality state of the `main`-branch from SonarQube.io:

[![Quality Gate Status](https://sonarcloud.io/api/project_badges/measure?project=ronnypolley_ecliseignorehelper&metric=alert_status)](https://sonarcloud.io/summary/new_code?id=ronnypolley_ecliseignorehelper)
[![Security Rating](https://sonarcloud.io/api/project_badges/measure?project=ronnypolley_ecliseignorehelper&metric=security_rating)](https://sonarcloud.io/summary/new_code?id=ronnypolley_ecliseignorehelper)
[![Vulnerabilities](https://sonarcloud.io/api/project_badges/measure?project=ronnypolley_ecliseignorehelper&metric=vulnerabilities)](https://sonarcloud.io/summary/new_code?id=ronnypolley_ecliseignorehelper)

## Usage

Simply add the plugin to our `pom.xml`, like
```
<plugin>
    <groupId>de.random-words</groupId>
	<artifactId>eclipse-ignore-helper-maven-plugin</artifactId>
	<version>1.0.5-SNAPSHOT</version>
    <executions>
        <execution>
            <id>ignore</id>
            <phase>process-resources</phase>
            <goals>
                <goal>ignorePaths</goal>
            </goals>
            <configuration>
                <ignorePaths>
                    <ignorePath>relative_path_1</ignorePath>
                    <ignorePath>relative_path_n</ignorePath>
                </ignorePaths>
            </configuration>
        </execution>
    </executions>
</plugin>
```

This would add the attribute tag `ignore_optional_problems` to the path specified.

```
<classpathentry kind="src" output="target/test-classes" path="relative_path_1">
    <attributes>
        <attribute name="optional" value="true"/>
        <attribute name="maven.pomderived" value="true"/>
        <attribute name="ignore_optional_problems" value="true">
    </attributes>
</classpathentry>
```

### Use a different .classpath file

By default, the plugin updates `.classpath` in the project directory. If VS Code stores
it elsewhere, pass the path to the existing file when you build.

```sh
mvn "-DeclipseIgnoreHelper.classpathFile=/path/to/workspace metadata/.classpath" process-resources
```

For a shared location, add `<classpathFile>metadata/.classpath</classpathFile>` alongside
`<ignorePaths>` in the configuration above. Relative paths resolve from the project directory.

## Build Eclipse-Ignore-Helper

As this is a Apache Maven project, it is easy as 
```
mvn verify
```
to build the project.
