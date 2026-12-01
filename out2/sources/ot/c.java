package ot;

import android.view.View;
import androidx.core.view.ViewCompat;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final View a;
    public int b;
    public int c;
    public int d;

    public c(View view) {
        this.a = view;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-633890100")) {
            iSurgeon.surgeon$dispatch("-633890100", new Object[]{this});
            return;
        }
        int i = this.d;
        View view = this.a;
        ViewCompat.j(i - (view.getTop() - this.b), view);
        ViewCompat.i(0 - (view.getLeft() - this.c), view);
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1143583671") ? ((Integer) iSurgeon.surgeon$dispatch("-1143583671", new Object[]{this})).intValue() : this.d;
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1910452944")) {
            iSurgeon.surgeon$dispatch("1910452944", new Object[]{this});
            return;
        }
        View view = this.a;
        this.b = view.getTop();
        this.c = view.getLeft();
    }

    public final boolean d(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-248033923")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-248033923", new Object[]{this, Integer.valueOf(i)})).booleanValue();
        }
        if (this.d == i) {
            return false;
        }
        this.d = i;
        a();
        return true;
    }
}
