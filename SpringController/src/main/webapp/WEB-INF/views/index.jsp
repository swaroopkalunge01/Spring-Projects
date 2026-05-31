<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@page import = "java.util.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<h2>Hello World!</h2>
<%
String name=(String)request.getAttribute("name");
Integer id=(Integer)request.getAttribute("id");
@SuppressWarnings("unchecked")
List<String> friends = (List<String>) request.getAttribute("f");

%>
<h1>Name is <%=name%></h1>
<h1>Id id <%=id %></h1>
<%
    for(String s:friends){
%>
<h1><%=s%></h1>
<%
  }
%>
</body>
</html>