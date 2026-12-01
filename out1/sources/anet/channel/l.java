package anet.channel;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Collection;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f3857c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap f3858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ConcurrentHashMap f3859b;

    public final int a(String str) {
        Integer num;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1508363735")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1508363735", new Object[]{this, str})).intValue();
        }
        synchronized (this.f3858a) {
            num = (Integer) this.f3858a.get(str);
        }
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public final o b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1595628394")) {
            return (o) iSurgeon.surgeon$dispatch("1595628394", new Object[]{this, str});
        }
        return b.c1() ? (o) f3857c.get(str) : (o) this.f3859b.get(str);
    }

    public final Collection<o> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-437757668")) {
            return (Collection) iSurgeon.surgeon$dispatch("-437757668", new Object[]{this});
        }
        return b.c1() ? f3857c.values() : this.f3859b.values();
    }

    public final void d(String str, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2029143324")) {
            iSurgeon.surgeon$dispatch("2029143324", new Object[]{this, str, Integer.valueOf(i10)});
        } else {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("host cannot be null or empty");
            }
            synchronized (this.f3858a) {
                this.f3858a.put(str, Integer.valueOf(i10));
            }
        }
    }

    public final void e(o oVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "516322201")) {
            iSurgeon.surgeon$dispatch("516322201", new Object[]{this, oVar});
            return;
        }
        if (oVar == null) {
            throw new NullPointerException("info is null");
        }
        String str = oVar.f3861a;
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("host cannot be null or empty");
        }
        this.f3859b.put(str, oVar);
        f3857c.put(str, oVar);
    }

    public final o f(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1425001490")) {
            return (o) iSurgeon.surgeon$dispatch("-1425001490", new Object[]{this, str});
        }
        f3857c.remove(str);
        return (o) this.f3859b.remove(str);
    }
}
