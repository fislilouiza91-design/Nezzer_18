package to1;

import android.os.Handler;
import android.os.Looper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static d e;
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final AtomicBoolean b = new AtomicBoolean(false);
    public final Handler c = new Handler(Looper.getMainLooper());
    public final ArrayList d = new ArrayList(2);

    public interface a {
        void a();
    }

    public static d c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1774692959")) {
            return (d) iSurgeon.surgeon$dispatch("-1774692959", new Object[0]);
        }
        if (e == null) {
            synchronized (d.class) {
                try {
                    if (e == null) {
                        e = new d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return e;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2080762831")) {
            iSurgeon.surgeon$dispatch("-2080762831", new Object[]{this});
            return;
        }
        if (d()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "576003569")) {
                iSurgeon2.surgeon$dispatch("576003569", new Object[]{this, Boolean.TRUE});
            } else {
                this.c.post(new c(this));
            }
        }
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1728328955") ? ((Boolean) iSurgeon.surgeon$dispatch("1728328955", new Object[]{this})).booleanValue() : d();
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "591374960")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("591374960", new Object[]{this})).booleanValue();
        }
        return this.a.get() && this.b.get();
    }

    public final void e(e.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1636973787")) {
            iSurgeon.surgeon$dispatch("-1636973787", new Object[]{this, aVar});
        } else {
            this.c.post(new b(this, aVar));
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "623985346")) {
            iSurgeon.surgeon$dispatch("623985346", new Object[]{this});
            return;
        }
        AtomicBoolean atomicBoolean = this.b;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        a();
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-102130951")) {
            iSurgeon.surgeon$dispatch("-102130951", new Object[]{this});
            return;
        }
        AtomicBoolean atomicBoolean = this.a;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        a();
    }
}
