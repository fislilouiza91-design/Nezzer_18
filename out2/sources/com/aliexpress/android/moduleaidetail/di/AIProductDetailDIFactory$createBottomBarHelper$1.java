package com.aliexpress.android.moduleaidetail.di;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kv1.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
public final class AIProductDetailDIFactory$createBottomBarHelper$1 extends Lambda implements a<Map<String, String>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final AIProductDetailDIFactory$createBottomBarHelper$1 INSTANCE = new AIProductDetailDIFactory$createBottomBarHelper$1();

    public AIProductDetailDIFactory$createBottomBarHelper$1() {
        super(0);
    }

    @NotNull
    public final Map<String, String> invoke() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1011826595") ? (Map) iSurgeon.surgeon$dispatch("1011826595", new Object[]{this}) : new LinkedHashMap();
    }
}
