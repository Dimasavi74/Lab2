<!DOCTYPE html>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<html>
	<head>
  		<meta charset="utf-8">
  		<title>Страница результата</title>
  		<link rel="stylesheet" href="view/styles/style.css">
 	</head>
 	<body>
 	    <table width="99%" margin-left="1%">
        	<tr id="resultTd" rowspan=2>
        		<table class="colored" width="98%" id="resultTable">
        			<tr>
        				<th>X</th>
        				<th>Y</th>
        				<th>R</th>
        				<th>Результат</th>
        			</tr>
                    <tr>
                         <td align="center">${x}</td>
                         <td align="center">${y}</td>
                         <td align="center">${r}</td>
                         <td align="center">${result}</td>
                    </tr>
        		</table>
        	</tr>
            <tr>
                <a href="<c:url value='/processReq?r=${r}'/>">Вернуться на главную</a>
            </tr>
 	</body>
</html>