import data from './data.js';
import guides from './guides.js';
const app = document.querySelector('#app');
let installPrompt = null;
window.addEventListener('beforeinstallprompt', event => {
 event.preventDefault();
 installPrompt = event;
 const button = document.querySelector('#install-app');
 if(button) button.hidden = false;
});
window.addEventListener('appinstalled', () => {
 installPrompt = null;
 const button = document.querySelector('#install-app');
 if(button) button.hidden = true;
});
document.addEventListener('click', async event => {
 if(!event.target.closest('#install-app') || !installPrompt) return;
 const prompt = installPrompt;
 installPrompt = null;
 event.target.closest('#install-app').hidden = true;
 try { await prompt.prompt(); await prompt.userChoice; } catch(error) { console.warn(error); }
});
const esc = value => String(value ?? '').replace(/[&<>"']/g, c => ({'&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;',"'":'&#39;'}[c]));
const read = (key, fallback) => { try { return JSON.parse(localStorage.getItem(key)) ?? fallback; } catch { return fallback; } };
const save = (key, value) => { try { localStorage.setItem(key, JSON.stringify(value)); } catch {} };
const links = { site:'https://trust-net-m-i-hrvt.vercel.app/', facebook:'https://www.facebook.com/profile.php?id=61594860661226' };
const titles = {lab:'TrustLab',privacy:'TrustPrivacy',care:'TrustCare',media:'TrustMedia',check:'TrustCheck',ai:'TrustAI',team:'Đội tình nguyện',help:'TrustHelp'};
const paths = {
 home:'M10 20v-6h4v6h5v-8h3L12 3 2 12h3v8z', check:'M15.5 14h-.79l-.28-.27A6.47 6.47 0 0 0 16 9.5 6.5 6.5 0 1 0 9.5 16c1.61 0 3.09-.59 4.23-1.57l.27.28v.79L20 21.49 21.49 20zm-6 0C7.01 14 5 11.99 5 9.5S7.01 5 9.5 5 14 7.01 14 9.5 11.99 14 9.5 14z',
 shield:'M12 1 3 5v6c0 5.55 3.84 10.74 9 12 5.16-1.26 9-6.45 9-12V5z',
 alerts:'M12 22a2 2 0 0 0 2-2h-4a2 2 0 0 0 2 2zm6-6v-5c0-3.07-1.64-5.64-4.5-6.32V4a1.5 1.5 0 0 0-3 0v.68C7.64 5.36 6 7.92 6 11v5l-2 2v1h16v-1z',
 chart:'M19 3H5c-1.1 0-2 .9-2 2v14c0 1.1.9 2 2 2h14c1.1 0 2-.9 2-2V5c0-1.1-.9-2-2-2zM8 18H6v-7h2zm5 0h-2V6h2zm5 0h-2v-4h2z',
 profile:'M12 12a4 4 0 1 0 0-8 4 4 0 0 0 0 8zm0 2c-2.67 0-8 1.34-8 4v2h16v-2c0-2.66-5.33-4-8-4z',
 back:'M20 11H7.83l5.59-5.59L12 4l-8 8 8 8 1.41-1.41L7.83 13H20z',
 next:'M9 6l6 6-6 6 1.42 1.42L17.84 12l-7.42-7.42z',
 privacy:'M18 8h-1V6a5 5 0 0 0-10 0v2H6c-1.1 0-2 .9-2 2v10c0 1.1.9 2 2 2h12c1.1 0 2-.9 2-2V10c0-1.1-.9-2-2-2zm-9 0V6a3 3 0 0 1 6 0v2zm3 9a2 2 0 1 1 0-4 2 2 0 0 1 0 4z',
 care:'M12 21.35 10.55 20C5.4 15.36 2 12.28 2 8.5A5.5 5.5 0 0 1 7.5 3c1.74 0 3.41.81 4.5 2.09A5.98 5.98 0 0 1 16.5 3 5.5 5.5 0 0 1 22 8.5c0 3.78-3.4 6.86-8.55 11.51z',
 ai:'M15 9H9v6h6zm-2 4h-2v-2h2zm8-2V9h-2V7a2 2 0 0 0-2-2h-2V3h-2v2h-2V3H9v2H7a2 2 0 0 0-2 2v2H3v2h2v2H3v2h2v2a2 2 0 0 0 2 2h2v2h2v-2h2v2h2v-2h2a2 2 0 0 0 2-2v-2h2v-2h-2v-2zm-4 6H7V7h10z',
 lab:'M12 3 1 9l4 2.18v6L12 21l7-3.82v-6L21 10v7h2V9zm5 13-5 2.73L7 16v-3.73L12 15l5-2.73z',
 help:'M19 3H5a2 2 0 0 0-2 2v14a2 2 0 0 0 2 2h14a2 2 0 0 0 2-2V5a2 2 0 0 0-2-2zm-6 15h-2v-2h2zm1.6-6.75c-1.1.78-1.6 1.25-1.6 2.75h-2c0-2 .62-3.03 2-4 .65-.45 1-.75 1-1.5A2 2 0 0 0 10 9H8a4 4 0 0 1 8 0c0 1.17-.64 1.71-1.4 2.25z',
 guide:'M12 2a10 10 0 1 0 0 20 10 10 0 0 0 0-20zm0 18a8 8 0 1 1 0-16 8 8 0 0 1 0 16zm-1-3h2v2h-2zm1-11a4 4 0 0 0-4 4h2a2 2 0 1 1 3.4 1.4c-1.6 1.2-2.4 1.9-2.4 3.6h2c0-.8.3-1.1 1.6-2.1A4 4 0 0 0 12 6z'
};
const icon = name => '<svg viewBox="0 0 24 24" aria-hidden="true"><path d="'+paths[name]+'"/></svg>';
const tiles = [
 ['check','Kiểm tra Link, SMS & SĐT','AI 2.0','#1e3a8a','#2563eb','#eff6ff'],
 ['privacy','Bảo mật tài khoản & quyền','Bảo vệ','#059669','#10b981','#ecfdf5'],
 ['care','Ứng xử & tâm lý học đường','SOS 24/7','#c2410c','#ea580c','#fff7ed'],
 ['ai','Nhận diện Deepfake AI','Flash AI','#6d28d9','#7c3aed','#f5f3ff'],
 ['lab','Luyện tập & thử thách số','Quiz Game','#b45309','#f59e0b','#fef3c7'],
 ['help','Tổng đài ứng cứu khẩn cấp','Hotline 111','#b91c1c','#ef4444','#fee2e2']
];
const feature = ([id,caption,tag,start,end,soft]) =>
 '<a class="feature" href="#'+id+'" style="--start:'+start+';--end:'+end+';--soft:'+soft+'"><div class="feature-top"><span class="feature-icon">'+icon(id)+'</span><span class="feature-tag">'+tag+'</span></div><strong>'+titles[id]+'</strong><small>'+caption+'</small></a>';
const community = (id,image,title,description) =>
 '<a class="community" href="#'+id+'"><img src="./'+image+'" alt=""><span><strong>'+title+'</strong><small>'+description+'</small></span>'+icon('next')+'</a>';
const screenTitle = {...titles,home:'TrustNet',team:'Xung Kích Số',history:'Lịch sử',notifications:'Thông báo',profile:'Hồ sơ',install:'Cài ứng dụng',gemini:'Hồ sơ',auth:'Hồ sơ',report:'Báo cáo sự cố'};
let quiz = read('trustnet.quiz', {index:0,score:0,selected:null});
let geminiKey = '';
let account = null;
const androidApi = '/api';
let cloudHistory = [];
function historyRecords(){ return account?cloudHistory:read('trustnet.history',[]); }
async function cloudRequest(path, options={}, session=account){
 if(!session) throw Error('Hãy đăng nhập.');
 const response=await fetch(androidApi+path,{...options,headers:{...options.headers,Authorization:'Bearer '+session.token}});
 if(!response.ok) throw Error('Không thể đồng bộ Neon Cloud.');
 return response.json();
}
async function refreshHistory(session=account){
 const {rows}=await cloudRequest('/history',{},session);
 if(account!==session) return;
 cloudHistory=rows.map(row=>({label:row.target,score:row.risk_level==='UNKNOWN'?null:row.risk_score,result:[row.risk_level==='UNKNOWN'?'Chưa xác minh':row.risk_score+'/100',row.red_flags,row.recommendations].filter(Boolean).join('\n')}));
}
let cloudAlerts=[];
async function refreshAlerts(){
 const response=await fetch(androidApi+'/alerts');
 if(!response.ok) throw Error('Không tải được cảnh báo.');
 cloudAlerts=(await response.json()).rows;
}
let checkType = 'URL', aiType = 'image', mediaFilter = 'Tất cả', historyFilter = 'Tất cả';
let pendingOnly = false, chat = [], chatBusy = false, lastDraft = '';
const checkTypes = [['URL','Tên miền / Link'],['SMS','Tin nhắn'],['PHONE','Số điện thoại']];
const placeholders = {URL:'Dán liên kết hoặc tên miền...',SMS:'Dán nội dung tin nhắn SMS...',PHONE:'Nhập số điện thoại cần tra cứu...'};
const pills = (group, options, current) => '<div class="pills">'+options.map(([id,label])=>'<button type="button" data-group="'+group+'" data-pick="'+esc(id)+'" aria-pressed="'+(current===id)+'">'+esc(label)+'</button>').join('')+'</div>';
const labels = values => values.map(value=>[value,value]);
const menu = (hash,text,glyph) => '<a class="menu-row" href="#'+hash+'"><span>'+icon(glyph)+esc(text)+'</span>'+icon('next')+'</a>';
const empty = (glyph,title,sub) => '<section class="card empty"><span>'+icon(glyph)+'</span><h2>'+title+'</h2><p>'+sub+'</p></section>';
const hiddenTitle = title => '<h1 class="sr-only">'+title+'</h1>';
const analysisStatus = '<p class="body analysis-status" id="result" role="status"></p><div id="analysis-detail"></div>';
const routes = {
 home: () => '<section class="hero"><div class="hero-row"><div><span class="hero-tag">'+icon('shield')+'TRỢ LÝ AN TOÀN SỐ</span><h1>Không gian số an toàn<br>bắt đầu từ bạn!</h1></div><img src="./hero.jpg" alt="Linh vật TrustNet"></div><a class="quick" href="#check" data-dialog="quick">'+icon('check')+'<span>Dán link, tin nhắn hoặc SĐT kiểm tra...</span><b>'+icon('next')+'</b></a></section><div class="section-title"><h2>Giải pháp an toàn số</h2><span>Đầy đủ &amp; Miễn phí</span></div><div class="grid">'+tiles.map(feature).join('')+'</div><h2 class="community-title">Cộng đồng &amp; Truyền thông</h2>'+community('media','media.jpg','TrustNet Media','Cổng thông tin &amp; thủ đoạn mới')+community('team','team.jpg','Xung Kích Số','Tình nguyện an toàn số'),
 notifications: () => hiddenTitle('Thông báo')+'<section class="card status-row"><div><h2>Bản tin An toàn số</h2><p>Đồng bộ thời gian thực từ Neon Cloud</p></div><span class="chip">Ngoại tuyến</span></section>'+(cloudAlerts.length?cloudAlerts.map(x=>'<section class="card"><h2>'+esc(x.title)+'</h2><p>'+esc(x.summary)+'</p><small>'+esc(x.tag)+' • '+esc(x.time_ago)+'</small></section>').join(''):empty('alerts','Chưa có thông báo','Các cảnh báo từ Neon Cloud sẽ hiện ở đây.')),

 install: () => '<h1>Cài TrustNet trên điện thoại</h1><section class="card"><h2>Android</h2><p>Mở trang này bằng Chrome, nhấn nút bên dưới nếu có, hoặc mở menu ⋮ → Cài đặt ứng dụng / Thêm vào màn hình chính → Cài đặt.</p><button id="install-app" class="button" '+(installPrompt?'':'hidden')+'>Cài TrustNet</button><p>Sau khi cài, mở TrustNet từ biểu tượng ngoài màn hình chính.</p></section><section class="card"><h2>iPhone</h2><ol><li>Mở bản web này bằng Safari.</li><li>Chọn Chia sẻ → Thêm vào màn hình chính.</li><li>Bật Mở dưới dạng ứng dụng web nếu có, rồi nhấn Thêm.</li></ol></section>',
 lab: () => {
  const q = data.quiz[quiz.index];
  if (!q) return '<h1>Hoàn thành TrustLab</h1><section class="card"><p>Bạn trả lời đúng '+quiz.score+'/'+data.quiz.length+' câu.</p><button id="restart">Làm lại</button></section>';
  const answered = quiz.selected !== null;
  return '<section class="card quiz-progress"><div><strong>Câu '+(quiz.index+1)+'/'+data.quiz.length+'</strong><span>'+quiz.score*100+' điểm</span></div><progress aria-label="Tiến độ" max="'+data.quiz.length+'" value="'+(quiz.index+Number(answered))+'"></progress></section><section class="card"><h2>'+esc(q.title)+'</h2><p>'+esc(q.situationText)+'</p>'+q.options.map((o,i)=>'<button class="choice '+(answered?(i===q.correctIndex?'right':i===quiz.selected?'wrong':''):'')+'" data-option="'+i+'" '+(answered?'disabled':'')+'>'+String.fromCharCode(65+i)+'. '+esc(o)+'</button>').join('')+'</section>'+(answered?'<section class="card" aria-live="polite"><h3>'+(quiz.selected===q.correctIndex?'Chính xác!':'Chưa chính xác')+'</h3><p>'+esc(q.explanation)+'</p><button id="next">'+(quiz.index===data.quiz.length-1?'Xem kết quả':'Câu tiếp theo')+'</button></section>':'');
 },
 privacy: () => {
  const done = read('trustnet.privacy',[]);
  return hiddenTitle('TrustPrivacy')+'<section class="card privacy-summary"><h2>Checklist bảo mật</h2><p id="completed">Đã hoàn thành '+done.length+'/'+data.privacy.length+' việc</p><progress id="privacy-meter" aria-label="Tiến độ" max="'+data.privacy.length+'" value="'+done.length+'"></progress><button class="outline" type="button" data-group="pending" data-pick="" aria-pressed="'+pendingOnly+'">Chỉ hiện việc chưa làm</button></section>'+[...new Set(data.privacy.map(x=>x.group))].map(group=>{
   const items=data.privacy.filter(x=>x.group===group);
   return '<section class="card privacy-group"><h2>'+esc(group)+'</h2><small data-group-count="'+esc(group)+'">'+items.filter(x=>done.includes(x.id)).length+'/'+items.length+' đã làm</small>'+items.filter(x=>!pendingOnly||!done.includes(x.id)).map(x=>'<label class="check"><input type="checkbox" data-check="'+esc(x.id)+'" '+(done.includes(x.id)?'checked':'')+'><span><strong>'+esc(x.title)+'</strong><br><small>'+esc(x.detail)+'</small></span></label>').join('')+'</section>';
  }).join('');
 },
 care: () => hiddenTitle('TrustCare')+'<section class="card chat"><div class="status-row"><h2>Trò chuyện với TrustCare</h2><button type="button" id="reset-chat" class="text-button" '+(!chat.length||chatBusy?'disabled':'')+'>Cuộc trò chuyện mới</button></div><div class="chat-log" aria-live="polite">'+(chat.length?chat.map(x=>'<p class="bubble '+(x.role==='user'?'mine':'')+'">'+esc(x.text)+'</p>').join(''):'<p class="bubble">Bạn đang gặp chuyện gì trên mạng? Hãy kể tình huống và điều bạn muốn được giúp.</p>')+'</div><form id="analysis" class="composer" data-kind="care"><textarea name="input" aria-label="Nhập tin nhắn" placeholder="Nhập tin nhắn…" rows="1" required>'+esc(lastDraft)+'</textarea><button>Gửi</button><p id="result" role="status"></p></form></section>',
 media: () => hiddenTitle('TrustMedia')+'<section class="card"><h2>Kênh chính thức của TrustNet</h2><div class="stack"><a class="button outline" href="'+links.site+'">Website TrustNet</a><a class="button outline" href="'+links.facebook+'">Fanpage Facebook</a></div></section>'+pills('media',labels(['Tất cả','Góc cảnh báo','Cẩm nang','Tin tức']),mediaFilter)+(mediaFilter==='Tất cả'||mediaFilter==='Góc cảnh báo'?'<a class="media-feature" href="#article-art-1"><img src="./media.jpg" alt=""><span><small>TIÊU ĐIỂM</small><strong>Cảnh giác với lừa đảo học bổng trực tuyến!</strong></span></a>':'')+data.media.filter(x=>mediaFilter==='Tất cả'||x.category===mediaFilter).map(x=>'<a class="card article-row" href="#article-'+esc(x.id)+'"><span><small>'+esc(x.category)+' • '+esc(x.readMinutes)+'</small><strong>'+esc(x.title)+'</strong><p>'+esc(x.summary)+'</p></span>'+icon('next')+'</a>').join(''),
 team: () => hiddenTitle('Xung Kích Số')+'<section class="card team-hero"><img src="./team.jpg" alt=""><div><h2>Đội Xung Kích Số Học Đường</h2><p>Tuổi trẻ THPT – Lan tỏa an toàn số vì cộng đồng</p><div class="actions"><a class="button" href="'+links.facebook+'">Tham gia</a><a class="button outline" href="#report">Báo cáo</a></div></div></section>'+data.volunteer.map(x=>'<details class="activity"><summary>'+esc(x.title)+'</summary><small>'+esc(x.date)+' • '+esc(x.location)+'</small><p>'+esc(x.description)+'</p></details>').join(''),
 help: () => hiddenTitle('TrustHelp')+'<section class="card"><h2>Bạn đang gặp tình huống nào?</h2>'+data.care.map(x=>'<details class="nested"><summary>'+esc(x.title)+'</summary><p>'+esc(x.subtitle)+'</p><ul>'+x.adviceList.map(a=>'<li>'+esc(a)+'</li>').join('')+'</ul></details>').join('')+'</section><section class="card"><h2>Đường dây hỗ trợ</h2><p>Tổng đài Quốc gia Bảo vệ Trẻ em</p><a class="button" href="tel:111">Gọi 111</a></section>'+menu('install','Thêm vào màn hình chính','guide'),
 check: () => hiddenTitle('TrustCheck')+'<form class="card scan-card" id="analysis" data-kind="check">'+pills('check',checkTypes,checkType)+'<input type="hidden" name="type" value="'+checkType+'"><textarea name="input" aria-label="Nội dung cần kiểm tra" placeholder="'+placeholders[checkType]+'" maxlength="16000"></textarea><div class="actions"><label class="button outline file-button">Chọn ảnh<input type="file" name="file" accept="image/*"></label><label class="button outline file-button">Chụp ảnh<input type="file" name="camera" accept="image/*" capture="environment"></label></div><p class="file-name" aria-live="polite"></p><small>Ảnh tối đa 10 MB và sẽ được gửi tới Gemini.</small><button class="wide">Kiểm tra ngay</button>'+analysisStatus+'</form>',
 ai: () => hiddenTitle('TrustAI')+'<form class="card stack" id="analysis" data-kind="ai">'+pills('ai',[['image','Nhận diện ảnh'],['video','Nhận diện video']],aiType)+'<label class="button outline file-button"><span>Chọn tệp</span><input type="file" name="file" accept="'+aiType+'/*"></label><small class="file-name" aria-live="polite"></small><p>Tệp tối đa 10 MB. Khi phân tích, tệp được gửi tới Gemini.</p><button class="wide" data-needs-file disabled>Phân tích</button>'+analysisStatus+'</form>',
 history: () => {
  const records=historyRecords();
  const filtered=records.filter(item=>historyFilter==='Tất cả'||(historyFilter==='Rủi ro cao'?item.score>=70:item.score==null));
  return hiddenTitle('Lịch sử')+'<div class="status-row">'+pills('history',labels(['Tất cả','Rủi ro cao','Chưa xác minh']),historyFilter)+(records.length?'<button class="text-button" id="clear">Xóa</button>':'')+'</div>'+(filtered.length?filtered.map(x=>'<details><summary>'+esc(x.label)+'</summary><p class="body">'+esc(x.result)+'</p></details>').join(''):empty('history' in paths?'history':'check','Chưa có lịch sử kiểm tra','Các lượt kiểm tra trên thiết bị sẽ hiện ở đây.'));
 },
 profile: () => hiddenTitle('Hồ sơ')+'<section class="profile-head"><span class="avatar">'+icon('profile')+'</span><h2>'+(account?esc(account.user.name):'Khách vãng lai')+'</h2><button class="button outline" id="open-auth">'+(account?'Đăng xuất':'Đăng nhập / Đăng ký')+'</button></section><div class="stats"><section class="card">'+icon('shield')+'<small>Điểm số</small><strong>'+(account?.user?.level_score??0)+' pts</strong></section><section class="card">'+icon('check')+'<small>Lượt quét</small><strong>'+historyRecords().length+' lần</strong></section></div><section class="card menu"><button class="menu-row" id="open-settings"><span>'+icon('profile')+'Thiết lập tài khoản</span>'+icon('next')+'</button>'+menu('gemini','Cấu hình AI & Quota Guard','ai')+'<label class="menu-row"><span>Giao diện tối</span><input type="checkbox" data-theme '+(read('trustnet.dark',false)?'checked':'')+'></label></section><section class="card menu">'+menu('history','Lịch sử kiểm tra','check')+'<div class="menu-row"><span>Đồng bộ Neon Cloud</span><small>Ngoại tuyến</small></div>'+menu('help','Trợ giúp & hỗ trợ','guide')+'</section>',
 gemini: () => hiddenTitle('Cấu hình Gemini AI')+'<form class="card" id="key"><h2>Cấu hình Gemini AI</h2><p>Khóa Gemini do bạn nhập chỉ được giữ trong phiên hiện tại.</p><label>API key<input type="password" name="key" placeholder="Dán API Key Gemini" autocomplete="off"></label><button class="wide">Lưu cấu hình</button><p role="status">'+(geminiKey?'Đã cấu hình khóa.':'')+'</p></form>',
 auth: () => hiddenTitle('Tài khoản')+'<form class="card" id="auth"><h2>Đăng nhập / Đăng ký</h2><label>Tên (chỉ khi đăng ký)<input name="name" maxlength="120"></label><label>Email<input name="email" type="email" required></label><label>Mật khẩu<input name="password" type="password" minlength="8" required></label><div class="actions"><button value="login">Đăng nhập</button><button value="register" class="outline">Đăng ký</button></div><p role="status"></p></form>',
 report: () => hiddenTitle('Báo cáo sự cố')+'<form class="card" id="report-form"><h2>Báo cáo sự cố</h2><label>Đối tượng cần báo cáo<input name="target" required maxlength="2000"></label><label>Mô tả sự cố<textarea name="details" required maxlength="16000"></textarea></label><button class="wide">Gửi báo cáo</button><p role="status"></p></form>'

};
function render(reset = true) {
 const hash = location.hash.slice(1);
 const article=hash.startsWith('article-')?data.media.find(x=>x.id===hash.slice(8)):null;
 const route = article?'media':Object.hasOwn(routes,hash)?hash:'home';
 app.dataset.screen=route;
 app.innerHTML=article?'<article class="card"><h1>'+esc(article.title)+'</h1><small>'+esc(article.category)+' • '+esc(article.readMinutes)+'</small><p class="body">'+esc(article.content)+'</p></article>':routes[route]();
 const top=document.querySelector('header');
 top.innerHTML='<a class="round-control" href="#'+(route==='home'?'notifications':article?'media':['gemini','auth'].includes(route)?'profile':'home')+'" aria-label="'+(route==='home'?'Thông báo':'Quay lại')+'">'+icon(route==='home'?'alerts':'back')+'</a><strong>'+screenTitle[route]+'</strong><a class="round-control" href="#'+(route==='help'?'install':'help')+'" data-dialog="guide" aria-label="Hướng dẫn">'+icon('guide')+'</a>';
 const tabs=[['home','home','Trang chủ'],['history','check','Lịch sử'],['check','shield','Quét nhanh bảo mật'],['notifications','chart','Thông báo'],['profile','profile','Hồ sơ']];
 document.querySelector('nav').innerHTML=tabs.map(([id,glyph,label])=>'<a href="#'+id+'" aria-label="'+label+'" '+(id==='check'?'class="shield" data-dialog="quick"':route===id?'aria-current="page"':'')+'>'+icon(glyph)+'</a>').join('');
 if(reset) window.scrollTo(0,0);
}
function updateQuiz(state, reset) { quiz=state; save('trustnet.quiz',quiz); render(reset); }
app.addEventListener('click',async e=>{
 const button=e.target.closest('button');
 if(!button) return;
 const {group,pick}=button.dataset;
 if(chatBusy&&(button.id==='reset-chat'||group==='check')) return;
 if(group){
  if(group==='pending') pendingOnly=!pendingOnly;
  if(group==='check'){checkType=pick;const form=button.closest('form');form.elements.type.value=pick;form.elements.input.placeholder=placeholders[pick];form.querySelectorAll('[data-group=check]').forEach(x=>x.setAttribute('aria-pressed',String(x.dataset.pick===pick)));return;}
  if(group==='ai') aiType=pick;
  if(group==='media') mediaFilter=pick;
  if(group==='history') historyFilter=pick;
  render(false);return;
 }
 if(button.id==='reset-chat'){chat=[];lastDraft='';render(false);return;}
 if(button.id==='open-auth'||button.id==='open-settings'){
  if(account&&button.id==='open-auth'){const token=account.token;account=null;fetch(androidApi+'/logout',{method:'POST',headers:{Authorization:'Bearer '+token}}).catch(()=>{});render(false);}
  else location.hash='auth';
  return;
 }
 if(button.dataset.option!==undefined&&quiz.selected===null){
  const option=Number(button.dataset.option);
  updateQuiz({...quiz,selected:option,score:quiz.score+Number(option===data.quiz[quiz.index].correctIndex)},false);
 }
 if(button.id==='next') updateQuiz({...quiz,index:quiz.index+1,selected:null},true);
 if(button.id==='restart') updateQuiz({index:0,score:0,selected:null},true);
 if(button.id==='clear'&&confirm(account?'Xóa lịch sử của tài khoản?':'Xóa lịch sử trên thiết bị này?')) {
  if(account){
   const session=account;
   try{await cloudRequest('/history',{method:'DELETE'},session);if(account===session)cloudHistory=[];}
   catch(error){alert(error.message);return;}
  }else save('trustnet.history',[]);
  render();
 }
 if(button.id==='logout'){
  const token=account.token;
  account=null;
  fetch(androidApi+'/logout',{method:'POST',headers:{Authorization:'Bearer '+token}}).catch(()=>{});
  render();
 }
});
app.addEventListener('change',e=>{
 if(e.target.hasAttribute?.('data-theme')){save('trustnet.dark',e.target.checked);document.documentElement.classList.toggle('dark',e.target.checked);return;}
 if(e.target.type==='file'){
  const form=e.target.form;
  const file=e.target.files[0];
  if(file&&file.size>10*1024*1024){
   e.target.value='';
   form.querySelector('.file-name').textContent='Tệp vượt quá 10 MB. Hãy chọn tệp khác.';
   const submit=form.querySelector('[data-needs-file]');
   if(submit) submit.disabled=true;
   return;
  }
  if(file) form.querySelectorAll('input[type=file]').forEach(x=>{if(x!==e.target)x.value='';});
  form.querySelector('.file-name').textContent=file?.name??'';
  const needsFile=form.querySelector('[data-needs-file]');
  if(needsFile){needsFile.disabled=!file;e.target.parentNode.querySelector('span').textContent=file?'Đổi tệp đã chọn':'Chọn tệp';}
  return;
 }
 if(!e.target.dataset.check) return;
 const done=new Set(read('trustnet.privacy',[]));
 const id=e.target.dataset.check;
 e.target.checked?done.add(id):done.delete(id);
 save('trustnet.privacy',[...done]);
 if(pendingOnly){render(false);return;}
 document.querySelector('#completed').textContent='Đã hoàn thành '+done.size+'/'+data.privacy.length+' việc';
 document.querySelector('#privacy-meter').value=done.size;
 document.querySelectorAll('[data-group-count]').forEach(label=>{
  const items=data.privacy.filter(x=>x.group===label.dataset.groupCount);
  label.textContent=items.filter(x=>done.has(x.id)).length+'/'+items.length+' đã làm';
 });
});
async function analyze(kind, form) {
 if(!geminiKey && !account) throw Error('Đăng nhập để dùng Gemini của TrustNet, hoặc nhập khóa riêng trong Hồ sơ.');
 const input=String(form.get('input')??'').trim();
 const selected=[form.get('file'),form.get('camera')].find(x=>x?.size);
 if(!geminiKey && selected?.size>4_000_000) throw Error('Tệp gửi qua TrustNet tối đa 4 MB. Hãy nén tệp hoặc chọn tệp khác.');
 if(kind!=='ai'&&!input&&!selected) throw Error('Hãy nhập nội dung cần phân tích.');
 const instructions={
  check:'Sàng lọc dấu hiệu lừa đảo. Chỉ đánh giá nội dung được gửi, không khẳng định đã truy cập trang hoặc xác minh chủ sở hữu. Trả JSON tiếng Việt gồm riskScore (0–100 hoặc null), redFlags (mảng chuỗi), recommendations (mảng chuỗi).',
  ai:'Sàng lọc dấu hiệu chỉnh sửa hoặc tạo sinh từ tệp. Không suy đoán metadata hay nguồn gốc. Trả JSON tiếng Việt gồm suspicionScore (0–100 hoặc null), summary (chuỗi), findings (mảng chuỗi).',
  care:'Bạn là TrustCare, trợ lý an toàn số. Trả lời bình tĩnh bằng tiếng Việt, đề xuất bước tiếp theo. Không yêu cầu mật khẩu, OTP hoặc ảnh riêng tư. Nếu gặp nguy hiểm, khuyên tìm người lớn tin cậy và liên hệ dịch vụ khẩn cấp tại địa phương.'
 };
 const parts=[{text:kind==='ai'?'Phân tích tệp đính kèm.':JSON.stringify({type:form.get('type'), input})}];
 if(kind==='ai'||selected){
  const file=selected;
  if(!file?.size||file.size>10*1024*1024) throw Error('Chọn tệp hợp lệ, tối đa 10 MB.');
  if(!['image/jpeg','image/png','image/webp','image/heic','image/heif','video/mp4','video/webm','video/quicktime','video/mpeg'].includes(file.type)) throw Error('Định dạng tệp chưa được hỗ trợ.');
  const url=await new Promise((resolve,reject)=>{const r=new FileReader();r.onload=()=>resolve(r.result);r.onerror=reject;r.readAsDataURL(file);});
  parts.push({inlineData:{mimeType:file.type,data:url.split(',')[1]}});
 }
 if(!geminiKey){
  const response=await fetch(androidApi+'/ai',{
   method:'POST',
   headers:{'Content-Type':'application/json',Authorization:'Bearer '+account.token},
   body:JSON.stringify({kind,input:kind==='check'?parts[0].text:input,media:parts[1]?.inlineData,history:kind==='care'?chat.slice(-8):[]})
  });
  if(!response.ok) throw Error('Máy chủ chưa hoàn tất phân tích. Vui lòng thử lại.');
  const {answer,model}=await response.json();
  return kind==='care'?answer:{...JSON.parse(answer),model};
 }
 for(const model of ['gemini-2.5-flash-lite','gemini-3.1-flash-lite']){
  const res=await fetch('https://generativelanguage.googleapis.com/v1beta/models/'+model+':generateContent',{
   method:'POST',headers:{'Content-Type':'application/json','x-goog-api-key':geminiKey},
   body:JSON.stringify({systemInstruction:{parts:[{text:instructions[kind]}]},contents:kind==='care'?[...chat.slice(-8).map(x=>({role:x.role,parts:[{text:x.text}]})),{role:'user',parts:[{text:input}]}]:[{parts}],generationConfig:{maxOutputTokens:1000,...(kind==='care'?{}:{responseMimeType:'application/json'})}})
  });
  if(!res.ok&&model==='gemini-2.5-flash-lite'&&[403,404,429].includes(res.status)) continue;
  if(!res.ok) throw Error('Gemini chưa phản hồi thành công (HTTP '+res.status+').');
  const result=(await res.json()).candidates?.[0]?.content?.parts?.filter(x=>!x.thought).map(x=>x.text??'').join('').trim();
  if(!result) throw Error('Gemini chưa trả về kết quả.');
  return kind==='care'?result:{...JSON.parse(result),model};
 }
}
app.addEventListener('submit',async e=>{
 e.preventDefault();
 const form=e.target;
 if(form.dataset.kind==='care'&&chatBusy) return;
 const fields=new FormData(form);
 const status=form.querySelector('[role=status]');
 if(form.id==='key'){geminiKey=String(fields.get('key')).trim();form.reset();status.textContent=geminiKey?'Đã lưu khóa cho phiên này.':'Đã xóa khóa.';return;}
 const buttons=[...form.querySelectorAll('button')];
 buttons.forEach(b=>b.disabled=true);
 status.textContent='Đang xử lý…';
 try{
  if(form.id==='report-form'){
   if(!androidApi||!account) throw Error('Cần kết nối máy chủ TrustNet và đăng nhập để gửi báo cáo.');
   const reply=await fetch(androidApi+'/reports',{method:'POST',headers:{'Content-Type':'application/json',Authorization:'Bearer '+account.token},body:JSON.stringify(Object.fromEntries(fields))});
   if(!reply.ok) throw Error('Chưa gửi được báo cáo.');
   form.reset();status.textContent='Đã gửi báo cáo.';return;
  }
  if(form.id==='auth'){
   if(!androidApi) throw Error('Đăng ký và đăng nhập cần máy chủ TrustNet.');
   const mode=e.submitter?.value||'login';
   const body=Object.fromEntries(fields);
   if(mode==='register'&&!body.name.trim()) throw Error('Vui lòng nhập tên.');
   let res;
   try{
    res=await fetch(androidApi+'/'+mode,{method:'POST',headers:{'Content-Type':'application/json'},body:JSON.stringify(body)});
   }catch{
    throw Error('Không kết nối được máy chủ TrustNet. Kiểm tra mạng và thử lại.');
   }
   if(!res.ok){
    const failure=await res.json().catch(()=>({}));
    if(res.status===409) throw Error('Email đã có tài khoản. Hãy chọn Đăng nhập.');
    if(res.status===401&&failure.error==='invalid_credentials') throw Error('Email hoặc mật khẩu không đúng. Nếu chưa có tài khoản, hãy chọn Đăng ký.');
    if(res.status===400&&failure.error==='invalid_credentials') throw Error('Email không hợp lệ hoặc mật khẩu phải có từ 8 đến 256 ký tự.');
    if(res.status===400&&failure.error==='invalid_name') throw Error('Tên đăng ký phải có từ 1 đến 120 ký tự.');
    if(res.status===404||res.status===405) throw Error('API đăng nhập chưa được triển khai đúng trên máy chủ (HTTP '+res.status+').');
    if(res.status>=500) throw Error('Dịch vụ tài khoản đang lỗi (HTTP '+res.status+'). Cần kiểm tra cấu hình Neon và nhật ký máy chủ.');
    throw Error('Chưa thể xác thực tài khoản (HTTP '+res.status+').');
   }
   account=await res.json();cloudHistory=[];try{await refreshHistory();}catch{status.textContent='Đã đăng nhập nhưng chưa tải được lịch sử.';return;}render();return;
  }
  const kind=form.dataset.kind;
  if(kind==='care'){
   chatBusy=true;lastDraft=String(fields.get('input')).trim();status.textContent='TrustCare đang trả lời…';
   const result=await analyze(kind,fields);
   chat.push({role:'user',text:lastDraft},{role:'model',text:result});lastDraft='';chatBusy=false;
   if(location.hash==='#care') render(false);
   return;
  }
  status.textContent='Đang phân tích…';
  const scanAccount=account;
  const result=await analyze(kind,fields);
  const score=kind==='check'?result.riskScore:result.suspicionScore;
  const valid=typeof score==='number'&&Number.isFinite(score)&&score>=0&&score<=100;
  const point=valid?Math.round(score):null;
  const scoreText=point===null?'Chưa xác minh':point+'/100';
  const flags=kind==='check'?result.redFlags:result.findings;
  const notes=kind==='check'?result.recommendations:[result.summary];
  const list = values => Array.isArray(values)?values.filter(x=>typeof x==='string'):[];
  const resultBox=form.querySelector('#analysis-detail');
  resultBox.innerHTML='<section class="result-card"><h2>'+(kind==='ai'?'Điểm nghi vấn AI':'Mức nguy hiểm ước tính')+'</h2><strong class="risk-score">'+scoreText+'</strong>'+(point===null?'':'<progress max="100" value="'+point+'"></progress>')+'<h3>Dấu hiệu quan sát</h3><ul>'+list(flags).map(x=>'<li>'+esc(x)+'</li>').join('')+'</ul><h3>Khuyến nghị an toàn</h3><ul>'+list(notes).map(x=>'<li>'+esc(x)+'</li>').join('')+'</ul><small>Sàng lọc bằng '+esc(result.model)+'. Kết quả không xác thực nguồn gốc nội dung.</small></section>'+(kind==='check'?'<a class="button outline wide" href="#report">Báo cáo sự cố này lên mạng lưới an toàn</a>':'');
  status.textContent='';
  if(kind==='check'){
   const target=String(fields.get('input')||fields.get('file')?.name||fields.get('camera')?.name||'Ảnh').trim().slice(0,16000);
   const record={label:target.slice(0,100),score:point,result:[scoreText,...list(flags),...list(notes)].join('\n')};
   if(scanAccount&&account===scanAccount){
    try{
     await cloudRequest('/history',{method:'POST',headers:{'Content-Type':'application/json'},body:JSON.stringify({
      id:crypto.randomUUID(),target,type:fields.get('file')?.size||fields.get('camera')?.size?'IMAGE':fields.get('type'),
      risk_score:point??0,risk_level:point===null?'UNKNOWN':point>=70?'HIGH_RISK':point>=40?'MODERATE':'SAFE',
      red_flags:list(flags).join(' || ').slice(0,16000),recommendations:list(notes).join(' || ').slice(0,16000)
     })},scanAccount);
     await refreshHistory(scanAccount);
    }catch{status.textContent='Đã phân tích nhưng chưa lưu được lịch sử lên Neon Cloud.';}
   }else if(!scanAccount) save('trustnet.history',[record,...historyRecords()].slice(0,50));
  }
 }catch(error){status.textContent=error.message||'Không thể hoàn tất. Vui lòng thử lại.';}
 finally{chatBusy=false;buttons.forEach(b=>b.disabled=false);}
});
document.documentElement.classList.toggle('dark',read('trustnet.dark',false));
const modal = document.querySelector('#compose-dialog');
const dialogHead = (title,glyph) => '<div class="dialog-heading"><span>'+icon(glyph)+'</span><h2 id="dialog-title">'+esc(title)+'</h2><button type="button" class="dialog-close" aria-label="Đóng">×</button></div>';
function showDialog(kind) {
 if(modal.open) modal.close();
 const guide=guides[app.dataset.screen]??guides.home;
 if(kind==='quick'){
  modal.innerHTML=dialogHead('Quét nhanh nguy cơ','shield')+'<p>Dán link, số điện thoại hoặc tin nhắn nghi ngờ để kiểm tra tức thì:</p><form id="quick-scan"><input name="query" autocomplete="off" aria-label="Link, số điện thoại hoặc tin nhắn" placeholder="https://... hoặc SĐT / SMS" maxlength="16000" required><button class="wide" disabled>'+icon('check')+'Kiểm tra ngay</button></form>';
  const form=modal.querySelector('form');
  form.addEventListener('input',()=>{form.querySelector('button').disabled=!form.elements.query.value.trim();});
  form.addEventListener('submit',event=>{
   event.preventDefault();
   const query=form.elements.query.value.trim();
   if(!query) return;
   modal.close();
   const start=()=>{
    checkType='URL';render();
    const scan=app.querySelector('form[data-kind=check]');
    scan.elements.input.value=query;
    scan.requestSubmit();
   };
   if(location.hash==='#check') start();
   else {window.addEventListener('hashchange',start,{once:true});location.hash='check';}
  });
 }else{
  modal.innerHTML=dialogHead(guide.title,'guide')+'<p><strong>'+esc(guide.subtitle)+'</strong></p><p>'+esc(guide.overview)+'</p>'+(guide.tips.length?'<h3>Mẹo &amp; Khuyến nghị quan trọng:</h3><ul>'+guide.tips.map(t=>'<li>'+esc(t)+'</li>').join('')+'</ul>':'')+(guide.hotline?'<p>Hotline Khẩn cấp: '+esc(guide.hotline)+'</p>':'')+'<button class="wide dialog-done" type="button">Đã hiểu</button>';
 }
 modal.querySelector('.dialog-close').addEventListener('click',()=>modal.close());
 modal.querySelector('.dialog-done')?.addEventListener('click',()=>modal.close());
 modal.showModal();
}
document.addEventListener('click',event=>{
 const trigger=event.target.closest('[data-dialog]');
 if(trigger){event.preventDefault();showDialog(trigger.dataset.dialog);}
});
modal.addEventListener('click',event=>{
 if(event.target!==modal) return;
 const r=modal.getBoundingClientRect();
 if(event.clientX<r.left||event.clientX>r.right||event.clientY<r.top||event.clientY>r.bottom) modal.close();
});
function navigate(){
 render();
 if(location.hash==='#notifications'){
  refreshAlerts().then(()=>{if(location.hash==='#notifications')render(false);}).catch(()=>{});
 }
}
window.addEventListener('hashchange',navigate);
navigate();
if('serviceWorker' in navigator && window.isSecureContext) navigator.serviceWorker.register('./sw.js').catch(console.warn);
