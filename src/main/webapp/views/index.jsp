<%-- index.jsp : Home page with a simple form that collects an Alien's ID and name
     and submits them to the "addAlien" controller endpoint. --%>
<%@page language="java" %>

<html>
    <head>
        <%-- Link the shared stylesheet served from src/main/resources/static --%>
        <link rel="stylesheet" type="text/css" href="style.css">
    </head>
    <body>
        <%-- Page heading --%>
        <h2>Telusko Calculator</h2>

        <%-- Form posts aid/aname as request parameters to HomeController.addAlien --%>
         <form action="addAlien">
                <label for="aid">Enter ID :</label>
                <input type="text" id="aid" name="aid"><br>
                <label for="aname">Enter Name :</label>
                <input type="text" id="aname" name="aname"><br>
                <input type="submit" value="Submit">
            </form>

    </body>
</html>
