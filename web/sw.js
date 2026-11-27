const cacheName='trustnet-web-v7';
const files=['./','./index.html','./style.css','./app.js','./data.js','./guides.js','./manifest.webmanifest','./icon.png','./icon-512.png','./hero.jpg','./lab.jpg','./care.jpg','./media.jpg','./ai.jpg','./team.jpg'];
self.addEventListener('install', event => event.waitUntil(caches.open(cacheName).then(cache=>cache.addAll(files))));
self.addEventListener('activate', event => event.waitUntil(caches.keys().then(keys=>Promise.all(keys.filter(key=>key.startsWith('trustnet-web-')&&key!==cacheName).map(key=>caches.delete(key))))));
self.addEventListener('fetch', event => {
 if(event.request.method!=='GET'||!files.some(file=>new URL(file,self.registration.scope).href===event.request.url)) return;
 event.respondWith(fetch(event.request).catch(()=>caches.match(event.request)));
});
