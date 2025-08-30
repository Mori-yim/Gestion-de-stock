const API_BASE = "http://localhost:8080/api";

async function getAll(entity) {
  const res = await fetch(`${API_BASE}/${entity}`);
  return await res.json();
}
async function create(entity, data) {
  const res = await fetch(`${API_BASE}/${entity}`, {method:'POST', headers:{'Content-Type':'application/json'}, body: JSON.stringify(data)});
  return await res.json();
}
async function update(entity,id,data){
  const res = await fetch(`${API_BASE}/${entity}/${id}`,{method:'PUT', headers:{'Content-Type':'application/json'}, body: JSON.stringify(data)});
  return await res.json();
}
async function remove(entity,id){
  await fetch(`${API_BASE}/${entity}/${id}`,{method:'DELETE'});
}
