package dc;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap<String, String> f12905a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Boolean f12906b = null;

    public static void a(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2125892502")) {
            iSurgeon.surgeon$dispatch("2125892502", new Object[]{context});
            return;
        }
        if (b()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1326548795")) {
                iSurgeon2.surgeon$dispatch("-1326548795", new Object[]{context});
            } else {
                l2.a.b(context).c(new BroadcastReceiver() { // from class: com.alibaba.aliexpress.gundam.init.ErrorMsgMgr$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context2, Intent intent) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-1110662828")) {
                            iSurgeon3.surgeon$dispatch("-1110662828", new Object[]{this, context2, intent});
                        } else {
                            dc.b.f12905a.clear();
                        }
                    }
                }, androidx.appcompat.app.p.a("language_changed_broadcast_event"));
            }
            tx1.c.q.p = new com.aliexpress.module.cart.anc.engine.f(context, 4);
        }
    }

    public static boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        boolean zEquals = false;
        if (InstrumentAPI.support(iSurgeon, "-1781800755")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1781800755", new Object[0])).booleanValue();
        }
        Boolean bool = f12906b;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            zEquals = "true".equals(com.aidc.immortal.a.f6247a.getSharedPreferences("ae_enable_startup_optimize_sp", 0).getString("enable_opt_error_msg", "false"));
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        f12906b = Boolean.valueOf(zEquals);
        return zEquals;
    }
}
