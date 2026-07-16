fetch('/identificacion')
    .then(res => res.text())
    .then(data => {
        document.getElementById('identificacion').textContent = data;
    })
    .catch(() => {
        document.getElementById('identificacion').textContent = 'Error al cargar';
    });

fetch('/datos_personales')
    .then(res => res.json())
    .then(data => {
        document.getElementById('datosPersonales').innerHTML = `
            <ul>
                <li class="dato"><strong>Teléfono:</strong> ${data.telefono}</li>
                <li class="dato"><strong>Tipo de sangre:</strong> ${data.tipo_sangre}</li>
                <li class="dato"><strong>Edad:</strong> ${data.edad}</li>
                <li class="dato"><strong>Nacimiento:</strong> ${data.nacimiento}</li>
            </ul>
        `;
    })
    .catch(() => {
        document.getElementById('datosPersonales').textContent = 'Error al cargar';
    });
fetch('/viajes')
    .then(res => res.json())
    .then(data => {
        document.getElementById('proximoViaje').innerHTML = `
            <p class="dato"><strong>País:</strong> ${data.pais}</p>
            <p class="dato"><strong>Ciudad:</strong> ${data.ciudad}</p>
            <p class="dato"><strong>Días:</strong> ${data.dias}</p>
            <p class="dato"><strong>Presupuesto:</strong> $${data.presupuesto}</p>
        `;
    })
    .catch(() => {
        document.getElementById('proximoViaje').textContent = 'Error al cargar';
    });