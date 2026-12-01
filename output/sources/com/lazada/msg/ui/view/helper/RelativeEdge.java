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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f48496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f48497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f48498c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f48499d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f48500e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f48501f;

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

    public final RelativeEdge b(int i12, @NonNull b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-213607309")) {
            return (RelativeEdge) iSurgeon.surgeon$dispatch("-213607309", new Object[]{this, null, bVar, Integer.valueOf(i12)});
        }
        if ((2 & i12) != 0) {
            this.f48499d = this.f48496a + bVar.f63595b;
        }
        if ((i12 & 8) != 0) {
            this.f48501f = this.f48497b + bVar.f63597d;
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
