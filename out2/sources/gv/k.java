package gv;

import android.view.Choreographer;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class k extends y {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final WeakReference<View> c;

    @NotNull
    public final Choreographer d;

    @NotNull
    public final a0.b e;

    @NotNull
    public final ArrayList f;

    @NotNull
    public final f g;

    @NotNull
    public final a h;

    public static final class a extends z {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ i a;
        public final /* synthetic */ k b;

        public a(i iVar, k kVar) {
            this.a = iVar;
            this.b = kVar;
        }

        @Override // gv.z
        public final void a(long j, long j2, long j3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2111976903")) {
                iSurgeon.surgeon$dispatch("-2111976903", new Object[]{this, Long.valueOf(j), Long.valueOf(j2), Long.valueOf(j3)});
                return;
            }
            i iVar = this.a;
            iVar.b(this.b.d(j, j2, (long) (iVar.a() * j3)));
        }
    }

    public k(@NotNull i iVar, @NotNull View view) {
        kotlin.jvm.internal.i.f(iVar, "jankStats");
        this.c = new WeakReference<>(view);
        Choreographer choreographer = Choreographer.getInstance();
        kotlin.jvm.internal.i.e(choreographer, "getInstance()");
        this.d = choreographer;
        this.e = a0.f.b(view);
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = new f(0L, 0L, false, arrayList);
        this.h = new a(iVar, this);
    }

    public static void a(boolean z, View view, k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-994248015")) {
            iSurgeon.surgeon$dispatch("-994248015", new Object[]{Boolean.valueOf(z), view, kVar});
            return;
        }
        kotlin.jvm.internal.i.f(kVar, "this$0");
        a aVar = kVar.h;
        if (!z) {
            e.e.d(view, aVar);
            return;
        }
        e.a aVar2 = e.e;
        ISurgeon iSurgeon2 = $surgeonFlag;
        aVar2.a(view, InstrumentAPI.support(iSurgeon2, "1320773336") ? (Choreographer) iSurgeon2.surgeon$dispatch("1320773336", new Object[]{kVar}) : kVar.d, aVar);
    }

    @NotNull
    public final WeakReference<View> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1842242551") ? (WeakReference) iSurgeon.surgeon$dispatch("-1842242551", new Object[]{this}) : this.c;
    }

    public final long c(@Nullable View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1894836968") ? ((Long) iSurgeon.surgeon$dispatch("-1894836968", new Object[]{this, view})).longValue() : e.e.c(view);
    }

    @NotNull
    public final f d(long j, long j2, long j3) {
        long j4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "562947177")) {
            return (f) iSurgeon.surgeon$dispatch("562947177", new Object[]{this, Long.valueOf(j), Long.valueOf(j2), Long.valueOf(j3)});
        }
        a0 a0VarA = this.e.a();
        if (a0VarA == null) {
            j4 = j;
        } else {
            j4 = j;
            a0VarA.c(j4, j + j2, this.f);
        }
        boolean z = j2 > j3;
        f fVar = this.g;
        fVar.g(j4, j2, z);
        return fVar;
    }

    public final long e() throws IllegalAccessException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-470140728")) {
            return ((Long) iSurgeon.surgeon$dispatch("-470140728", new Object[]{this})).longValue();
        }
        Object obj = e.e.b().get(this.d);
        if (obj != null) {
            return ((Long) obj).longValue();
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
    }

    @NotNull
    public final a0.b f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-629112310") ? (a0.b) iSurgeon.surgeon$dispatch("-629112310", new Object[]{this}) : this.e;
    }

    @NotNull
    public final List<b0> g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-34454097") ? (List) iSurgeon.surgeon$dispatch("-34454097", new Object[]{this}) : this.f;
    }

    public void h(final boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2309792")) {
            iSurgeon.surgeon$dispatch("2309792", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        final View view = this.c.get();
        if (view == null) {
            return;
        }
        view.post(new Runnable() { // from class: gv.j
            @Override // java.lang.Runnable
            public final void run() {
                k.a(z, view, this);
            }
        });
    }
}
