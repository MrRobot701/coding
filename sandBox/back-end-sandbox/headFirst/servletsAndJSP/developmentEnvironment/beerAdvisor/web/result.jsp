<%@ page import="java.util.*"%>
<html>
    <head>
        <meta charset="utf-8">
        <title>My jsp</title>
    </head>
    <body>
        <h1 align="center">Beer Recommendations JSP</h1>
        <%
           List<String> styles = (List<String>)request.getAttribute("styles");
           Iterator<String> iterator = styles.iterator();
           while(iterator.hasNext()) {
               out.println("<br>try: " + iterator.next());
           }
           out.println("<br> fuck you");
        %>
    </body>
</html>
