package nu0;

import android.view.View;
import android.widget.FrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class l implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f63383a;

    public l(FrameLayout frameLayout) {
        this.f63383a = frameLayout;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1496047926")) {
            iSurgeon.surgeon$dispatch("-1496047926", new Object[]{this, view});
            return;
        }
        FrameLayout container = this.f63383a;
        kotlin.jvm.internal.i.e(container, "container");
        container.setVisibility(8);
    }
}
