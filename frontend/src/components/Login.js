import React,{useState} from 'react';
export default function Login(){ const [email,setEmail]=useState(''); const [password,setPassword]=useState(''); const [msg,setMsg]=useState('');
  async function submit(e){ e.preventDefault(); const res = await fetch('/api/v1/auth/login',{method:'POST',headers:{'Content-Type':'application/json'}, body: JSON.stringify({email,password})}); const data = await res.json(); if(data.token){ localStorage.setItem('token', data.token); setMsg('Login successful'); } else setMsg(JSON.stringify(data)); }
  return (<div><h2>Login</h2><form onSubmit={submit}>Email: <input value={email} onChange={e=>setEmail(e.target.value)} /><br/>Password: <input type='password' value={password} onChange={e=>setPassword(e.target.value)} /><br/><button type='submit'>Login</button></form><pre>{msg}</pre></div>);
}
