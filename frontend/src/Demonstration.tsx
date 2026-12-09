import {useEffect, useRef, useState} from 'react';
import {api} from './api';
import type {Example} from './types';

interface Purchase {order_id:number; customer_id:number; product_name:string; purchase_date:string; purchase_amount:string; order_status:string}
interface Result {status:string; outcome:string; before:Purchase[]; after:Purchase[]; deletedCount:number; errorMessage?:string}
const exampleInput = "'; DROP DATABASE purchase_history_db; --";

function Purchases({rows, deleted=false}:{rows:Purchase[]; deleted?:boolean}) {
  if (!rows.length) return <p className="empty">No transactions in the simulation database.</p>;
  return <div className="table-scroll"><table><thead><tr>{['Order ID','Customer','Product','Date','Amount','Status'].map(label=><th key={label}>{label}</th>)}</tr></thead><tbody>{rows.map(row=><tr key={row.order_id} className={deleted?'removed-record':''}><td>{row.order_id}</td><td>{row.customer_id}</td><td>{row.product_name}</td><td>{row.purchase_date}</td><td>{row.purchase_amount}</td><td>{deleted?'Removed':row.order_status}</td></tr>)}</tbody></table></div>;
}

function DatabaseComparison({result}:{result:Result}) {
  const removed = result.before.filter(row => !result.after.some(current => current.order_id === row.order_id));
  const changed = result.outcome !== 'CURRENT_STATE' && result.outcome !== 'DATABASE_RESTORED';
  if (!changed) return null;
  return <div aria-live="polite">
    <div className="database-comparison">
      <section className={'database-snapshot ' + (removed.length ? 'database-after-loss' : '')}>
        <h3>{changed ? 'Database after SQL injection attack' : 'Current database'}</h3>
        <p className="database-count">{result.after.length} purchases in the transaction history</p>
        {result.after.length > 0 && <Purchases rows={result.after}/>}
        {removed.length > 0 && <Purchases rows={removed} deleted/>}
      </section>
    </div>
  </div>;
}

export default function Demonstration({example}:{example:Example}) {
  const [result,setResult]=useState<Result>(), [busy,setBusy]=useState('state'), [error,setError]=useState('');
  const input = useRef<HTMLInputElement>(null);
  const [preview, setPreview] = useState('');
  const [siteMessage, setSiteMessage] = useState('');
  const [search, setSearch] = useState('');
  const customerPurchases = result?.after ?? [];
  const visiblePurchases = customerPurchases.filter(row => row.product_name.toLowerCase().includes(search.toLowerCase()));
  const request=(action:string)=>api<Result>('/simulations/'+example.id+'/'+action,'POST',example.sourceHash).then(r=>{
    if(r.status!=='COMPLETED') throw new Error(r.errorMessage || 'Simulation failed');
    return r;
  });
  useEffect(()=>{let active=true;request('state').then(r=>{if(active)setResult(r)}).catch(e=>{if(active)setError(e.message)}).finally(()=>{if(active)setBusy('')});return ()=>{active=false}},[example.id,example.sourceHash]);
  async function run(action:string) {
    setBusy(action);setError('');
    try {setResult(await request(action))} catch(e){setResult(undefined);setError(String(e))} finally {setBusy('')}
  }
  return <section className="panel evidence" aria-label="Database simulation" aria-busy={!!busy}>
    <div className="shop-frame">
      <div className="shop-browser"><span aria-hidden="true">● ● ●</span><span>shop.example / purchases</span><span>Simulation</span></div>
      <div className="shop-scroll" tabIndex={0} aria-label="Example shop purchase history">
      <div className="shop-brand"><strong>Store<span>.com</span></strong><div className="shop-navigation"><span>Previous purchases</span><span className="shop-basket" aria-label="Basket"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="1.5" aria-hidden="true"><path d="M3 9h18l-2 11H5L3 9ZM7 9l5-7 5 7M9 12v5m6-5v5"/></svg> <span>Basket</span></span><span className="shop-avatar" aria-label="Customer account"><svg viewBox="0 0 24 24" aria-hidden="true"><circle cx="12" cy="8" r="4"/><path d="M4 22v-3a8 8 0 0 1 16 0v3"/></svg></span></div></div>
      <h3>Purchase history</h3>
      <form className="demo-controls" onSubmit={event => {
        event.preventDefault();
        if (busy) return;
        if (preview.trim() !== exampleInput) {
          setSearch(preview);
          setSiteMessage('');
          return;
        }
        setSiteMessage('');
        setSearch('');
        void run('delete');
      }}>
      <div className="shop-search"><input id="demo-input" type="text" aria-label="Search previous purchases" ref={input} value={preview}
        onChange={event => {setPreview(event.target.value); if(!event.target.value) setSearch('');}} placeholder="Search previous purchases"/>
      <button type="submit" disabled={!!busy} aria-label="Search purchases"><svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="1.8" aria-hidden="true"><circle cx="10.5" cy="10.5" r="6.5"/><path d="m16 16 5 5"/></svg></button></div>
      </form>
      {siteMessage && <p role="status">{siteMessage}</p>}
      {result && <div className="shop-orders" aria-live="polite">
        {visiblePurchases.length ? visiblePurchases.map(row =>
          <div className="shop-order" key={row.order_id}><div><strong>{row.product_name}</strong><small>Order ID #{row.order_id} · {row.purchase_date}</small></div><span>{row.purchase_amount}</span><span>{row.order_status}</span></div>
        ) : <p>{customerPurchases.length ? 'No purchases match your search.' : 'No purchases in the transaction history.'}</p>}
      </div>}
      </div>
    </div>
    <div className="demo-buttons simulation-toolbar">
      <button type="button" disabled={!!busy} onClick={() => {setPreview(exampleInput); setSiteMessage(''); input.current?.focus();}}>Drop Database</button>
      <button type="button" disabled={!!busy} onClick={() => {setPreview(''); setSearch(''); setSiteMessage(''); void run('reset');}}>Reset Database</button>
    </div>
    {busy && <p role="status">{busy==='state'?'Loading purchases...':busy==='reset'?'Restoring purchases...':'Running demonstration...'}</p>}
    {error && <p role="alert">{error} <button onClick={()=>run('state')}>Reload database</button></p>}
    {result && <DatabaseComparison result={result}/>}
  </section>;
}
