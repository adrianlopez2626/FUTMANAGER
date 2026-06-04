import { useState, useEffect } from 'react';
import { getEquipos, createEquipo, deleteEquipo } from '../api';
import './EquiposView.css';

export default function EquiposView() {
    const [equipos, setEquipos] = useState([]);
    const [loading, setLoading] = useState(true);
    const [showForm, setShowForm] = useState(false);
    const [form, setForm] = useState({ nombre: '', liga: '' });

    useEffect(() => { loadData(); }, []);

    async function loadData() {
        try { setEquipos(await getEquipos()); } catch (err) { console.error(err); } finally { setLoading(false); }
    }

    async function handleCreate(e) {
        e.preventDefault();
        try {
            await createEquipo(form);
            setShowForm(false);
            setForm({ nombre: '', liga: '' });
            loadData();
        } catch (err) { alert('Error: ' + err.message); }
    }

    async function handleDelete(id) {
        if (!confirm('¿Eliminar este equipo?')) return;
        try { await deleteEquipo(id); loadData(); } catch (err) { alert('Error: ' + err.message); }
    }

    if (loading) return <div className="page-container"><div className="loading-spinner">Cargando equipos...</div></div>;

    return (
        <div className="page-container fade-in">
            <div className="page-header">
                <h1>Equipos</h1>
                <p>{equipos.length} equipos registrados</p>
            </div>

            <div className="equipos-toolbar">
                <button className="btn btn-primary" onClick={() => setShowForm(!showForm)}>
                    {showForm ? '✕ Cerrar' : '+ Nuevo Equipo'}
                </button>
            </div>

            {showForm && (
                <div className="glass-panel form-panel fade-in">
                    <h3>Registrar Nuevo Equipo</h3>
                    <form onSubmit={handleCreate} className="equipo-form">
                        <div className="form-row">
                            <div className="form-group">
                                <label>Nombre del Club</label>
                                <input type="text" className="input-field" value={form.nombre} onChange={e => setForm({ ...form, nombre: e.target.value })} placeholder="Ej: Inter de Milán" required />
                            </div>
                            <div className="form-group">
                                <label>Liga</label>
                                <input type="text" className="input-field" value={form.liga} onChange={e => setForm({ ...form, liga: e.target.value })} placeholder="Ej: Serie A" required />
                            </div>
                        </div>
                        <button type="submit" className="btn btn-primary">Crear Equipo</button>
                    </form>
                </div>
            )}

            <div className="equipos-grid">
                {equipos.map(eq => (
                    <div key={eq.id} className="equipo-card glass-panel">
                        <div className="equipo-card-top">
                            <span className="equipo-icon">🏟️</span>
                            <button className="card-delete-btn equipo-del" onClick={() => handleDelete(eq.id)}>✕</button>
                        </div>
                        <div className="equipo-name">{eq.nombre}</div>
                        <div className="equipo-liga">{eq.liga}</div>
                    </div>
                ))}
                {equipos.length === 0 && <p className="empty-msg">No hay equipos registrados.</p>}
            </div>
        </div>
    );
}
