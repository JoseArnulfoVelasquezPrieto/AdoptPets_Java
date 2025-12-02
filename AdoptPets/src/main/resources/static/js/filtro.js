async function filtrarMascotas() {
    const especie = document.getElementById("especie").value;
    const sexo = document.getElementById("sexo").value;

    const url = `/api/mascotas/filtrar?especie=${especie}&sexo=${sexo}`;

    const respuesta = await fetch(url);
    const datos = await respuesta.json();

    const contenedor = document.getElementById("mascotas");
    contenedor.innerHTML = "";

    datos.forEach(p => {
        contenedor.innerHTML += `
            <div class="card">
                <h3>${p.nombre}</h3>
                <p><strong>Especie:</strong> ${p.especie}</p>
                <p><strong>Raza:</strong> ${p.raza}</p>
                <p><strong>Edad:</strong> ${p.edad}</p>
                <p><strong>Sexo:</strong> ${p.sexo}</p>
            </div>
        `;
    });
}