package com.lazada.msg.ui.view.helper;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import o1.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class RelativeEdge {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Edge {
    }

    public final void a(@NonNull b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1261962817")) {
        } else {
            b(8, bVar);
        }
    }

    public final RelativeEdge b(int i, @NonNull b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-213607309")) {
            return (RelativeEdge) iSurgeon.surgeon$dispatch("-213607309", new Object[]{this, null, bVar, Integer.valueOf(i)});
        }
        if ((2 & i) != 0) {
            this.d = this.a + bVar.b;
        }
        if ((i & 8) != 0) {
            this.f = this.b + bVar.d;
        }
        return this;
    }

    public final void c(@NonNull b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "558847303")) {
        } else {
            b(2, bVar);
        }
    }
}
