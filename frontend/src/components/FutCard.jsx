import './FutCard.css';

const VERSION_CLASSES = {
    'TOTY': 'card-toty',
    'TOTS': 'card-tots',
    'Future Stars': 'card-future',
    'Icon': 'card-icon',
    'Gold Rare': 'card-gold',
};

const STAT_LABELS = ['PAC', 'SHO', 'PAS', 'DRI', 'DEF', 'PHY'];

export default function FutCard({ carta, onDelete }) {
    const versionClass = VERSION_CLASSES[carta.version] || 'card-gold';

    const stats = [
        carta.pac, carta.sho, carta.pas, carta.dri, carta.def, carta.phy
    ];

    return (
        <div className={`fut-card ${versionClass}`}>
            <div className="card-top">
                <div className="card-rating">{carta.rating}</div>
                <div className="card-position">{carta.posicion}</div>
            </div>

            <div className="card-player-area">
                <div className="card-player-silhouette">
                    <span className="player-initial">{carta.jugadorNombre?.charAt(0)}</span>
                </div>
            </div>

            <div className="card-name">{carta.jugadorNombre}</div>

            <div className="card-info-row">
                <span className="card-flag">{carta.nacionalidad}</span>
                <span className="card-divider">|</span>
                <span className="card-club">{carta.equipoNombre}</span>
            </div>

            <div className="card-stats">
                {stats.map((val, i) => (
                    <div className="stat-item" key={i}>
                        <span className="stat-value">{val}</span>
                        <span className="stat-label">{STAT_LABELS[i]}</span>
                    </div>
                ))}
            </div>

            <div className="card-version-badge">{carta.version}</div>

            {onDelete && (
                <button className="card-delete-btn" onClick={() => onDelete(carta.id)} title="Eliminar carta">
                    ✕
                </button>
            )}
        </div>
    );
}
