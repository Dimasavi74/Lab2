<!DOCTYPE html>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<html>
	<head>
  		<meta charset="utf-8">
  		<title>Главная страница</title>
  		<script>var r = ${r}</script>
  		<script src="view/scripts/script.js"></script>
  		<link rel="stylesheet" href="view/styles/style.css">
 	</head>
 	<body>
		<header>
			<table cellpadding="0" cellspacing="0" width="100%">
				<tr style="text-align: center;" id="headInfo">
					<td width="60%"><h1>Савинов Дмитрий Александрович</h1></td>
					<td width="20%"><h1>P3231</h1></td>
					<td width="20%"><h1>467318</h1></td>
				</tr>
			</table>
		</header>
		<table width="99%" margin-left="1%">
			<tr>
				<td width="30%">
					<canvas id="myCanvas" width="400" height="400"></canvas>
				</td>
				<td id="resultTd" style="text-align: left; vertical-align: top;" rowspan=2>
					<table class="colored" width="98%" id="resultTable">
						<tr>
							<th><h2>№</h2></th>
							<th>X</th>
							<th>Y</th>
							<th>R</th>
							<th>Результат</th>
						</tr>
						<c:forEach items="${points}" var="point">
                            <tr>
                                <td>${point.getStrInd()}</td>
                                <td>${point.getStrX()}</td>
                                <td>${point.getStrY()}</td>
                                <td>${point.getStrR()}</td>
                                <td>${point.getStrRes()}</td>
                            </tr>
                        </c:forEach>
                        <script>
                            var canvas = document.getElementById("myCanvas");
                            var ctx = canvas.getContext("2d");

                            ctx.beginPath();
                            ctx.arc(200, 200, ${r} * 30, 0.5 * Math.PI, Math.PI);
                            ctx.lineTo(200, 200);
                            ctx.fillStyle = "blue";
                            ctx.fill();


                            ctx.rect(-r * 30/2 + 200, -${r} * 30 + 200, ${r} * 30/2, ${r} * 30);
                            ctx.fillStyle = "blue";
                            ctx.fill();

                            ctx.beginPath();
                            ctx.moveTo(200 + ${r} * 30, 200);
                            ctx.lineTo(200, 200 + ${r} * 30 / 2);
                            ctx.lineTo(200, 200);
                            ctx.fillStyle = "blue";
                            ctx.fill();

                            ctx.beginPath();
                            ctx.moveTo(200, 0);
                            ctx.lineTo(200, 400);

                            ctx.stroke();

                            ctx.beginPath();
                            ctx.moveTo(0, 200);
                            ctx.lineTo(400, 200);

                            ctx.stroke();
                        </script>
                        <script>
                            var canvas = document.getElementById("myCanvas");
                            var ctx = canvas.getContext("2d");
                            <c:forEach items="${points}" var="point">
                                ctx.beginPath();
                                ctx.arc(${point.getDoubleX()} * 30 + 200, -(${point.getDoubleY()}) * 30 + 200, 3, 0, 2 * Math.PI);

                                if (${point.getStrRes().equals("Попадание")}) {
                                    ctx.fillStyle = "green";
                                } else {
                                    ctx.fillStyle = "red";
                                }

                                ctx.fill();
                            </c:forEach>
                        </script>
					</table>
				</td>/
			</tr>
			<tr>
				<td>
					<form id="inputForm">
						<table id="inpTable" style="margin-left:2%;" >
							<tr>
								<th>X:</th>
								<td>
									<input type="radio" class="btn" name="xChangeButton" onclick="XChange(-4)" value="-4" checked>-4<br>
   									<input type="radio" class="btn" name="xChangeButton" onclick="XChange(-3)" value="-3">-3<br>
									<input type="radio" class="btn" name="xChangeButton" onclick="XChange(-2)" value="-2">-2<br>
									<input type="radio" class="btn" name="xChangeButton" onclick="XChange(-1)" value="-1">-1<br>
									<input type="radio" class="btn" name="xChangeButton" onclick="XChange(0)" value="0">0<br>
									<input type="radio" class="btn" name="xChangeButton" onclick="XChange(1)" value="1">1<br>
									<input type="radio" class="btn" name="xChangeButton" onclick="XChange(2)" value="2">2<br>
									<input type="radio" class="btn" name="xChangeButton" onclick="XChange(3)" value="3">3<br>
									<input type="radio" class="btn" name="xChangeButton" onclick="XChange(4)" value="4">4<br>
								</td>
								<td style="text-align: center;" width="10%"><output name="xOut"><div id="x"></output></td>
							</tr>
							<tr>
								<th>Y:</th>
								<td inputmode="numeric" colspan=2><input class="inp" id="yInput" type="text" placeholder=0 pattern="0*" required></td>
							</tr>
							<tr>
								<th>R:</th>
								<td>
									<input id="rBtn1" type="radio" class="btn" name="rChangeButton" onclick="RChange(1)" value="1">1<br>
									<input id="rBtn2" type="radio" class="btn" name="rChangeButton" onclick="RChange(2)" value="2">2<br>
									<input id="rBtn3" type="radio" class="btn" name="rChangeButton" onclick="RChange(3)" value="3">3<br>
									<input id="rBtn4" type="radio" class="btn" name="rChangeButton" onclick="RChange(4)" value="4">4<br>
									<input id="rBtn5" type="radio" class="btn" name="rChangeButton" onclick="RChange(5)" value="5">5<br>
									<script>document.getElementById("rBtn" + ${r}).checked = true</script>
								</td>
								<td style="text-align: center;" width="10%"><output name="rOut"><div style="color: white">${r}</div></output></td>
							</tr>
						</table>
						<br>
						<button style="margin-left: 30%; margin-bottom: 10%; width: 35%; height: 40px;" class="btn" type="button" id="mainButton" type="submit">Проверить</button>
					</form>
				</td>
			</tr>
		</table>

 	</body>
</html>/