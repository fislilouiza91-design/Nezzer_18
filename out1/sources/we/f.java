package we;

import android.graphics.drawable.Drawable;
import androidx.room.j;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.bumptech.glide.request.SingleRequest;
import qe.e;
import rf1.i;
import uf1.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f<T extends qe.e<Z>, Z> extends rf1.b<Z> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f16794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f16795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f16796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f16797e;

    public f() {
        throw null;
    }

    public f(T t7, b bVar) {
        this.f16795c = Integer.MIN_VALUE;
        this.f16796d = Integer.MIN_VALUE;
        this.f16794b = t7;
        this.f16797e = bVar;
    }

    public final qe.e a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "19481953") ? (qe.e) iSurgeon.surgeon$dispatch("19481953", new Object[]{this}) : this.f16794b;
    }

    public final void c(SingleRequest singleRequest) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "301689259")) {
            iSurgeon.surgeon$dispatch("301689259", new Object[]{this, singleRequest});
            return;
        }
        int i10 = this.f16795c;
        int i11 = this.f16796d;
        if (!m.i(i10, i11)) {
            throw new IllegalArgumentException(j.d(i10, "Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: ", i11, " and height: ", ", either provide dimensions in the constructor or call override()"));
        }
        singleRequest.b(i10, i11);
    }

    public final void d(Z z10, sf1.f<? super Z> fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1825032982")) {
            iSurgeon.surgeon$dispatch("-1825032982", new Object[]{this, z10, fVar});
            return;
        }
        T t7 = this.f16794b;
        if (t7 != null) {
            t7.c(z10);
            this.f16797e.f16782m.remove(Integer.valueOf(t7.hashCode()));
        }
    }

    public final void e(i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1215333059")) {
            iSurgeon.surgeon$dispatch("-1215333059", new Object[]{this, iVar});
        }
    }

    public final void f(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "865194189")) {
            iSurgeon.surgeon$dispatch("865194189", new Object[]{this, drawable});
        }
    }

    public final void j(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-30567865")) {
            iSurgeon.surgeon$dispatch("-30567865", new Object[]{this, drawable});
            return;
        }
        T t7 = this.f16794b;
        if (t7 != null) {
            t7.a();
            this.f16797e.f16782m.remove(Integer.valueOf(t7.hashCode()));
        }
    }

    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "477877770")) {
            iSurgeon.surgeon$dispatch("477877770", new Object[]{this});
            return;
        }
        T t7 = this.f16794b;
        if (t7 != null) {
            this.f16797e.f16782m.remove(Integer.valueOf(t7.hashCode()));
        }
    }
}
