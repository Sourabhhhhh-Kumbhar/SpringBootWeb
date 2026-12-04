<%-- result.jsp : Result page rendered after the "addAlien" form is submitted.
     Displays the Alien object placed in the model by HomeController.addAlien. --%>
<%@page language="java" %>

<html>
    <head>
        <%-- Link the shared stylesheet served from src/main/resources/static --%>
        <link rel="stylesheet" type="text/css" href="style.css">
    </head>
    <body>
        <%-- Page heading --%>
        <h2>Welcome To Telusko</h2>

        <%-- EL expression: prints the "alien" model attribute via its toString() --%>
        <p> ${alien} </p>

    </body>
</html>
