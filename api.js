const BASE='http://localhost:8080/api';
async function request(path,options={}){const res=await fetch(BASE+path,{...options,headers:{'Content-Type':'application/json',...(options.headers||{})}});if(!res.ok){let msg='Request failed';try{msg=(await res.json()).error||msg}catch{}throw new Error(msg)}return res.status===204?null:res.json()}
export const api={
 users:()=>request('/users'),createUser:data=>request('/users',{method:'POST',body:JSON.stringify(data)}),
 projects:()=>request('/projects'),createProject:data=>request('/projects',{method:'POST',body:JSON.stringify(data)}),
 tasks:()=>request('/tasks'),createTask:data=>request('/tasks',{method:'POST',body:JSON.stringify(data)}),
 updateStatus:(id,status)=>request(`/tasks/${id}/status`,{method:'PATCH',body:JSON.stringify({status})}),
 deleteTask:id=>request(`/tasks/${id}`,{method:'DELETE'})
};
