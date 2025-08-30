document.addEventListener('DOMContentLoaded', loadCategories);
async function loadCategories(){
  const items = await getAll('categories'); const container = document.getElementById('categorieTab'); container.innerHTML='';
  const btn=document.createElement('button'); btn.className='btn btn-primary mb-3'; btn.textContent='Ajouter Catégorie'; btn.onclick=()=>showModal();
  container.appendChild(btn);
  const table=document.createElement('table'); table.className='table table-striped';
  table.innerHTML='<thead><tr><th>ID</th><th>Nom</th><th>Actions</th></tr></thead><tbody></tbody>'; container.appendChild(table); const tbody=table.querySelector('tbody');
  items.forEach(c=>{ const tr=document.createElement('tr'); tr.innerHTML=`<td>${c.id}</td><td>${c.nom}</td><td><button class="btn btn-sm btn-danger" onclick="deleteC(${c.id})">Suppr</button></td>`; tbody.appendChild(tr); });
}
function showModal(c=null){
  const html=`<div class="modal fade" id="modC" tabindex="-1"><div class="modal-dialog"><div class="modal-content"><div class="modal-header"><h5 class="modal-title">${c?'Modifier':'Ajouter'} Catégorie</h5><button class="btn-close" data-bs-dismiss="modal"></button></div><div class="modal-body"><form id="formC"><div class="mb-3"><label>Nom</label><input id="cn" class="form-control" value="${c?c.nom:''}" required></div><button class="btn btn-primary" type="submit">${c?'Modifier':'Ajouter'}</button></form></div></div></div></div>`;
  document.body.insertAdjacentHTML('beforeend',html); const modalEl=document.getElementById('modC'); const modal=new bootstrap.Modal(modalEl); modal.show();
  document.getElementById('formC').onsubmit=async (e)=>{ e.preventDefault(); const data={nom:document.getElementById('cn').value}; await create('categories',data); modal.hide(); modalEl.remove(); loadCategories(); };
  modalEl.addEventListener('hidden.bs.modal',()=>modalEl.remove());
}
async function deleteC(id){ if(confirm('Supprimer ?')){ await remove('categories',id); loadCategories(); } }
