document.addEventListener('DOMContentLoaded', loadFournisseurs);
async function loadFournisseurs(){
  const items = await getAll('fournisseurs');
  const container = document.getElementById('fournisseurTab');
  container.innerHTML = '';
  const btn = document.createElement('button');
  btn.className='btn btn-primary mb-3'; btn.textContent='Ajouter Fournisseur'; btn.onclick=()=>showModal();
  container.appendChild(btn);
  const table = document.createElement('table'); table.className='table table-striped';
  table.innerHTML = '<thead><tr><th>ID</th><th>Nom</th><th>Entreprise</th><th>Actions</th></tr></thead><tbody></tbody>';
  container.appendChild(table);
  const tbody = table.querySelector('tbody');
  items.forEach(f=>{
    const tr = document.createElement('tr');
    tr.innerHTML = `<td>${f.id}</td><td>${f.nom}</td><td>${f.entreprise||''}</td>
      <td><button class="btn btn-sm btn-danger" onclick="deleteF(${f.id})">Suppr</button></td>`;
    tbody.appendChild(tr);
  });
}
function showModal(f=null){
  const html = `<div class="modal fade" id="modF" tabindex="-1"><div class="modal-dialog"><div class="modal-content">
  <div class="modal-header"><h5 class="modal-title">${f?'Modifier':'Ajouter'} Fournisseur</h5>
  <button class="btn-close" data-bs-dismiss="modal"></button></div><div class="modal-body">
  <form id="formF"><div class="mb-3"><label>Nom</label><input id="fn" class="form-control" value="${f?f.nom:''}" required></div>
  <div class="mb-3"><label>Entreprise</label><input id="fe" class="form-control" value="${f?f.entreprise:''}"></div>
  <button class="btn btn-primary" type="submit">${f?'Modifier':'Ajouter'}</button></form></div></div></div></div>`;
  document.body.insertAdjacentHTML('beforeend',html);
  const modalEl = document.getElementById('modF'); const modal = new bootstrap.Modal(modalEl); modal.show();
  document.getElementById('formF').onsubmit = async (e)=>{e.preventDefault();
    const data={nom:document.getElementById('fn').value, entreprise:document.getElementById('fe').value};
    await create('fournisseurs',data); modal.hide(); modalEl.remove(); loadFournisseurs();
  };
  modalEl.addEventListener('hidden.bs.modal',()=>modalEl.remove());
}
async function deleteF(id){ if(confirm('Supprimer ?')){ await remove('fournisseurs',id); loadFournisseurs(); } }
