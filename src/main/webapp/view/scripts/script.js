var x = -4;
var yDef = 0; // Default
var n = 0;

function XChange(x_change) {
	x = x_change;
	document.getElementById("x").innerHTML = x;
}

function RChange(r_change) {
	r = r_change;
	document.getElementById("r").innerHTML = r;
	Reload();
	r = r_change;
    document.getElementById("r").innerHTML = r;
}

function Check() {
	yInputValue = document.getElementById("yInput").value;
	yInputValue = yInputValue.replace(",", ".");
	if (yInputValue.length == 0) {
		return 0;
	}
	else if ((!isNaN(parseFloat(yInputValue))) && parseFloat(yInputValue) >= -5 && parseFloat(yInputValue) <= 5) {
		return 1;
	}
	return -1;
}

function DrawDefault() {
    const canvas = document.getElementById("myCanvas");
    const ctx = canvas.getContext("2d");

    ctx.beginPath();
    ctx.moveTo(200, 0);
    ctx.lineTo(200, 400);

    ctx.stroke();

    ctx.beginPath();
    ctx.moveTo(0, 200);
    ctx.lineTo(400, 200);

    ctx.stroke();

    ctx.beginPath();
    ctx.arc(200, 200, r * 30, 0.5 * Math.PI, Math.PI);
    ctx.strokeStyle = "blue";
    ctx.stroke();


    ctx.rect(-r * 30/2 + 200, -r * 30 + 200, r * 30/2, r * 30);
    ctx.strokeStyle = "blue";
    ctx.stroke();

    ctx.beginPath();
    ctx.moveTo(200 + r * 30, 200);
    ctx.lineTo(200, 200 + r * 30 / 2);
    ctx.strokeStyle = "blue";
    ctx.stroke();

}

function InsertResultRow(n, x, y, r, result) {
	const table = document.getElementById('resultTable');
	const row = table.insertRow(1);
	const cellResult = row.insertCell(0);
	const cellR = row.insertCell(0);
	const cellY = row.insertCell(0);
	const cellX = row.insertCell(0);
	const cellN = row.insertCell(0);
	cellN.textContent = `${n}`;
	cellX.textContent = `${x}`;
	cellY.textContent = `${y}`;
	cellR.textContent = `${r}`;
	if (result == true) {	
		cellResult.textContent = 'Попал';
	} else {
		cellResult.textContent = 'Мимо';
	}
}

async function Reload() {
    const url = `/Lab2/processReq?r=${r}`;
    const response = await fetch(url, {method: `GET`}).then(response => response.text())
                     .then(html => {
                         document.open();
                         document.write(html);
                         document.close();
                     })
                     .catch(error => {
                         console.error('Error:', error);
                     });;
}

async function SendToServer(x, y, r) {
    const url = `/Lab2/processReq?x=${x}&y=${y}&r=${r}`;
    const response = await fetch(url, {method: "POST"}).then(response => response.text())
                     .then(html => {
                         document.open();
                         document.write(html);
                         document.close();
                     })
                     .catch(error => {
                         console.error('Error:', error);
                     });;
}

window.onload = async function() {``
	document.getElementById("x").innerHTML = x;
	document.getElementById("yInput").setAttribute("placeholder", yDef);
	document.getElementById("r").innerHTML = r;

	DrawDefault();

	const element = document.getElementById('myCanvas');
    const rect = element.getBoundingClientRect();
    const xCanvas = rect.left + window.scrollX;
    const yCanvas = rect.top + window.scrollY;

	document.addEventListener('click',
                    function (event) {
                        const mouseCanvasX = event.clientX + window.scrollX - xCanvas - (rect.width / 2)
                        const mouseCanvasY = event.clientY + window.scrollY - yCanvas - (rect.height / 2)
                        if (mouseCanvasX < 200 && mouseCanvasX > -200 && mouseCanvasY < 200 && mouseCanvasY > -200) {
                            SendToServer(mouseCanvasX / 30, -mouseCanvasY / 30, r);
                        }
                    }, false);

	let button = document.getElementById("mainButton");
	button.onclick = async function() {

		let y;
		if (Check() == -1) {
			document.forms["inputForm"].reportValidity();
			return -1;
		}
		else if (Check() == 0) {
			y = yDef;
		} 		else {

			y = parseFloat(document.getElementById("yInput").value);
			y = yInputValue.replace(",", ".");
		}
		SendToServer(x, y, r);
	}
}

