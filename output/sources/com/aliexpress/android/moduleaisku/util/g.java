package com.aliexpress.android.moduleaisku.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final g f23170a = new g();

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1457249943") ? ((Boolean) iSurgeon.surgeon$dispatch("-1457249943", new Object[]{this})).booleanValue() : true ^ a9.f.b("detail_choice_tab_v2", "closeProductDetail", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, "false");
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "868842877")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("868842877", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("detail_choice_2", "useLoadingForChoice2", "false");
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return false;
    }
}
