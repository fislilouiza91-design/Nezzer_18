package com.aliexpress.android.order.ui.toolbar;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {InitSecurityBridge.BLANK_STRING, "it", "Lkotlin/l;", "invoke", "(Ljava/lang/String;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class OrderListToolbarManager$bindFilterClick$1 extends Lambda implements l<String, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final OrderListToolbarManager$bindFilterClick$1 INSTANCE = new OrderListToolbarManager$bindFilterClick$1();

    public OrderListToolbarManager$bindFilterClick$1() {
        super(1);
    }

    public final void invoke(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "385836443")) {
            iSurgeon.surgeon$dispatch("385836443", new Object[]{this, str});
        } else {
            i.f(str, "it");
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return kotlin.l.a;
    }
}
