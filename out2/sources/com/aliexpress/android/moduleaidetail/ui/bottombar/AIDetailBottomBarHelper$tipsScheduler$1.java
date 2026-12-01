package com.aliexpress.android.moduleaidetail.ui.bottombar;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", InitSecurityBridge.BLANK_STRING, "invoke", "()Ljava/lang/Long;"}, k = 3, mv = {1, 7, 1}, xi = 48)
public final class AIDetailBottomBarHelper$tipsScheduler$1 extends Lambda implements kv1.a<Long> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final AIDetailBottomBarHelper$tipsScheduler$1 INSTANCE = new AIDetailBottomBarHelper$tipsScheduler$1();

    public AIDetailBottomBarHelper$tipsScheduler$1() {
        super(0);
    }

    @NotNull
    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final Long m710invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1580565613") ? (Long) iSurgeon.surgeon$dispatch("1580565613", new Object[]{this}) : Long.valueOf(com.aliexpress.android.moduleaisku.util.z.a.S());
    }
}
