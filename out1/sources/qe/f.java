package qe;

import android.content.Context;
import android.graphics.drawable.TransitionDrawable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f<T> implements e<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f15452a;

    public f(Context context) {
        this.f15452a = context;
    }

    @Override // qe.e
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1591186345")) {
            iSurgeon.surgeon$dispatch("1591186345", new Object[]{this});
        }
    }

    @Override // qe.e
    public final void c(T t7) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2051278192")) {
            iSurgeon.surgeon$dispatch("2051278192", new Object[]{this, t7});
        } else if (t7 instanceof TransitionDrawable) {
            ((TransitionDrawable) t7).startTransition(0);
        }
    }

    @Override // qe.e
    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1818078636")) {
            iSurgeon.surgeon$dispatch("1818078636", new Object[]{this});
        } else {
            te.g.n().a(this);
        }
    }

    @Override // qe.e
    public final Context getContext() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1893581371") ? (Context) iSurgeon.surgeon$dispatch("-1893581371", new Object[]{this}) : this.f15452a;
    }
}
