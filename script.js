let slideAtual = 0;
const slidesContainer = document.getElementById('slides');
const totalSlides = document.querySelectorAll('.slide').length;
const indicadoresContainer = document.getElementById('indicadores');

for (let i = 0; i < totalSlides; i++) {
    const bolinha = document.createElement('span');
    bolinha.classList.add('bolinha');
    if (i === 0) bolinha.classList.add('ativa');
    bolinha.onclick = () => irParaSlide(i);
    indicadoresContainer.appendChild(bolinha);
}

const bolinhas = document.querySelectorAll('.bolinha');

function atualizarCarrossel() {
    slidesContainer.style.transform = `translateX(-${slideAtual * 100}%)`;
    bolinhas.forEach((b, index) => {
        b.classList.toggle('ativa', index === slideAtual);
    });
}

function mudarSlide(direcao) {
    slideAtual = (slideAtual + direcao + totalSlides) % totalSlides;
    atualizarCarrossel();
}

function irParaSlide(index) {
    slideAtual = index;
    atualizarCarrossel();
}

setInterval(() => {
    mudarSlide(1);
}, 5000);