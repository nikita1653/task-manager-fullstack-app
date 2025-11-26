import React,{useState} from 'react';
function authHeader(){ const t = localStorage.getItem('token'); return t ? {'Authorization':'Bearer '+t} : {}; }
export default function Dashboard(){ const [tasks,setTasks]=useState([]); const [title,setTitle]=useState(''); const [desc,setDesc]=useState(''); const [msg,setMsg]=useState('');
  async function load(){ const res = await fetch('/api/v1/tasks',{headers:{...authHeader()}}); const data=await res.json(); setTasks(data); }
  async function create(){ const res = await fetch('/api/v1/tasks',{method:'POST', headers:{...authHeader(),'Content-Type':'application/json'}, body: JSON.stringify({title,description:desc})}); const data = await res.json(); setMsg(JSON.stringify(data)); load(); }
  return (<div><h2>Dashboard</h2><button onClick={load}>Load</button><div><h3>Create</h3>Title: <input value={title} onChange={e=>setTitle(e.target.value)} /><br/>Desc: <input value={desc} onChange={e=>setDesc(e.target.value)} /><br/><button onClick={create}>Create</button></div><pre>{msg}</pre><pre>{JSON.stringify(tasks,null,2)}</pre></div>);
}
