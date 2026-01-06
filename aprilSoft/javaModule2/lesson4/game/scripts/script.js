let tm;
let cars;
let carsX;
let gameBegin = false;
let defaultX = 680;

function go() {
    if (gameBegin) return;

    gameBegin = true;
    cars = [];
    for (let i = 0; i < 5; i++) {
        cars[i] = document.getElementById("car"+i);
        cars[i].style.border = "none";
    }
    carsX = [];
    for (let i = 0; i < 5; i++) {
        carsX[i] = defaultX;
    }
    tm = window.setInterval(timerGo, 50);
}

function timerGo() {
    for (let i = 0; i < 5; i++) {
        carsX[i] = carsX[i] - Math.floor(Math.random()*7 + 2);
        if (carsX[i] <=0) {
            window.clearInterval(tm)
            gameBegin = false;
            cars[i].style.border = "5px ridge green";
            return;
        }
        cars[i].style.left = ""+carsX[i]+"px";
    }
}

function reset() {
    for (car of cars) {
        car.style.left = "" + defaultX + "px";
        car.style.border = "none";
    }
}