
//console.log("Hello");
//console.log("I like pizza");

//window.alert("This is an alert!");
//window.alert("I like pizza");

//This is a comment, it is not executed by the computer

/*  
    This
    is
    a
    comment 
*/


/*let x;
x = 100;
let y = 50;
let z = x + y;

document.getElementById("myH1").innerHTML = "The result is: " + z;*/
/*let username;

function getUsername(){
    username = document.getElementById("myText").value;
    if(username != ""){
    document.getElementById("myH1").textContent = "Hello " + username;
    } else{
        window.alert("Please enter a username");
    }
}*/


/*function getRadius(){
    let radius = document.getElementById("myText").value;
    if(radius != "" && !isNaN(radius)){
        let area = Math.PI * radius * radius;
        document.getElementById("myH3").textContent = "The area of the circle is: " + area;
    } else{
        window.alert("Please enter a valid radius");
    }
}*/

const resetBtn = document.getElementById("resetBtn");
const increaseBtn = document.getElementById("increaseBtn");
const countLabel = document.getElementById("countLabel");
const decreaseBtn = document.getElementById("decreaseBtn");
const timeLabel = document.getElementById("time");
let count = 0;
let time = 0;
let infinite = true;

setInterval(actualizarReloj, 1000);
actualizarReloj();

function actualizarReloj() {
  const ahora = new Date();
  
  // Configuramos las opciones para excluir los segundos
  const opciones = { 
    hour: '2-digit', 
    minute: '2-digit', 
    hour12: false 
  };
  const horaFormateadaCompleta = ahora.toLocaleTimeString('it-IT');
  const horaFormateada = ahora.toLocaleTimeString('it-IT', opciones);
  console.log(horaFormateadaCompleta);
  document.getElementById('time').textContent = horaFormateada;
}

// Ejecutamos la función cada 1000 milisegundos (1 segundo)
setInterval(actualizarReloj, 1000);

// La llamamos una vez de inmediato para que no aparezca el 00:00:00 al cargar
actualizarReloj();

decreaseBtn.onclick = function(){
    count--;
    countLabel.textContent = count;
}

increaseBtn.onclick = function(){
    count++;
    countLabel.textContent = count;
}   
resetBtn.onclick = function(){
    count = 0;
    countLabel.textContent = count;
}   
