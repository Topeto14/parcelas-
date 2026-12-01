const modalEliminar = document.getElementById('modalEliminar');

if (modalEliminar) {
    modalEliminar.addEventListener('show.bs.modal', (evento) => {
        const boton = evento.relatedTarget;

        modalEliminar.querySelector('#modalEliminarForm').action =
            boton.dataset.url;

        modalEliminar.querySelector('#modalEliminarNombre').textContent =
            boton.dataset.nombre;
    });
}

const cantidadKg = document.getElementById('cantidadKg');

if (cantidadKg) {
    function validarCantidad() {
        const cantidad = cantidadKg.valueAsNumber;

        cantidadKg.setCustomValidity(
            cantidad <= 0
                ? 'La cantidad debe ser mayor que cero.'
                : ''
        );
    }

    cantidadKg.addEventListener('input', validarCantidad);
    validarCantidad();
}

(() => {
    const formulario = document.getElementById('filtrosParcelas');
    const resultados = document.getElementById('resultadosParcelas');

    if (!formulario || !resultados) return;

    let temporizador;
    let peticionEnCurso;
    let version = 0;

    async function actualizarResultados() {
        clearTimeout(temporizador);
        peticionEnCurso?.abort();

        const versionActual = ++version;
        const controlador = new AbortController();
        peticionEnCurso = controlador;

        const parametros = new URLSearchParams(new FormData(formulario));

        const urlBusqueda = new URL(
            formulario.dataset.busquedaUrl,
            window.location.href
        );
        urlBusqueda.search = parametros.toString();

        const urlPagina = new URL(formulario.action);
        urlPagina.search = parametros.toString();

        resultados.setAttribute('aria-busy', 'true');

        try {
            const respuesta = await fetch(urlBusqueda, {
                signal: controlador.signal
            });

            if (!respuesta.ok) {
                throw new Error('No se pudo completar la búsqueda');
            }

            const html = await respuesta.text();

            if (versionActual !== version) return;

            const documento = new DOMParser().parseFromString(
                html, 'text/html'
            );
            const nuevosResultados = documento.getElementById(
                'resultadosParcelas'
            );

            if (!nuevosResultados) {
                throw new Error('No se encontró el fragmento de resultados');
            }

            resultados.innerHTML = nuevosResultados.innerHTML;
            history.replaceState(null, '', urlPagina);
        } catch (error) {
            if (error.name !== 'AbortError' && versionActual === version) {
                window.location.assign(urlPagina);
            }
        } finally {
            if (versionActual === version) {
                resultados.removeAttribute('aria-busy');
            }
        }
    }

    formulario.querySelector('[name="q"]').addEventListener('input', () => {
        clearTimeout(temporizador);
        peticionEnCurso?.abort();
        version++;
        resultados.removeAttribute('aria-busy');

        temporizador = setTimeout(actualizarResultados, 300);
    });

    formulario.querySelector('[name="cultivo"]').addEventListener(
        'change', actualizarResultados
    );

    formulario.addEventListener('submit', (evento) => {
        evento.preventDefault();
        actualizarResultados();
    });
})();
