package com.aliexpress.android.aeaicart.service;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "<anonymous parameter 0>", "Lkotlin/l;", "invoke", "(Ljava/util/Map;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class AiCartServiceImpl$addToCartForIsland$1$3 extends Lambda implements l<Map<String, ? extends Object>, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final AiCartServiceImpl$addToCartForIsland$1$3 INSTANCE = new AiCartServiceImpl$addToCartForIsland$1$3();

    public AiCartServiceImpl$addToCartForIsland$1$3() {
        super(1);
    }

    public final void invoke(@NotNull Map<String, ? extends Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1883387163")) {
            iSurgeon.surgeon$dispatch("1883387163", new Object[]{this, map});
        } else {
            i.f(map, "<anonymous parameter 0>");
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Map<String, ? extends Object>) obj);
        return kotlin.l.a;
    }
}
