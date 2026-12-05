export async function api<T>(path:string, method='GET', sourceHash?:string):Promise<T> {
  const response=await fetch('/api'+path,{method,headers:sourceHash?{'X-Source-Hash':sourceHash}:undefined});
  if(!response.ok) { const text=await response.text(); throw new Error(`Request failed (${response.status}): ${text}`); }
  return response.json();
}
