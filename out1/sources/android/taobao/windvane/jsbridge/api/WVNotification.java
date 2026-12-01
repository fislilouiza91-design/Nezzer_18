package android.taobao.windvane.jsbridge.api;

import android.media.ToneGenerator;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import c1.n;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class WVNotification extends WVApiPlugin {
    private static final String TAG = "WVNotification";

    public class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f530a;

        public a(int i10) {
            this.f530a = i10;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            ToneGenerator toneGenerator = new ToneGenerator(1, 100);
            for (int i10 = 0; i10 < this.f530a; i10++) {
                toneGenerator.startTone(24);
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException e10) {
                    e10.printStackTrace();
                }
            }
            toneGenerator.stopTone();
            toneGenerator.release();
        }
    }

    public final void beep(String str, WVCallBackContext wVCallBackContext) {
        try {
            new a(Integer.parseInt(new JSONObject(str).optString("count"))).start();
            wVCallBackContext.success("{}");
        } catch (JSONException unused) {
            n.g();
            wVCallBackContext.error("param error");
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if (!"beep".equals(str)) {
            return false;
        }
        beep(str2, wVCallBackContext);
        return true;
    }
}
