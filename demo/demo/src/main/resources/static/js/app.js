const BASE_URL = 'http://localhost:9000/api';

function showView(name, btn) {
    document.querySelectorAll('.view').forEach(v => v.classList.remove('active'));
    document.querySelectorAll('.nav-btn').forEach(b => b.classList.remove('active'));
    document.getElementById('view-' + name).classList.add('active');
    btn.classList.add('active');
}

function initiales(nombre) {
    if (!nombre) return '??';
    const partes = nombre.trim().split(' ');
    return partes.length >= 2
        ? (partes[0][0] + partes[1][0]).toUpperCase()
        : partes[0].substring(0, 2).toUpperCase();
}

function formatFecha(fechaStr) {
    if (!fechaStr) return '—';
    const d = new Date(fechaStr);
    return d.toLocaleDateString('es-AR', { day: '2-digit', month: 'long', year: 'numeric' });
}

function formatPrecio(valor) {
    if (valor === null || valor === undefined) return '—';
    return '$' + Number(valor).toLocaleString('es-AR');
}

function nivelStock(cantidad, maximo) {
    const pct = (cantidad / maximo) * 100;
    if (pct >= 60) return 'alto';
    if (pct >= 30) return 'medio';
    return 'bajo';
}

async function fetchJson(url) {
    const res = await fetch(url);
    if (!res.ok) throw new Error(`Error ${res.status}: ${res.statusText}`);
    return res.json();
}

function mostrarError(contenedorId, mensaje) {
    document.getElementById(contenedorId).innerHTML =
        `<p class="error-msg">⚠️ ${mensaje}</p>`;
}

async function cargarMenu() {
    try {
        const menus = await fetchJson(`${BASE_URL}/menus`);
        if (!menus || menus.length === 0) {
            mostrarError('menu-recetas', 'No hay menús registrados.');
            return;
        }
        const menu = menus[0];

        // Nombre del gerente
        const gerente = menu.miGerente;
        document.getElementById('menu-gerente').textContent =
            gerente ? `Administrado por: ${gerente.nombre}` : '';

        // Recetas y alimentos
        const recetas = await fetchJson(`${BASE_URL}/recetas`);
        const alimentos = await fetchJson(`${BASE_URL}/alimentos`);

        const contenedor = document.getElementById('menu-recetas');

        if (!recetas || recetas.length === 0) {
            contenedor.innerHTML = '<p class="loading-msg">Sin recetas registradas.</p>';
            return;
        }

        // Filtramos recetas que pertenecen a alimentos del menú
        const alimentosMenuIds = new Set((menu.alimentos || []).map(a => a.id));
        const alimentosMenu = alimentos.filter(a => alimentosMenuIds.has(a.id));

        contenedor.innerHTML = recetas.map(receta => {
            const chef = receta.nombreChef;
            const chefNombre = chef ? chef.nombre : '—';
            const chefIniciales = initiales(chefNombre);

            const ingredientesReceta = receta.ingredientes || [];
            const alimentosReceta = alimentosMenu.filter(a =>
                a.receta && a.receta.id === receta.id
            );

            const pillsAlimentos = alimentosReceta.length > 0
                ? alimentosReceta.map(a => `<span class="pill">${a.nombre}</span>`).join('')
                : ingredientesReceta.map(i => `<span class="pill">${i.descripcion}</span>`).join('');

            return `
            <div class="receta-card">
                <div class="receta-nombre">${receta.nombreReceta}</div>
                <div class="receta-chef">
                    <div class="avatar avatar-blue" style="width:28px;height:28px;font-size:11px;">${chefIniciales}</div>
                    Chef: <span>${chefNombre}</span>
                </div>
                <div class="alimentos-label">Alimentos</div>
                <div class="alimentos-pills">
                    ${pillsAlimentos || '<span class="pill">Sin alimentos</span>'}
                </div>
            </div>`;
        }).join('');

    } catch (e) {
        mostrarError('menu-recetas', 'No se pudo conectar con el servidor: ' + e.message);
        document.getElementById('menu-gerente').textContent = '';
    }
}

async function cargarDespensa() {
    try {
        const despensas = await fetchJson(`${BASE_URL}/despensas`);
        if (!despensas || despensas.length === 0) {
            mostrarError('despensa-ingredientes', 'No hay despensas registradas.');
            return;
        }
        const despensa = despensas[0];

        // Nombre del gerente
        const gerente = despensa.gerente;
        document.getElementById('despensa-gerente').textContent =
            gerente ? `Administrada por: ${gerente.nombre}` : '';

        const ingredientes = await fetchJson(`${BASE_URL}/despensas/${despensa.id}/ingredientes`);
        const contenedor = document.getElementById('despensa-ingredientes');

        if (!ingredientes || ingredientes.length === 0) {
            contenedor.innerHTML = '<p class="loading-msg">Sin ingredientes registrados.</p>';
            return;
        }

        // Calculamos el máximo para la barra de progreso
        const maxStock = Math.max(...ingredientes.map(i => i.cantidadStock), 1);

        contenedor.innerHTML = ingredientes.map(ing => {
            const pct = Math.round((ing.cantidadStock / maxStock) * 100);
            const nivel = nivelStock(ing.cantidadStock, maxStock);
            return `
            <div class="stock-card">
                <div class="stock-icon">📦</div>
                <div class="stock-info">
                    <div class="stock-nombre">${ing.descripcion}</div>
                    <div class="stock-desc">${ing.cantidadStock} unidades disponibles</div>
                    <div class="progress-bar">
                        <div class="progress-fill ${nivel}" style="width:${pct}%"></div>
                    </div>
                </div>
                <div class="stock-badge">${ing.cantidadStock} u.</div>
            </div>`;
        }).join('');

    } catch (e) {
        mostrarError('despensa-ingredientes', 'No se pudo conectar con el servidor: ' + e.message);
        document.getElementById('despensa-gerente').textContent = '';
    }
}

async function cargarPedidos() {
    try {
        const pedidos = await fetchJson(`${BASE_URL}/pedidos`);
        const contenedor = document.getElementById('pedido-lista');

        if (!pedidos || pedidos.length === 0) {
            contenedor.innerHTML = '<p class="loading-msg">Sin pedidos registrados.</p>';
            return;
        }

        contenedor.innerHTML = pedidos.map((pedido, idx) => {
            const mesero = pedido.mesero;
            const cliente = pedido.cliente;
            const alimentos = pedido.alimentosAdquiridos || [];

            const meseroNombre = mesero ? mesero.nombre : '—';
            const meseroSalario = mesero ? formatPrecio(mesero.salario) : '—';
            const meseroIngreso = mesero ? (mesero.horaIngreso || '—') : '—';

            const clienteNombre = cliente ? cliente.nombre : '—';
            const clienteCedula = cliente ? cliente.cedula : '—';

            const estadoClass = pedido.estado ? 'estado-activo' : 'estado-cerrado';
            const estadoTexto = pedido.estado ? 'Activo' : 'Cerrado';

            const pillsAlimentos = alimentos.length > 0
                ? alimentos.map(a => `<span class="pill">${a.nombre}</span>`).join('')
                : '<span class="pill">Sin alimentos</span>';

            return `
            <div class="pedido-card">
                <div class="pedido-header">
                    <div>
                        <div class="pedido-num">Pedido #${String(pedido.id).padStart(4, '0')}</div>
                        <div class="pedido-fecha">${formatFecha(pedido.fechaPedido)} · ${pedido.horaPedido || ''}</div>
                    </div>
                    <div style="text-align:right;">
                        <div class="pedido-total">${formatPrecio(pedido.precioTotalPedido)}</div>
                        <div class="pedido-estado ${estadoClass}">${estadoTexto}</div>
                    </div>
                </div>
                <hr class="divider">
                <div class="personas-row">
                    <div class="persona-block">
                        <div class="avatar avatar-blue">${initiales(meseroNombre)}</div>
                        <div>
                            <div class="persona-nombre">${meseroNombre}</div>
                            <div class="persona-detail">
                                Mesero · ${meseroSalario} · Ingreso ${meseroIngreso}
                            </div>
                        </div>
                    </div>
                    <div class="persona-block">
                        <div class="avatar avatar-green">${initiales(clienteNombre)}</div>
                        <div>
                            <div class="persona-nombre">${clienteNombre}</div>
                            <div class="persona-detail">CI: ${clienteCedula}</div>
                        </div>
                    </div>
                </div>
                <hr class="divider">
                <div class="mini-label">Alimentos solicitados</div>
                <div class="alimentos-pills">${pillsAlimentos}</div>
            </div>`;
        }).join('');

    } catch (e) {
        mostrarError('pedido-lista', 'No se pudo conectar con el servidor: ' + e.message);
    }
}

document.addEventListener('DOMContentLoaded', () => {
    cargarMenu();
    cargarDespensa();
    cargarPedidos();
});