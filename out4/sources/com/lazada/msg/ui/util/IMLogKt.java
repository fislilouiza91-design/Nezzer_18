package com.lazada.msg.ui.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.Env;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class IMLogKt {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final kotlin.e a = kotlin.f.b(new kv1.a<Boolean>() { // from class: com.lazada.msg.ui.util.IMLogKt$DEBUG$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Boolean m105invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1945504470") ? (Boolean) iSurgeon.surgeon$dispatch("-1945504470", new Object[]{this}) : Boolean.valueOf(Env.isDebug());
        }
    });

    public static final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1311016215") ? ((Boolean) iSurgeon.surgeon$dispatch("-1311016215", new Object[0])).booleanValue() : ((Boolean) a.getValue()).booleanValue();
    }
}
