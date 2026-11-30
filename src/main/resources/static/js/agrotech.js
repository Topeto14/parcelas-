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

const filtrosParcelas = document.getElementById('filtrosParcelas');

if (filtrosParcelas) {
    const campoBusqueda = filtrosParcelas.querySelector('[name="q"]');
    const selectorCultivo = filtrosParcelas.querySelector('[name="cultivo"]');

    let temporizador;
    let peticionActual;
    let version = 0;

    function cancelarBusqueda() {
        clearTimeout(temporizador);
        peticionActual?.abort();
        version++;
    }

    async function actualizarParcelas() {
        cancelarBusqueda();

        const miVersion = version;
        const controlador = new AbortController();
        peticionActual = controlador;

        const parametros = new URLSearchParams(
            new FormData(filtrosParcelas)
        );

        const urlBusqueda = new URL(
            filtrosParcelas.dataset.busquedaUrl,
            window.location.origin
        );
        urlBusqueda.search = parametros.toString();

        const urlPagina = new URL(filtrosParcelas.action);
        urlPagina.search = parametros.toString();

        const resultados = document.getElementById('resultadosParcelas');
        resultados.setAttribute('aria-busy', 'true');

        try {
            const respuesta = await fetch(urlBusqueda, {
                signal: controlador.signal
            });

            if (!respuesta.ok) {
                throw new Error('No se pudo completar la búsqueda');
            }

            const html = await respuesta.text();

            if (miVersion !== version) {
                return;
            }

            const documento = new DOMParser().parseFromString(
                html,
                'text/html'
            );

            const nuevosResultados = documento.getElementById(
                'resultadosParcelas'
            );

            if (!nuevosResultados) {
                throw new Error('No se encontraron los resultados');
            }

            resultados.replaceWith(nuevosResultados);

            window.history.replaceState(null, '', urlPagina);

        } catch (error) {
            if (error.name !== 'AbortError' && miVersion === version) {
                window.location.assign(urlPagina);
            }
        } finally {
            if (miVersion === version) {
                document.getElementById('resultadosParcelas')
                    ?.removeAttribute('aria-busy');
            }
        }
    }

    campoBusqueda.addEventListener('input', () => {
        cancelarBusqueda();
        temporizador = setTimeout(actualizarParcelas, 300);
    });

    selectorCultivo.addEventListener('change', actualizarParcelas);

    filtrosParcelas.addEventListener('submit', (evento) => {
        evento.preventDefault();
        actualizarParcelas();
    });
}