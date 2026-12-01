package com.aliexpress.android.moduleaidetail.ui.bottombar;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", InitSecurityBridge.BLANK_STRING, "raw", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
public final class AIDetailBottomBarHelper$observePriceLink$1$action$1 extends Lambda implements kv1.l<String, String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final AIDetailBottomBarHelper$observePriceLink$1$action$1 INSTANCE = new AIDetailBottomBarHelper$observePriceLink$1$action$1();

    public AIDetailBottomBarHelper$observePriceLink$1$action$1() {
        super(1);
    }

    @Nullable
    public final String invoke(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1785481743")) {
            return (String) iSurgeon.surgeon$dispatch("-1785481743", new Object[]{this, str});
        }
        if (str != null) {
            return vh0.d.c.a(str);
        }
        return null;
    }
}
