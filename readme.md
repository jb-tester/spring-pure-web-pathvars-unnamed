
check how the value-less `@PathVariable` annotations work in the pure Spring MVC project

- with `-parameters` option passed
- without this option

1. Deploy the project to Tomcat 11
2. on the index page, follow the link
3. check that the contents is displayed, all pathvars are resolved correctly
4. Comment-out the plugin configuration in the `pom.xml` to check
```xml
<plugin>
    <groupId>org.apache.maven.plugins</groupId>
    <artifactId>maven-compiler-plugin</artifactId>
    <version>3.14.1</version>
    <configuration>
        <parameters>true</parameters>
    </configuration>
</plugin>
```
5. re-deploy the app
6. follow the link:
attempt to display the page fails since the pathvariables can't be resolved.
   
 