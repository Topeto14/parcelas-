(() => {
    const clave = 'agrotech-tema';
    let tema = 'light';

    try {
        const guardado = localStorage.getItem(clave);

        if (guardado === 'dark' || guardado === 'light') {
            tema = guardado;
        }
    } catch {
        // El tema funciona aunque el almacenamiento no esté disponible.
    }

    document.documentElement.setAttribute('data-bs-theme', tema);

    document.addEventListener('DOMContentLoaded', () => {
        const boton = document.getElementById('alternarTema');
        const icono = document.getElementById('iconoTema');
        const texto = document.getElementById('textoTema');

        if (!boton || !icono || !texto) return;

        function actualizarBoton() {
            const oscuro = tema === 'dark';

            icono.className = oscuro
                ? 'bi bi-sun'
                : 'bi bi-moon-stars';

            texto.textContent = oscuro
                ? boton.dataset.textoClaro
                : boton.dataset.textoOscuro;

            boton.setAttribute(
                'aria-label',
                oscuro
                    ? boton.dataset.activarClaro
                    : boton.dataset.activarOscuro
            );

            boton.setAttribute('aria-pressed', String(oscuro));
        }

        actualizarBoton();

        boton.addEventListener('click', () => {
            tema = tema === 'dark' ? 'light' : 'dark';

            document.documentElement.setAttribute('data-bs-theme', tema);
            actualizarBoton();

            try {
                localStorage.setItem(clave, tema);
            } catch {
                // El cambio sigue funcionando durante esta página.
            }
        });
    });
})();