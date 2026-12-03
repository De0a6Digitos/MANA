package com.mana.biblia;
import android.app.Activity; import android.os.Bundle; import android.webkit.WebView; import android.webkit.JavascriptInterface; import android.speech.tts.TextToSpeech; import java.util.Locale; import android.widget.Toast;
public class MainActivity extends Activity {
 private TextToSpeech tts; private boolean ready=false; private WebView web;
 @Override public void onCreate(Bundle b){super.onCreate(b);getWindow().setStatusBarColor(0xff101d19);getWindow().setNavigationBarColor(0xff13231e);tts=new TextToSpeech(this,status->{if(status==TextToSpeech.SUCCESS){int r=tts.setLanguage(new Locale("pt","BR"));ready=r>=0;tts.setSpeechRate(.88f);}});web=new WebView(this);web.getSettings().setJavaScriptEnabled(true);web.getSettings().setDomStorageEnabled(true);web.addJavascriptInterface(new Voice(),"Android");setContentView(web);web.loadUrl("file:///android_asset/index.html");}
 class Voice {@JavascriptInterface public void speak(String text){runOnUiThread(()->{if(ready)tts.speak(text,TextToSpeech.QUEUE_FLUSH,null,"mana");else Toast.makeText(MainActivity.this,"Instale uma voz em português nas configurações do Android.",Toast.LENGTH_LONG).show();});} @JavascriptInterface public void stop(){runOnUiThread(()->{if(tts!=null)tts.stop();});}}
 @Override protected void onDestroy(){if(tts!=null){tts.stop();tts.shutdown();}super.onDestroy();}
 @Override public void onBackPressed(){web.evaluateJavascript("go('home')",null);}
}
