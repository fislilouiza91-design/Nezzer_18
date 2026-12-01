package com.aliexpress.android.aeaicart.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {InitSecurityBridge.BLANK_STRING, "it", "Lkotlin/l;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class CartCoreService$refreshSearchScene$2 extends Lambda implements kv1.l<Throwable, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final CartCoreService$refreshSearchScene$2 INSTANCE = new CartCoreService$refreshSearchScene$2();

    public CartCoreService$refreshSearchScene$2() {
        super(1);
    }

    public final void invoke(@NotNull Throwable th) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1096985927")) {
            iSurgeon.surgeon$dispatch("-1096985927", new Object[]{this, th});
        } else {
            kotlin.jvm.internal.i.f(th, "it");
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return kotlin.l.a;
    }
}
