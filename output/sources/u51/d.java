package u51;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.fragment.app.g0;
import com.aliexpress.app.AEApp;
import com.aliexpress.service.utils.l;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static d f70381g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f70382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile a f70383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Intent f70384c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Intent f70386e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CopyOnWriteArrayList f70385d = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f70387f = 0;

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            Iterator it = d.this.f70385d.iterator();
            while (it.hasNext()) {
                ((BroadcastReceiver) it.next()).onReceive(context, intent);
            }
        }
    }

    public d() {
        this.f70382a = false;
        try {
            this.f70382a = com.aidc.immortal.a.f8351a.getSharedPreferences("ae_enable_startup_optimize_sp", 0).getString("is_broadcast_receiver_optimize", "false").equalsIgnoreCase(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    public static d a() {
        if (f70381g == null) {
            synchronized (d.class) {
                try {
                    if (f70381g == null) {
                        f70381g = new d();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f70381g;
    }

    public final Intent b(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        AEApp aEApp = com.aidc.immortal.a.f8351a;
        if (this.f70382a && intentFilter != null && intentFilter.actionsIterator() != null) {
            Iterator<String> itActionsIterator = intentFilter.actionsIterator();
            while (true) {
                if (!itActionsIterator.hasNext()) {
                    if (broadcastReceiver == null || !g0.b(aEApp)) {
                        break;
                        break;
                    }
                    if (this.f70383b == null) {
                        this.f70383b = new a();
                        IntentFilter intentFilter2 = new IntentFilter();
                        intentFilter2.addAction("android.intent.action.SCREEN_OFF");
                        intentFilter2.addAction("android.intent.action.USER_PRESENT");
                        aEApp.registerReceiverParent(this.f70383b, intentFilter2);
                        this.f70384c = new Intent();
                    }
                    this.f70385d.add(broadcastReceiver);
                    l.a("BroadcastReceiverOpt", "registerReceiver optimized: android.intent.action.SCREEN_OFF receiver: " + broadcastReceiver, new Object[0]);
                    return this.f70384c;
                }
                String next = itActionsIterator.next();
                if (!next.equals("android.intent.action.SCREEN_OFF") && !next.equals("android.intent.action.USER_PRESENT")) {
                    break;
                }
            }
        }
        if (this.f70382a && broadcastReceiver == null && intentFilter != null && intentFilter.actionsIterator() != null) {
            Iterator<String> itActionsIterator2 = intentFilter.actionsIterator();
            while (itActionsIterator2.hasNext()) {
                if (!itActionsIterator2.next().equals("android.intent.action.BATTERY_CHANGED")) {
                }
            }
            if (g0.b(aEApp)) {
                if (System.currentTimeMillis() - this.f70387f > 20000) {
                    this.f70386e = aEApp.registerReceiverParent(null, intentFilter);
                    this.f70387f = System.currentTimeMillis();
                    l.a("BroadcastReceiverOpt", "registerReceiver overtime: android.intent.action.BATTERY_CHANGED", new Object[0]);
                }
                l.a("BroadcastReceiverOpt", "registerReceiver optimized: android.intent.action.BATTERY_CHANGED", new Object[0]);
                return this.f70386e;
            }
        }
        return null;
    }

    public final boolean c(BroadcastReceiver broadcastReceiver) {
        if (broadcastReceiver != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = this.f70385d;
            if (copyOnWriteArrayList.contains(broadcastReceiver)) {
                copyOnWriteArrayList.remove(broadcastReceiver);
                l.a("BroadcastReceiverOpt", "unregisterReceiver optimized: ".concat(d.class.getName()), new Object[0]);
                return true;
            }
        }
        return false;
    }
}
