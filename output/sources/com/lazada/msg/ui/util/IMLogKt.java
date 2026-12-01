package com.lazada.msg.ui.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.Env;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class IMLogKt {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final kotlin.e f48179a = kotlin.f.b(new kv1.a<Boolean>() { // from class: com.lazada.msg.ui.util.IMLogKt$DEBUG$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kv1.a
        @NotNull
        public final Boolean invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1945504470") ? (Boolean) iSurgeon.surgeon$dispatch("-1945504470", new Object[]{this}) : Boolean.valueOf(Env.isDebug());
        }
    });

    public static final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1311016215") ? ((Boolean) iSurgeon.surgeon$dispatch("-1311016215", new Object[0])).booleanValue() : ((Boolean) f48179a.getValue()).booleanValue();
    }
}
