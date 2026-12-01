package i4;

import android.os.Looper;
import com.ahe.android.hybridengine.AHEEngineConfig;
import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.d0;
import com.ahe.android.hybridengine.g;
import com.ahe.android.hybridengine.l0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class c implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ThreadLocal<d0> f13887g = new ThreadLocal<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AHERuntimeContext f13888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AHEEngineConfig f13889b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f13890c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AHERenderOptions f13891d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f13892e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f13893f;

    public c(AHERuntimeContext aHERuntimeContext, AHERenderOptions aHERenderOptions, l0 l0Var, g gVar, j6.b bVar) {
        this.f13888a = aHERuntimeContext;
        this.f13891d = aHERenderOptions;
        this.f13889b = gVar.d();
        this.f13890c = gVar;
        if (bVar != null) {
            new WeakReference(bVar);
        }
        if (l0Var != null) {
            new WeakReference(l0Var);
        }
        System.nanoTime();
    }

    public final AHERuntimeContext a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1600779752") ? (AHERuntimeContext) iSurgeon.surgeon$dispatch("1600779752", new Object[]{this}) : this.f13888a;
    }

    @Override // java.lang.Runnable
    public void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1176372762")) {
            iSurgeon.surgeon$dispatch("-1176372762", new Object[]{this});
            return;
        }
        try {
            Field declaredField = Looper.class.getDeclaredField("sThreadLocal");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(Looper.getMainLooper());
            if (obj instanceof ThreadLocal) {
                ((ThreadLocal) obj).set(Looper.getMainLooper());
            }
        } catch (Throwable unused) {
        }
    }

    public c() {
    }
}
