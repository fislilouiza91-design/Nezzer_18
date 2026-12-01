package com.alibaba.global.payment.sdk.util;

import android.taobao.windvane.jsbridge.WVPluginManager;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class u {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final String a(@NotNull IDMComponent iDMComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1707610973")) {
            return (String) iSurgeon.surgeon$dispatch("-1707610973", new Object[]{iDMComponent});
        }
        kotlin.jvm.internal.i.f(iDMComponent, "<this>");
        JSONObject containerInfo = iDMComponent.getContainerInfo();
        String string = containerInfo != null ? containerInfo.getString(WVPluginManager.KEY_NAME) : null;
        if (string != null) {
            return string;
        }
        String tag = kotlin.jvm.internal.i.a(iDMComponent.getType(), "biz") ? iDMComponent.getTag() : iDMComponent.getType();
        kotlin.jvm.internal.i.e(tag, WVPluginManager.KEY_NAME);
        return tag;
    }
}
