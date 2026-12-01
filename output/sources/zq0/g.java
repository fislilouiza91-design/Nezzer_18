package zq0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final g f75649a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final LinkedHashMap f75650b = new LinkedHashMap();

    public final void a(long j12, @NotNull f view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1403002870")) {
            iSurgeon.surgeon$dispatch("1403002870", new Object[]{this, Long.valueOf(j12), view});
        } else {
            kotlin.jvm.internal.i.f(view, "view");
            f75650b.put(Long.valueOf(j12), new WeakReference(view));
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-775387004")) {
            iSurgeon.surgeon$dispatch("-775387004", new Object[]{this});
        } else {
            f75650b.clear();
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1043272507")) {
            iSurgeon.surgeon$dispatch("1043272507", new Object[]{this});
            return;
        }
        Iterator it = f75650b.values().iterator();
        while (it.hasNext()) {
            f fVar = (f) ((WeakReference) it.next()).get();
            if (fVar != null) {
                fVar.onInvisible();
            }
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1254029590")) {
            iSurgeon.surgeon$dispatch("1254029590", new Object[]{this});
            return;
        }
        Iterator it = f75650b.values().iterator();
        while (it.hasNext()) {
            f fVar = (f) ((WeakReference) it.next()).get();
            if (fVar != null) {
                fVar.onVisible();
            }
        }
    }
}
