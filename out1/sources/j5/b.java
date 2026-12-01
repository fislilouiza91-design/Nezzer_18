package j5;

import android.content.Context;
import android.view.Choreographer;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.FragmentActivity;
import androidx.p002lifecycle.Lifecycle;
import androidx.p002lifecycle.v;
import androidx.p002lifecycle.x;
import com.ahe.android.hybridengine.AHEOptimizeRootView;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.k0;
import com.ahe.android.hybridengine.r;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import i4.e;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import u5.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(api = 16)
public final class b implements Choreographer.FrameCallback {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f14199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f14200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f14201c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k0 f14202d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public r f14203e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public HashMap f14204f;

    public final void a(AHERootView aHERootView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2128827405")) {
            iSurgeon.surgeon$dispatch("2128827405", new Object[]{this, aHERootView});
            return;
        }
        HashMap map = this.f14204f;
        if (map == null || !map.containsKey(aHERootView)) {
            return;
        }
        map.remove(aHERootView);
    }

    public final void b(AHERootView aHERootView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-255067265")) {
            iSurgeon.surgeon$dispatch("-255067265", new Object[]{this, aHERootView});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1241516155")) {
            iSurgeon2.surgeon$dispatch("1241516155", new Object[]{this, aHERootView});
        } else {
            if (!this.f14199a) {
                Context context = aHERootView.getContext();
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1463958683")) {
                    iSurgeon3.surgeon$dispatch("1463958683", new Object[]{this, context});
                } else {
                    try {
                        if (context instanceof e) {
                            context = ((e) context).a();
                        }
                        if (context != null && (context instanceof FragmentActivity)) {
                            ((FragmentActivity) context).getLifecycle().a(new v() { // from class: com.ahe.android.hybridengine.progressive.AHEProgressiveRenderTaskCenter$1
                                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                @Override // androidx.p002lifecycle.v
                                public final void r(@NonNull x xVar, @NonNull Lifecycle.Event event) {
                                    ISurgeon iSurgeon4 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon4, "1298107974")) {
                                        iSurgeon4.surgeon$dispatch("1298107974", new Object[]{this, xVar, event});
                                    } else if (event == Lifecycle.Event.ON_DESTROY) {
                                        this.f5308a.f14201c = true;
                                    }
                                }
                            });
                        }
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                }
                this.f14199a = true;
            }
            if (!this.f14200b) {
                Choreographer.getInstance().postFrameCallback(this);
                this.f14200b = true;
            }
        }
        boolean z10 = aHERootView instanceof AHEOptimizeRootView;
        HashMap map = this.f14204f;
        if (z10) {
            c cVar = new c();
            cVar.f14205a = aHERootView;
            cVar.f14207c = this.f14203e;
            map.put(aHERootView, cVar);
            return;
        }
        c cVar2 = new c();
        cVar2.f14205a = aHERootView;
        cVar2.f14206b = this.f14202d;
        map.put(aHERootView, cVar2);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "875469388")) {
            iSurgeon.surgeon$dispatch("875469388", new Object[]{this, Long.valueOf(j10)});
            return;
        }
        boolean z10 = this.f14201c;
        HashMap map = this.f14204f;
        if (z10) {
            map.clear();
            return;
        }
        long jNanoTime = System.nanoTime();
        long j11 = (jNanoTime - j10) / 1000000;
        if (j11 >= 30) {
            f fVar = f.f16403a;
            if (fVar.d()) {
                fVar.g("AHEProgressiveRenderTaskCenter", "jump frame,delayTime: " + j11);
            }
            Choreographer.getInstance().postFrameCallback(this);
            return;
        }
        if (map.isEmpty()) {
            return;
        }
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            ((d) ((Map.Entry) it.next()).getValue()).run();
        }
        f fVar2 = f.f16403a;
        if (fVar2.d()) {
            StringBuilder sbA = androidx.concurrent.futures.a.a((System.nanoTime() - jNanoTime) / 1000000, "doFrame complete:secondRenderTime ", "delayTime: ");
            sbA.append(j11);
            fVar2.g("AHEProgressiveRenderTaskCenter", sbA.toString());
        }
        map.clear();
        this.f14200b = false;
    }
}
