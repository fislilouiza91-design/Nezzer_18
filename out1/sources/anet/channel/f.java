package anet.channel;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.util.ALog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f3833a = new AtomicBoolean(false);

    public static void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1939083228")) {
            iSurgeon.surgeon$dispatch("1939083228", new Object[0]);
            return;
        }
        if (f3833a.compareAndSet(false, true)) {
            if (g.o()) {
                if (b.X()) {
                    k3.a.g();
                }
                if (b.t0()) {
                    AtomicInteger atomicInteger = d3.j.f12731a;
                    SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(g.d());
                    d3.j.f12732b = defaultSharedPreferences;
                    Set<String> stringSet = defaultSharedPreferences.getStringSet("http_detector_host", null);
                    d3.j.f12733c = new CopyOnWriteArraySet<>();
                    if (stringSet != null && stringSet.size() > 0) {
                        d3.j.f12733c.addAll(stringSet);
                    }
                    ALog.e("awcn.HttpStrategyDetector", "init host :" + d3.j.f12733c.toString(), null, new Object[0]);
                    anet.channel.strategy.n.a().j(d3.j.f12734d);
                    d3.j.b();
                }
            }
            if (d3.l.f12744c.compareAndSet(false, true)) {
                d3.l.f12742a = new d3.a();
                d3.l.b();
                NetworkStatusHelper.a(d3.l.f12747f);
            }
        }
    }
}
