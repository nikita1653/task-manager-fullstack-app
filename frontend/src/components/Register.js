import React,{useState} from 'react';
export default function Register(){ const [username,setUsername]=useState(''); const [email,setEmail]=useState(''); const [password,setPassword]=useState(''); const [msg,setMsg]=useState('');
  async function submit(e){ e.preventDefault(); const res = await fetch('/api/v1/auth/register',{method:'POST',headers:{'Content-Type':'application/json'}, body: JSON.stringify({username,email,password})}); const data = await res.json(); setMsg(JSON.stringify(data)); }
  return (<div><h2>Register</h2><form onSubmit={submit}>Username: <input value={username} onChange={e=>setUsername(e.target.value)} /><br/>Email: <input value={email} onChange={e=>setEmail(e.target.value)} /><br/>Password: <input type='password' value={password} onChange={e=>setPassword(e.target.value)} /><br/><button type='submit'>Register</button></form><pre>{msg}</pre></div>);
}
