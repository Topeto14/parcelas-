const formulario = document.getElementById('filtros');
const resultados = document.getElementById('resultados');
let temporizador;
let peticionEnCurso;

function actualizarResultados() {
    clearTimeout(temporizador);
    temporizador = setTimeout(async () => {
        peticionEnCurso?.abort();
        peticionEnCurso = new AbortController();
        const parametros = new URLSearchParams(new FormData(formulario));
        try {
            const respuesta = await fetch(`${formulario.dataset.urlBuscar}?${parametros}`,
                { signal: peticionEnCurso.signal });
            resultados.innerHTML = await respuesta.text();
            history.replaceState(null, '', `?${parametros}`);
        } catch (error) {
            if (error.name !== 'AbortError') console.error(error);
        }
    }, 300);
}

if (formulario && resultados) {
    formulario.addEventListener('input', actualizarResultados);
    formulario.addEventListener('submit', (e) => {
        e.preventDefault();
        actualizarResultados();
    });
}