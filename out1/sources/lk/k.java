package lk;

import android.view.View;
import androidx.annotation.NonNull;
import com.alibaba.global.payment.ui.edge.RelativeEdge;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class k extends RelativeEdge {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final View f14629g;

    public k(@NonNull View view, int i10, int i11, int i12, int i13) {
        this.f11224a = i11;
        this.f11225b = i13;
        this.f11226c = i10;
        this.f11227d = i11;
        this.f11228e = i12;
        this.f11229f = i13;
        this.f14629g = view;
    }

    public final void c(int i10, @NonNull o1.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1333102011")) {
        } else {
            a(this.f14629g, bVar, i10);
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1212874498")) {
            iSurgeon.surgeon$dispatch("-1212874498", new Object[]{this});
        } else {
            b(this.f14629g);
        }
    }
}
