package com.aliexpress.anc.core.container.solution;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import ot.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class ViewOffsetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public c a;
    public int b;

    public ViewOffsetBehavior() {
        this.b = 0;
    }

    public final boolean A(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1527713191")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1527713191", new Object[]{this, Integer.valueOf(i)})).booleanValue();
        }
        c cVar = this.a;
        if (cVar != null) {
            return cVar.d(i);
        }
        this.b = i;
        return false;
    }

    public final boolean h(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-124546513")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-124546513", new Object[]{this, coordinatorLayout, v, Integer.valueOf(i)})).booleanValue();
        }
        z(coordinatorLayout, v, i);
        if (this.a == null) {
            this.a = new c(v);
        }
        this.a.c();
        this.a.a();
        int i2 = this.b;
        if (i2 != 0) {
            this.a.d(i2);
            this.b = 0;
        }
        return true;
    }

    public final int y() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-769221651")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-769221651", new Object[]{this})).intValue();
        }
        c cVar = this.a;
        if (cVar != null) {
            return cVar.b();
        }
        return 0;
    }

    public void z(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "796819530")) {
            iSurgeon.surgeon$dispatch("796819530", new Object[]{this, coordinatorLayout, v, Integer.valueOf(i)});
        } else {
            coordinatorLayout.onLayoutChild(v, i);
        }
    }

    public ViewOffsetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = 0;
    }
}
