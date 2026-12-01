(() => {
    const clave = 'agrotech-tema';
    let tema = 'light';

    try {
        const guardado = localStorage.getItem(clave);

        if (guardado === 'dark' || guardado === 'light') {
            tema = guardado;
        }
    } catch {
        // La elección sigue funcionando si el navegador bloquea el almacenamiento.
    }

    document.documentElement.setAttribute('data-bs-theme', tema);

    document.addEventListener('DOMContentLoaded', () => {
        const boton = document.getElementById('alternarTema');
        const icono = document.getElementById('iconoTema');
        const texto = document.getElementById('textoTema');

        if (!boton || !icono || !texto) return;

        function actualizarBoton() {
            const oscuro = tema === 'dark';
            const etiqueta = oscuro ? 'Modo claro' : 'Modo oscuro';

            icono.className = oscuro
                ? 'bi bi-sun'
                : 'bi bi-moon-stars';

            texto.textContent = etiqueta;
            boton.setAttribute('aria-label', `Activar ${etiqueta.toLowerCase()}`);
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
                // El cambio se mantiene durante esta página.
            }
        });
    });
})();