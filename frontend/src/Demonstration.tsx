import {useEffect, useRef, useState} from 'react';
import {api} from './api';
import type {Example} from './types';

interface Purchase {order_id:number; customer_id:number; product_name:string; purchase_date:string; purchase_amount:string; order_status:string}
interface Result {status:string; outcome:string; before:Purchase[]; after:Purchase[]; deletedCount:number; errorMessage?:string}

function Purchases({rows, deleted=false}:{rows:Purchase[]; deleted?:boolean}) {
  if (!rows.length) return <p className="empty">No transactions in the simulation database.</p>;
  return <div className="table-scroll"><table><thead><tr>{['Order','Customer','Product','Date','Amount','Status'].map(label=><th key={label}>{label}</th>)}</tr></thead><tbody>{rows.map(row=><tr key={row.order_id} className={deleted?'unexpected':''}><td>{row.order_id}</td><td>{row.customer_id}</td><td>{deleted?<del>{row.product_name}</del>:row.product_name}</td><td>{row.purchase_date}</td><td>{row.purchase_amount}</td><td>{deleted?'Deleted':row.order_status}</td></tr>)}</tbody></table></div>;
}

export default function Demonstration({example}:{example:Example}) {
  const [result,setResult]=useState<Result>(), [busy,setBusy]=useState('state'), [error,setError]=useState('');
  const input = useRef<HTMLInputElement>(null);
  const [preview, setPreview] = useState('');
  const request=(action:string)=>api<Result>('/simulations/'+example.id+'/'+action,'POST',example.sourceHash).then(r=>{
    if(r.status!=='COMPLETED') throw new Error(r.errorMessage || 'Simulation failed');
    return r;
  });
  useEffect(()=>{let active=true;request('state').then(r=>{if(active)setResult(r)}).catch(e=>{if(active)setError(e.message)}).finally(()=>{if(active)setBusy('')});return ()=>{active=false}},[example.id,example.sourceHash]);
  async function run(action:string) {
    setBusy(action);setError('');
    try {setResult(await request(action))} catch(e){setResult(undefined);setError(String(e))} finally {setBusy('')}
  }
  return <section className="panel evidence" aria-busy={!!busy}><div className="panel-title"><b>Shopping application · Purchase history</b><span>{example.name}</span></div>
    <p>Controlled database operations illustrate potential SQL injection consequences. The Python example is analysed separately by CodeQL.</p>
    <div className="demo-controls">
      <label htmlFor="demo-input">Simulated application input</label>
      <input id="demo-input" ref={input} readOnly value={preview} aria-describedby="demo-hint"
        placeholder="Choose Drop Database to preview the input"
        onKeyDown={event => {
          if (event.key === 'Enter' && !event.repeat && preview && !busy) {
            event.preventDefault();
            setPreview('');
            void run('delete');
          }
        }}/>
      <small id="demo-hint">Press Enter in the field to run the simulation. The preview text stays in your browser.</small>
      <div className="demo-buttons">
        <button disabled={!!busy} onClick={() => {setPreview("'; DROP DATABASE production_db; --"); input.current?.focus();}}>Drop Database</button>
        <button disabled={!!busy} onClick={() => {setPreview(''); void run('reset');}}>Reset Database</button>
      </div>
    </div>
    {busy && <p role="status">{busy==='state'?'Loading purchases...':busy==='reset'?'Restoring purchases...':'Running demonstration...'}</p>}
    {error && <p role="alert">{error} <button onClick={()=>run('state')}>Reload database</button></p>}
    {result && <div aria-live="polite">{result.outcome!=='CURRENT_STATE' && <><h3>Demonstration results</h3><p>{result.outcome==='SIMULATED_DELETION'?'Simulated record loss. Customers lose access to the deleted purchase history.':result.outcome==='EXPECTED_PROTECTION'?'Expected protective behaviour. The simulation leaves all purchases intact.':'Original synthetic purchases restored.'} {result.deletedCount} records deleted by the demonstration.</p><h3>Before · {result.before.length} purchases</h3><Purchases rows={result.before} deleted={result.deletedCount>0}/></>}<h3>Current database · {result.after.length} purchases</h3><Purchases rows={result.after}/></div>}
  </section>;
}
