const API_BASE = 'http://localhost:8080/api';

async function request(url, options = {}) {
    const res = await fetch(`${API_BASE}${url}`, {
        headers: { 'Content-Type': 'application/json', ...options.headers },
        ...options,
    });
    if (!res.ok) {
        const text = await res.text();
        throw new Error(text || `HTTP ${res.status}`);
    }
    if (res.status === 204) return null;
    return res.json();
}

// Equipos
export const getEquipos = () => request('/equipos');
export const getEquipo = (id) => request(`/equipos/${id}`);
export const createEquipo = (data) => request('/equipos', { method: 'POST', body: JSON.stringify(data) });
export const updateEquipo = (id, data) => request(`/equipos/${id}`, { method: 'PUT', body: JSON.stringify(data) });
export const deleteEquipo = (id) => request(`/equipos/${id}`, { method: 'DELETE' });

// Jugadores
export const getJugadores = () => request('/jugadores');
export const getJugador = (id) => request(`/jugadores/${id}`);
export const createJugador = (data) => request('/jugadores', { method: 'POST', body: JSON.stringify(data) });
export const updateJugador = (id, data) => request(`/jugadores/${id}`, { method: 'PUT', body: JSON.stringify(data) });
export const deleteJugador = (id) => request(`/jugadores/${id}`, { method: 'DELETE' });

// Cartas
export const getCartas = () => request('/cartas');
export const getCarta = (id) => request(`/cartas/${id}`);
export const createCarta = (data) => request('/cartas', { method: 'POST', body: JSON.stringify(data) });
export const updateCarta = (id, data) => request(`/cartas/${id}`, { method: 'PUT', body: JSON.stringify(data) });
export const deleteCarta = (id) => request(`/cartas/${id}`, { method: 'DELETE' });

// Test Results
export const getTestResults = () => request('/test-results');
