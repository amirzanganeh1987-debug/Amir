package ir.game.sood;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;

public class MainActivity extends Activity {
  private WebView w;
  @Override protected void onCreate(Bundle b) {
    super.onCreate(b);
    w = new WebView(this);
    w.getSettings().setDomStorageEnabled(true);
    w.getSettings().setMediaPlaybackRequiresUserGesture(false);
    w.addJavascriptInterface(new Object() {
      @android.webkit.JavascriptInterface public void exit() { finish(); }
    }, "Android");
    w.getSettings().setJavaScriptEnabled(true);
    w.loadUrl("file:///android_asset/index.html");
    setContentView(w);
  }
  @Override protected void onPause() { super.onPause(); w.evaluateJavascript("window.bg&&bg(true)", null); }
  @Override protected void onResume() { super.onResume(); w.evaluateJavascript("window.bg&&bg(false)", null); }
}
