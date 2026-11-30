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