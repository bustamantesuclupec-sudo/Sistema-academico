import { useEffect, useState } from 'react';

const API = '/api/estudiantes';
const vacio = { codigo: '', nombres: '', apellidos: '', correo: '', carrera: '', semestre: '' };

export default function App() {
  const [lista, setLista] = useState([]);
  const [form, setForm] = useState(vacio);
  const [editId, setEditId] = useState(null);
  const [q, setQ] = useState('');
  const [errores, setErrores] = useState({});

  const cargar = async () => {
    const r = await fetch(q ? `${API}?q=${encodeURIComponent(q)}` : API);
    setLista(await r.json());
  };
  useEffect(() => { cargar(); }, [q]);

  const guardar = async (e) => {
    e.preventDefault();
    const body = { ...form, semestre: form.semestre ? Number(form.semestre) : null };
    const r = await fetch(editId ? `${API}/${editId}` : API, {
      method: editId ? 'PUT' : 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(body)
    });
    if (r.status === 400) { setErrores(await r.json()); return; }
    setForm(vacio); setEditId(null); setErrores({}); cargar();
  };

  const editar = (s) => { setEditId(s.id); setForm({ ...s, semestre: s.semestre ?? '' }); };
  const eliminar = async (id) => {
    if (confirm('Eliminar estudiante?')) { await fetch(`${API}/${id}`, { method: 'DELETE' }); cargar(); }
  };
  const campo = (k, label, type = 'text') => (
    <div className="col-md-4">
      <label className="form-label">{label}</label>
      <input type={type} className={'form-control' + (errores[k] ? ' is-invalid' : '')}
        value={form[k]} onChange={(e) => setForm({ ...form, [k]: e.target.value })} />
      <div className="invalid-feedback">{errores[k]}</div>
    </div>
  );

  return (
    <div className="container py-4">
      <h1 className="h3 mb-4">Sistema Web de Registro Academico Universitario</h1>
      <form className="row g-3 card card-body mb-4" onSubmit={guardar}>
        {campo('codigo', 'Codigo')}{campo('nombres', 'Nombres')}{campo('apellidos', 'Apellidos')}
        {campo('correo', 'Correo', 'email')}{campo('carrera', 'Carrera')}{campo('semestre', 'Semestre', 'number')}
        <div className="col-12">
          <button className="btn btn-primary me-2">{editId ? 'Actualizar' : 'Registrar'}</button>
          {editId && <button type="button" className="btn btn-secondary"
            onClick={() => { setEditId(null); setForm(vacio); }}>Cancelar</button>}
        </div>
      </form>
      <input className="form-control mb-3" placeholder="Buscar por codigo o nombre..."
        value={q} onChange={(e) => setQ(e.target.value)} />
      <table className="table table-striped bg-white">
        <thead><tr><th>Codigo</th><th>Nombres</th><th>Apellidos</th><th>Correo</th><th>Carrera</th><th>Sem.</th><th></th></tr></thead>
        <tbody>
          {lista.map((s) => (
            <tr key={s.id}>
              <td>{s.codigo}</td><td>{s.nombres}</td><td>{s.apellidos}</td><td>{s.correo}</td>
              <td>{s.carrera}</td><td>{s.semestre}</td>
              <td className="text-end">
                <button className="btn btn-sm btn-outline-primary me-1" onClick={() => editar(s)}>Editar</button>
                <button className="btn btn-sm btn-outline-danger" onClick={() => eliminar(s.id)}>Eliminar</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}
