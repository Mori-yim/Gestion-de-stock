document.addEventListener('DOMContentLoaded', loadProduits);
async function loadProduits(){
  const items = await getAll('produits');
  const container = document.getElementById('produitTab'); container.innerHTML='';
  const btn=document.createElement('button'); btn.className='btn btn-primary mb-3'; btn.textContent='Ajouter Produit'; btn.onclick=()=>showModal();
  container.appendChild(btn);
  const table=document.createElement('table'); table.className='table table-striped';
  table.innerHTML='<thead><tr><th>ID</th><th>Nom</th><th>Prix</th><th>Quantité</th><th>Catégorie</th><th>Actions</th></tr></thead><tbody></tbody>';
  container.appendChild(table); const tbody=table.querySelector('tbody');
  items.forEach(p=>{ const tr=document.createElement('tr'); tr.innerHTML=`<td>${p.id}</td><td>${p.nom}</td><td>${p.prix}</td><td>${p.quantite}</td><td>${p.categorie? p.categorie.nom:''}</td><td><button class="btn btn-sm btn-danger" onclick="deleteP(${p.id})">Suppr</button></td>`; tbody.appendChild(tr); });
}
function showModal(p=null){
  const html=`<div class="modal fade" id="modP" tabindex="-1"><div class="modal-dialog"><div class="modal-content"><div class="modal-header"><h5 class="modal-title">${p?'Modifier':'Ajouter'} Produit</h5><button class="btn-close" data-bs-dismiss="modal"></button></div><div class="modal-body"><form id="formP"><div class="mb-3"><label>Nom</label><input id="pn" class="form-control" value="${p?p.nom:''}" required></div><div class="mb-3"><label>Prix</label><input id="pp type="number" step="0.01" class="form-control" value="${p?p.prix:''}" required></div><div class="mb-3"><label>Quantité</label><input id="pq" type="number" class="form-control" value="${p?p.quantite:''}" required></div><div class="mb-3"><label>Catégorie</label><select id="pc" class="form-select"><option value=''>Sélectionner</option></select></div><button class="btn btn-primary" type="submit">${p?'Modifier':'Ajouter'}</button></form></div></div></div></div>`;
  document.body.insertAdjacentHTML('beforeend',html);
  const modalEl=document.getElementById('modP'); const modal=new bootstrap.Modal(modalEl); modal.show();
  getAll('categories').then(cats=>{ const sel=document.getElementById('pc'); cats.forEach(c=>{ const opt=document.createElement('option'); opt.value=c.id; opt.textContent=c.nom; if(p && p.categorie && p.categorie.id===c.id) opt.selected=true; sel.appendChild(opt); }); });
  document.getElementById('formP').onsubmit=async (e)=>{ e.preventDefault(); const data={nom:document.getElementById('pn').value, prix:parseFloat(document.getElementById('pp').value||0), quantite:parseInt(document.getElementById('pq').value||0), categorie: { id: parseInt(document.getElementById('pc').value) || null } }; await create('produits', data); modal.hide(); modalEl.remove(); loadProduits(); };
  modalEl.addEventListener('hidden.bs.modal', ()=> modalEl.remove());
}
async function deleteP(id){ if(confirm('Supprimer ?')){ await remove('produits',id); loadProduits(); } }
