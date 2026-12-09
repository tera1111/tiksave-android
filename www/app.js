const input=document.querySelector('#url'), status=document.querySelector('#status'), button=document.querySelector('#download');
const say=(s)=>status.textContent=s;
document.querySelector('#paste').addEventListener('click',async()=>{try{const t=await navigator.clipboard.readText();if(t)input.value=t;else say('Clipboard is empty.');}catch(e){say('Paste is unavailable. Long-press the field and choose Paste.');}});
function validHttp(u){try{const x=new URL(u);return x.protocol==='https:'||x.protocol==='http:';}catch{return false;}}
button.addEventListener('click',async()=>{
 const url=input.value.trim();
 if(!validHttp(url)){say('Please paste a valid HTTPS or HTTP link.');return;}
 const host=new URL(url).hostname.toLowerCase();
 if(host==='tiktok.com'||host.endsWith('.tiktok.com')||host==='vm.tiktok.com'){
   say('TikTok link detected. Open it in TikTok and use Download when the creator has enabled it. For a watermark-free file, ask the creator for their original downloadable video link.');
   return;
 }
 const downloader=window.Capacitor?.Plugins?.TikSaveDownloader;
 if(!downloader){say('Native download service is not available. Install the Android build.');return;}
 button.disabled=true;say('Starting download…');
 try{const result=await downloader.download({url});say(result?.message||'Download added. Check your notifications.');}
 catch(e){say(e?.message||'Could not start download. Check the link and try again.');}
 finally{button.disabled=false;}
});