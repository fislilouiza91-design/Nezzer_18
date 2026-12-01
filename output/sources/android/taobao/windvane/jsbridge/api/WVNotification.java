package android.taobao.windvane.jsbridge.api;

import android.media.ToneGenerator;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import c1.n;
import com.taobao.message.ripple.constant.RippleMonitorConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class WVNotification extends WVApiPlugin {
    private static final String TAG = "WVNotification";

    public class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f1056a;

        public a(int i12) {
            this.f1056a = i12;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            ToneGenerator toneGenerator = new ToneGenerator(1, 100);
            for (int i12 = 0; i12 < this.f1056a; i12++) {
                toneGenerator.startTone(24);
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException e12) {
                    e12.printStackTrace();
                }
            }
            toneGenerator.stopTone();
            toneGenerator.release();
        }
    }

    public final void beep(String str, WVCallBackContext wVCallBackContext) {
        try {
            new a(Integer.parseInt(new JSONObject(str).optString(RippleMonitorConstants.MONITOR_MEASURE_DB_COST_COUNT))).start();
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
