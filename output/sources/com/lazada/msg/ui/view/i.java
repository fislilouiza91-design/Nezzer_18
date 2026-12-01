package com.lazada.msg.ui.view;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public h f48502a;

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1303192686")) {
            iSurgeon.surgeon$dispatch("-1303192686", new Object[]{this});
            return;
        }
        h hVar = this.f48502a;
        if (hVar != null) {
            hVar.b();
        }
        this.f48502a = null;
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1425569361")) {
            iSurgeon.surgeon$dispatch("1425569361", new Object[]{this});
        } else {
            this.f48502a = null;
        }
    }
}
