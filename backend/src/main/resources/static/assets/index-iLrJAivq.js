(function(){const r=document.createElement("link").relList;if(r&&r.supports&&r.supports("modulepreload"))return;for(const e of document.querySelectorAll('link[rel="modulepreload"]'))n(e);new MutationObserver(e=>{for(const t of e)if(t.type==="childList")for(const s of t.addedNodes)s.tagName==="LINK"&&s.rel==="modulepreload"&&n(s)}).observe(document,{childList:!0,subtree:!0});function i(e){const t={};return e.integrity&&(t.integrity=e.integrity),e.referrerPolicy&&(t.referrerPolicy=e.referrerPolicy),e.crossOrigin==="use-credentials"?t.credentials="include":e.crossOrigin==="anonymous"?t.credentials="omit":t.credentials="same-origin",t}function n(e){if(e.ep)return;e.ep=!0;const t=i(e);fetch(e.href,t)}})();const c="http://localhost:8080",u=c+"/api/dishes",d=document.querySelector("#dishes");async function f(){const o=await fetch(u);return o.ok?o.json():Promise.resolve([])}function l(o){d.innerHTML=o.map(r=>`
        <tr>
        <td>${r.id}</td>
        <td>${r.name}</td>
        <td>${r.price}</td>
    </tr>
    
`).join()}async function a(){l(await f())}a();
