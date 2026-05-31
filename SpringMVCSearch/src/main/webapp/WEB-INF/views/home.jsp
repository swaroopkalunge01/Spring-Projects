<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!doctype html>
<html lang="en">
<head>
<!-- Required meta tags -->
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no">
<!-- Bootstrap CSS -->
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.0.0/dist/css/bootstrap.min.css" integrity="sha384-Gn5384xqQ1aoWXA+058RXPxPg6fy4IWvTNh0E263XmFcJlSAwiGgFAW/dAiS6JXm" crossorigin="anonymous">
<link href="<c:url value="/resources/css/style.css"/>">
<script src="<c:url value="/resources/Js/script.js"/>"></script>
</head>
<body>
<img src="<c:url value="/resources/image/Rose.jpg"/>">
<div class="container">
<div class="card mx-auto mt-5 bg-primary" style="width:50%;">
<div class="card-body py-5">
<h3 class="text-center text-white" style="text-transform:uppercase">My Search</h3>
<form action="search" class="mt-3">
<div class="form-group">
<input type="text" name="querybox" placeholder="Enter your Keyword" class="form-control"/>
</div>
<div class="container text-center">
<button class="btn btn-outline-light">Search</button>
</div>
</form>
</div>
</div>
</div>

</body>
</html>