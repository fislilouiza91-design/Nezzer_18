package tw;

import android.view.View;
import android.view.ViewTreeObserver;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import o40.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements ViewTreeObserver.OnGlobalLayoutListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ d a;
    public final /* synthetic */ View b;
    public final /* synthetic */ zv.b c;
    public final /* synthetic */ String d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ String f;

    public c(d dVar, View view, zv.b bVar, String str, boolean z, String str2) {
        this.a = dVar;
        this.b = view;
        this.c = bVar;
        this.d = str;
        this.e = z;
        this.f = str2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-950735926")) {
            iSurgeon.surgeon$dispatch("-950735926", new Object[]{this});
            return;
        }
        this.a.a = true;
        ViewTreeObserver viewTreeObserver = this.b.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.removeOnGlobalLayoutListener(this);
        }
        zv.b bVar = this.c;
        boolean z = bVar != null && bVar.V0();
        j jVar = j.a;
        boolean z2 = this.e;
        boolean z3 = z || z2;
        String str = this.f;
        String str2 = this.d;
        jVar.J1(str2, str, z3);
        if (z2) {
            jVar.r2(str2);
        }
    }
}
