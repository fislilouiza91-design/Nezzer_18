package ox1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import com.taobao.tao.remotebusiness.RequestPoolManager;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.intf.Mtop;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {
    public final Context d;
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final IntentFilter b = new IntentFilter("mtopsdk.extra.antiattack.result.notify.action");
    public final Handler c = new Handler(Looper.getMainLooper());
    public final RunnableC0144a e = new RunnableC0144a();
    public final b f = new b();

    /* JADX INFO: renamed from: ox1.a$a, reason: collision with other inner class name */
    public class RunnableC0144a implements Runnable {
        public RunnableC0144a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            a aVar = a.this;
            aVar.a.set(false);
            RequestPoolManager.getPool(RequestPoolManager.Type.ANTI).failAllRequest(Mtop.instance("INNER", aVar.d), "", "ANDROID_SYS_API_41X_ANTI_ATTACK", "哎哟喂,被挤爆啦,请稍后重试(419)!");
        }
    }

    public class b extends BroadcastReceiver {
        public b() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            a aVar = a.this;
            try {
                try {
                    try {
                        String stringExtra = intent.getStringExtra("Result");
                        TBSdkLog.g("mtopsdk.AntiAttackHandlerImpl", null, "[onReceive]AntiAttack result: " + stringExtra);
                        if ("success".equals(stringExtra)) {
                            RequestPoolManager.getPool(RequestPoolManager.Type.ANTI).retryAllRequest(Mtop.instance("INNER", aVar.d), "");
                        } else {
                            RequestPoolManager.getPool(RequestPoolManager.Type.ANTI).failAllRequest(Mtop.instance("INNER", aVar.d), "", "ANDROID_SYS_API_41X_ANTI_ATTACK", "哎哟喂,被挤爆啦,请稍后重试(419)!");
                        }
                        aVar.c.removeCallbacks(aVar.e);
                        aVar.a.set(false);
                        aVar.d.unregisterReceiver(aVar.f);
                    } catch (Exception unused) {
                        TBSdkLog.d("mtopsdk.AntiAttackHandlerImpl", null, "[onReceive]AntiAttack exception");
                        RequestPoolManager.getPool(RequestPoolManager.Type.ANTI).failAllRequest(Mtop.instance("INNER", aVar.d), "", "ANDROID_SYS_API_41X_ANTI_ATTACK", "哎哟喂,被挤爆啦,请稍后重试(419)!");
                        aVar.c.removeCallbacks(aVar.e);
                        aVar.a.set(false);
                        aVar.d.unregisterReceiver(aVar.f);
                    }
                } catch (Throwable th) {
                    aVar.c.removeCallbacks(aVar.e);
                    aVar.a.set(false);
                    try {
                        aVar.d.unregisterReceiver(aVar.f);
                    } catch (Exception unused2) {
                        TBSdkLog.d("mtopsdk.AntiAttackHandlerImpl", null, "waiting antiattack exception");
                    }
                    throw th;
                }
            } catch (Exception unused3) {
                TBSdkLog.d("mtopsdk.AntiAttackHandlerImpl", null, "waiting antiattack exception");
            }
        }
    }

    public a(Context context) {
        this.d = context;
    }
}
