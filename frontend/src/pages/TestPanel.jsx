import { useState } from 'react';
import { getTestResults } from '../api';
import './TestPanel.css';

export default function TestPanel() {
    const [results, setResults] = useState(null);
    const [loading, setLoading] = useState(false);
    const [error, setError] = useState(null);

    async function runTests() {
        setLoading(true);
        setError(null);
        try {
            const data = await getTestResults();
            setResults(data);
        } catch (err) {
            setError(err.message);
        } finally { setLoading(false); }
    }

    const statusColor = results?.status === 'PASSED' ? 'var(--accent-green)'
        : results?.status === 'FAILED' ? 'var(--accent-red)'
            : 'var(--text-muted)';

    return (
        <div className="page-container fade-in">
            <div className="page-header">
                <h1>Panel de Tests</h1>
                <p>Ejecuta y visualiza los resultados de JUnit</p>
            </div>

            <div className="test-controls">
                <button
                    className="btn btn-primary run-btn"
                    onClick={runTests}
                    disabled={loading}
                >
                    {loading ? (
                        <><span className="spinner"></span> Ejecutando tests...</>
                    ) : (
                        '▶ Ejecutar Tests JUnit'
                    )}
                </button>
            </div>

            {error && (
                <div className="glass-panel error-panel fade-in">
                    <span className="error-icon">⚠️</span>
                    <span>{error}</span>
                </div>
            )}

            {results && (
                <div className="test-results fade-in">
                    <div className="result-header glass-panel">
                        <div className="result-status" style={{ color: statusColor }}>
                            <span className="status-dot" style={{ background: statusColor }}></span>
                            {results.status}
                        </div>
                        <div className="result-summary">
                            {results.testsRun} tests ejecutados
                        </div>
                    </div>

                    <div className="metrics-grid">
                        <div className="metric-card passed">
                            <div className="metric-number">{results.passed}</div>
                            <div className="metric-label">Pasados</div>
                        </div>
                        <div className="metric-card failed">
                            <div className="metric-number">{results.failures}</div>
                            <div className="metric-label">Fallidos</div>
                        </div>
                        <div className="metric-card errors">
                            <div className="metric-number">{results.errors}</div>
                            <div className="metric-label">Errores</div>
                        </div>
                        <div className="metric-card skipped">
                            <div className="metric-number">{results.skipped}</div>
                            <div className="metric-label">Saltados</div>
                        </div>
                    </div>

                    {results.testsRun > 0 && (
                        <div className="progress-bar-wrapper glass-panel">
                            <div className="progress-label">Tasa de éxito</div>
                            <div className="progress-bar">
                                <div
                                    className="progress-fill"
                                    style={{
                                        width: `${(results.passed / results.testsRun) * 100}%`,
                                        background: statusColor
                                    }}
                                ></div>
                            </div>
                            <div className="progress-pct">{Math.round((results.passed / results.testsRun) * 100)}%</div>
                        </div>
                    )}

                    {results.output && results.output.length > 0 && (
                        <div className="output-section glass-panel">
                            <h3>📋 Output del Build</h3>
                            <pre className="output-pre">{results.output.join('\n')}</pre>
                        </div>
                    )}
                </div>
            )}
        </div>
    );
}
