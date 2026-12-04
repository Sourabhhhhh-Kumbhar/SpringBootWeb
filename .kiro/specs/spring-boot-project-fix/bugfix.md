# Bugfix Requirements Document

## Introduction

The Spring Boot MVC project (telusko/SpringBootWeb1) fails to build and render correctly due to multiple defects: an invalid Spring Boot parent version, a non-existent Java version, non-existent Maven artifact IDs, malformed JSP HTML structure (premature `</body>` tags, missing opening `<body>` tags, a missing attribute quote), a broken HomeController caused by an unterminated comment block leaving a stray closing brace, and a wrong view name returned by the `home()` method. Additionally, none of the Java or JSP files contain explanatory comments. This document defines the defective behaviors, the expected behaviors after the fix, and the behaviors that must be preserved.

## Bug Analysis

### Current Behavior (Defect)

1.1 WHEN Maven resolves the project dependencies THEN the build fails because `spring-boot-starter-parent` version `4.1.2` does not exist in any Maven repository.
1.2 WHEN Maven compiles the project THEN the build fails or misbehaves because `<java.version>25</java.version>` is not a supported stable target for the Spring Boot release line in use.
1.3 WHEN Maven resolves dependencies THEN the build fails because `spring-boot-starter-webmvc` and `spring-boot-starter-webmvc-test` are not real artifact IDs.
1.4 WHEN index.jsp is rendered in a browser THEN the page structure is broken because a `</body>` closing tag appears before the body content and the opening `<body>` tag is missing.
1.5 WHEN index.jsp is rendered THEN the "Enter ID" input field is malformed because its attribute `id=aid"` is missing the opening quote.
1.6 WHEN result.jsp is rendered in a browser THEN the page structure is broken because a `</body>` closing tag appears before the body content and the opening `<body>` tag is missing.
1.7 WHEN HomeController.java is compiled THEN the class is malformed because the commented-out `add` method's closing brace `}` sits outside the comment block, producing a stray `}` that breaks the class structure.
1.8 WHEN the `home()` controller method returns `"index.jsp"` THEN Spring resolves the view to `/views/index.jsp.jsp` (view resolver prefix `/views/` and suffix `.jsp` are appended) and the home page is not found.

### Expected Behavior (Correct)

2.1 WHEN Maven resolves the project dependencies THEN the build SHALL resolve against the valid `spring-boot-starter-parent` version `3.4.1`.
2.2 WHEN Maven compiles the project THEN the compiler SHALL target a supported stable Java version (`21`).
2.3 WHEN Maven resolves dependencies THEN the build SHALL use the real artifacts `spring-boot-starter-web` and `spring-boot-starter-test` (test scope), with a Tomcat Jasper version matching the embedded Tomcat of Spring Boot 3.4.x.
2.4 WHEN index.jsp is rendered in a browser THEN the page SHALL have a well-formed structure with an opening `<body>` tag before the content and a single closing `</body>` tag after it.
2.5 WHEN index.jsp is rendered THEN the "Enter ID" input field SHALL have a properly quoted `id="aid"` attribute.
2.6 WHEN result.jsp is rendered in a browser THEN the page SHALL have a well-formed structure with an opening `<body>` tag before the content and a single closing `</body>` tag after it.
2.7 WHEN HomeController.java is compiled THEN the class SHALL be well-formed: the commented-out legacy `add` method SHALL be fully contained inside the comment block (or removed) with no stray closing brace outside it.
2.8 WHEN the `home()` controller method executes THEN it SHALL return the view name `"index"` so the resolver produces `/views/index.jsp`.

### Unchanged Behavior (Regression Prevention)

3.1 WHEN the `addAlien` endpoint receives `aid` and `aname` request parameters THEN the system SHALL CONTINUE TO build an `Alien` object, place it in the model as `alien`, and render the `result` view.
3.2 WHEN result.jsp renders the model THEN the EL expression `${alien}` SHALL CONTINUE TO display the alien's `toString()` output.
3.3 WHEN the application starts THEN `SpringBootWeb1Application` SHALL CONTINUE TO bootstrap via `SpringApplication.run` and component-scan the `com.telusko.SpringBootWeb1` package.
3.4 WHEN the view resolver resolves a logical view name THEN it SHALL CONTINUE TO apply the prefix `/views/` and the suffix `.jsp` from `application.properties`.
3.5 WHEN the form on index.jsp is submitted THEN it SHALL CONTINUE TO post to the `addAlien` action with fields `aid` and `aname`.
