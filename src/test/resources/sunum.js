// Bu panel yalnızca tamamlanan adımlar arasında görünür ve sitenin stillerinden ayrı tutulur.
const [scenario, step, number, total, initiallyPaused, done] = arguments;
const host = document.createElement('div');
host.id = 'bil002-sunum';
host.style.cssText = 'position:fixed;bottom:14px;left:3%;width:94%;z-index:2147483647';
const root = host.attachShadow({mode: 'open'});
root.innerHTML = `
  <style>
    section{font:16px/1.35 "Segoe UI",sans-serif;color:#fff;background:#102c43;
      border-radius:14px;box-shadow:0 4px 26px #07162740;overflow:hidden}
    article,nav{display:flex;align-items:center;gap:12px}
    article{justify-content:space-between;padding:14px 20px}
    small{display:block;color:#a5efd6;font-size:14px;font-weight:600}
    strong{display:block;font-size:20px;margin-top:4px}
    button{border:1px solid #638399;border-radius:8px;cursor:pointer;
      background:transparent;color:white;font:600 15px "Segoe UI",sans-serif;
      padding:10px 15px;white-space:nowrap}
    button:last-child{background:#a5efd6;color:#102c43;border-color:#a5efd6}
    button:hover{border-color:white;box-shadow:0 0 0 1px white}
    footer{background:#345369;height:5px}
    div{height:100%;background:#69ddb6;animation:advance 3.5s linear forwards}
    @keyframes advance{from{width:0}to{width:100%}}
    @media(max-width:850px){article{flex-wrap:wrap}strong{font-size:17px}}
  </style>
  <section lang="tr" aria-label="Sunum denetimleri">
    <article>
      <header><small></small><strong></strong></header>
      <nav><button type="button"></button><button type="button">İlerle →</button></nav>
    </article>
    <footer><div></div></footer>
  </section>`;
root.querySelector('small').textContent =
    `✓ ${number === total ? 'Senaryo geçti' : 'Adım geçti'} · ${number}/${total}  |  ${scenario}`;
root.querySelector('strong').textContent = step;
const [toggle, next] = root.querySelectorAll('button');
const bar = root.querySelector('div');
let paused = initiallyPaused;
function update() {
    toggle.textContent = paused ? 'Otomatik oynat' : 'Duraklat';
    bar.style.animationPlayState = paused ? 'paused' : 'running';
}
function finish() {
    if (!host.isConnected) return;
    clearTimeout(limit);
    host.remove();
    done(paused);
}
toggle.onclick = () => { paused = !paused; update(); };
next.onclick = finish;
bar.onanimationend = finish;
const limit = setTimeout(() => { paused = false; finish(); }, 240000);
update();
document.body.appendChild(host);
