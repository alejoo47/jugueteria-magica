let editandoProductoId = null;

function cargarCategorias() {
    fetch('/api/listar-categorias')
    .then(res => res.json())
    .then(categorias => {
        const select = document.getElementById('selectCategorias');
        if (!select) return;
        select.innerHTML = '<option value="" selected disabled>Seleccione una...</option>';
        categorias.forEach(cat => {
            select.innerHTML += `<option value="${cat.id_categoria}">${cat.nombre}</option>`;
        });
    })
    .catch(err => console.error(err));
}

function listarProductos() {
    fetch('/api/listar-categorias')
    .then(res => res.json())
    .then(categorias => {
        const nombresCat = {};
        categorias.forEach(c => nombresCat[c.id_categoria] = c.nombre);
        fetch('/api/listar-productos')
        .then(res => res.json())
        .then(productos => {
            const div = document.getElementById('contenedorTarjetas');
            const selectVenta = document.getElementById('ventaProducto');
            if (!div) return;
            div.innerHTML = ""; 
            if(selectVenta) selectVenta.innerHTML = '<option value="" selected disabled>Seleccione un juguete...</option>';
            productos.forEach(p => {
                let precioFormateado = p.precio.toLocaleString('es-CO');
                if(selectVenta && p.existencias > 0) {
                    selectVenta.innerHTML += `<option value="${p.id_producto}" data-precio="${p.precio}" data-stock="${p.existencias}">${p.nombre} ($${precioFormateado})</option>`;
                }
                div.innerHTML += `
                    <div class="col-md-6 mb-3">
                        <div class="card p-3 shadow-sm border-0" style="border-radius: 15px; border-left: 5px solid #0d6efd !important;">
                            <div class="d-flex justify-content-between align-items-start">
                                <div>
                                    <h6 class="fw-bold mb-0">${p.nombre}</h6>
                                    <small class="text-muted">Cat: <span class="text-primary fw-bold">${nombresCat[p.id_categoria] || 'No asignada'}</span></small>
                                </div>
                                <span class="badge bg-primary rounded-pill">$${precioFormateado}</span>
                            </div>
                            <hr class="my-2">
                            <div class="d-flex justify-content-between align-items-center">
                                <p class="small text-muted mb-0">Stock: ${p.existencias}</p>
                                <p class="small fw-bold mb-0 text-success">Total: $${(p.precio * p.existencias).toLocaleString('es-CO')}</p>
                            </div>
                            <div class="mt-3">
                                <button class="btn btn-sm btn-outline-warning me-1" onclick="prepararEdicion(${p.id_producto})"><i class="fas fa-edit"></i></button>
                                <button class="btn btn-sm btn-outline-danger" onclick="eliminarProducto(${p.id_producto})"><i class="fas fa-trash"></i></button>
                            </div>
                        </div>
                    </div>`;
            });
        });
    });
}

function calcularResumenVenta() {
    const select = document.getElementById('ventaProducto');
    const cantidad = document.getElementById('ventaCantidad').value;
    const resumenDiv = document.getElementById('resumenVenta');
    if (!select || !select.value || !resumenDiv) return;
    const option = select.options[select.selectedIndex];
    const precio = parseFloat(option.getAttribute('data-precio'));
    const stock = parseInt(option.getAttribute('data-stock'));
    
    if (cantidad > stock) {
        alert("Stock insuficiente. Máximo: " + stock);
        document.getElementById('ventaCantidad').value = stock;
        return;
    }
    if (cantidad > 0) {
        resumenDiv.innerHTML = `<div class="alert alert-info py-2 mb-0">Total: $${(precio * cantidad).toLocaleString('es-CO')}</div>`;
    } else {
        resumenDiv.innerHTML = "";
    }
}

window.onload = function() {
    listarProductos();
    cargarCategorias();

    const nombreDisplay = document.getElementById('nombreDisplay');
    const usuarioLogueado = localStorage.getItem('nombreUsuario');

    if (nombreDisplay && usuarioLogueado) {
    nombreDisplay.innerText = usuarioLogueado;
    }

    document.getElementById('formVenta')?.addEventListener('submit', function(e) {
        e.preventDefault();
        const idProducto = document.getElementById('ventaProducto').value;
        const cantidad = document.getElementById('ventaCantidad').value;
        const datos = new URLSearchParams();
        datos.append('id_producto', idProducto);
        datos.append('cantidad', cantidad);

        fetch('/api/realizar-venta', { method: 'POST', body: datos })
        .then(res => res.text())
        .then(res => {
            if(res === "OK") {
                alert("Venta exitosa");
                this.reset();
                document.getElementById('resumenVenta').innerHTML = "";
                listarProductos();
            } else {
                alert("Error al procesar: " + res);
            }
        });
    });

    document.getElementById('formJuguete')?.addEventListener('submit', function(e) {
        e.preventDefault();
        const datos = new URLSearchParams(new FormData(this));
        if (editandoProductoId) datos.append('id_producto', editandoProductoId);
        fetch('/api/productos', { method: editandoProductoId ? 'PUT' : 'POST', body: datos })
        .then(res => res.text())
        .then(res => {
            if(res === "OK") { 
                alert(editandoProductoId ? "Juguete actualizado" : "Juguete guardado"); 
                cancelarEdicion(); 
                listarProductos(); 
            }
        });
    });

    document.getElementById('formCategoria')?.addEventListener('submit', function(e) {
        e.preventDefault();
        const datos = new URLSearchParams();
        datos.append('nombre', document.getElementById('catNombre').value);
        datos.append('descripcion', document.getElementById('catDescripcion').value);
        datos.append('orden', document.getElementById('catOrden').value);
        datos.append('estado', 1); 
        fetch('/api/categorias', { method: 'POST', body: datos })
        .then(res => res.text())
        .then(res => {
            if(res === "OK") { alert("Categoría creada"); this.reset(); cargarCategorias(); }
        });
    });


    document.getElementById('formLogin')?.addEventListener('submit', function(e) {
    e.preventDefault();
    const datos = new URLSearchParams(new FormData(this));
    fetch('/api/login', { method: 'POST', body: datos })
    .then(res => res.text())
    .then(res => {
        if (res !== "ERROR") {
            localStorage.setItem('nombreUsuario', res); 
            window.location.href = "index.html";
        } else {
            alert("Credenciales incorrectas");
        }
    });
});
};

function cerrarSesion() {

    localStorage.removeItem('nombreUsuario');
    window.location.href = "login.html";

}


function cancelarEdicion() {
    editandoProductoId = null;
    const form = document.getElementById('formJuguete');
    if(form) form.reset();
    const btn = form?.querySelector('button[type="submit"]');
    if(btn) {
        btn.innerText = "Guardar Producto";
        btn.classList.replace('btn-warning', 'btn-success');
    }
    document.getElementById('btnCancelarEdit')?.remove();
}

function eliminarProducto(id) {
    if (confirm("¿Eliminar producto?")) {
        fetch(`/api/productos/${id}`, { method: 'DELETE' })
        .then(res => res.text())
        .then(res => { if (res === "OK") listarProductos(); });
    }
}

function prepararEdicion(id) {
    fetch(`/api/productos/${id}`)
    .then(res => res.json())
    .then(p => {
        const form = document.getElementById('formJuguete');
        form.querySelector('[name="nombre"]').value = p.nombre;
        form.querySelector('[name="precio"]').value = p.precio;
        form.querySelector('[name="existencias"]').value = p.existencias;
        form.querySelector('[name="id_categoria"]').value = p.id_categoria;
        editandoProductoId = id;
        
        const btn = form.querySelector('button[type="submit"]');
        btn.innerText = "Actualizar Juguete";
        btn.classList.replace('btn-success', 'btn-warning');
        
        if (!document.getElementById('btnCancelarEdit')) {
            const btnCancel = document.createElement('button');
            btnCancel.id = "btnCancelarEdit";
            btnCancel.type = "button";
            btnCancel.className = "btn btn-outline-secondary w-100 mt-2";
            btnCancel.innerText = "Cancelar Edición";
            btnCancel.onclick = cancelarEdicion;
            form.appendChild(btnCancel);
        }
        window.scrollTo({ top: 0, behavior: 'smooth' });
    });
}

function filtrarProductos() {
    const texto = document.getElementById('inputBusqueda').value.toLowerCase();
    const tarjetas = document.querySelectorAll('#contenedorTarjetas > div');
    tarjetas.forEach(t => {
        const nombre = t.querySelector('h6').innerText.toLowerCase();
        t.style.display = nombre.includes(texto) ? "block" : "none";
    });
}