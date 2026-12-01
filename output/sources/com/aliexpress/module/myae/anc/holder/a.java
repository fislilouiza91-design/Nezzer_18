package com.aliexpress.module.myae.anc.holder;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C0277a f32519a = new C0277a();

    /* JADX INFO: renamed from: com.aliexpress.module.myae.anc.holder.a$a, reason: collision with other inner class name */
    public static final class C0277a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1856138564") ? (String) iSurgeon.surgeon$dispatch("-1856138564", new Object[]{this}) : "myae.main.topbar";
        }
    }
}
