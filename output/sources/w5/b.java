package w5;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import java.util.Map;
import y5.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements c6.a<Integer, WeakReference<View>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f71870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f71871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f71872c;

    public b(e eVar, float f12, boolean z12) {
        this.f71870a = eVar;
        this.f71871b = Math.min(f12, 1.0f);
        this.f71872c = z12;
    }

    @Override // c6.a
    public final boolean a(String str, Object obj, Object obj2, Map map) {
        Integer num = (Integer) obj;
        WeakReference weakReference = (WeakReference) obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1148611476")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1148611476", new Object[]{this, num, weakReference, str, map})).booleanValue();
        }
        View view = (View) weakReference.get();
        if (view == null) {
            return false;
        }
        boolean zA = e6.a.a(view, this.f71871b);
        if (this.f71872c && !zA) {
            this.f71870a.c(str, new c(num.intValue(), -1L, weakReference));
        }
        return zA;
    }

    @Override // c6.a
    public final void b(Object obj, Object obj2, String str) {
        Integer num = (Integer) obj;
        WeakReference weakReference = (WeakReference) obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "168814067")) {
            iSurgeon.surgeon$dispatch("168814067", new Object[]{this, num, weakReference, str});
        } else {
            this.f71870a.a(str, new c(num.intValue(), System.currentTimeMillis(), weakReference));
        }
    }

    @Override // c6.a
    public final boolean c(Object obj, Object obj2, String str) {
        Integer num = (Integer) obj;
        WeakReference weakReference = (WeakReference) obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-776387912")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-776387912", new Object[]{this, num, weakReference, str})).booleanValue();
        }
        return false;
    }

    @Override // c6.a
    public final void d(Object obj, Integer num, String str) {
        WeakReference weakReference = (WeakReference) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "171020743")) {
            iSurgeon.surgeon$dispatch("171020743", new Object[]{this, num, weakReference, str});
        } else {
            this.f71870a.c(str, new c(num.intValue(), -1L, weakReference));
        }
    }
}
