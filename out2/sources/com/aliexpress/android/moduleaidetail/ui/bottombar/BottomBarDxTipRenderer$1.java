package com.aliexpress.android.moduleaidetail.ui.bottombar;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
public final /* synthetic */ class BottomBarDxTipRenderer$1 extends FunctionReferenceImpl implements kv1.l<com.ahe.android.hybridengine.x0, e60.b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final BottomBarDxTipRenderer$1 INSTANCE = new BottomBarDxTipRenderer$1();

    public BottomBarDxTipRenderer$1() {
        super(1, e60.b.class, "<init>", "<init>(Lcom/ahe/android/hybridengine/AHEngineRouter;)V", 0);
    }

    @NotNull
    public final e60.b invoke(@NotNull com.ahe.android.hybridengine.x0 x0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1182123087")) {
            return (e60.b) iSurgeon.surgeon$dispatch("1182123087", new Object[]{this, x0Var});
        }
        kotlin.jvm.internal.i.f(x0Var, "p0");
        return new e60.b(x0Var);
    }
}
