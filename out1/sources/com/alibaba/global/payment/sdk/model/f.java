package com.alibaba.global.payment.sdk.model;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public static final String a(@NotNull IDMComponent iDMComponent) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "518055731")) {
            return (String) iSurgeon.surgeon$dispatch("518055731", new Object[]{iDMComponent});
        }
        i.f(iDMComponent, "<this>");
        JSONObject fields = iDMComponent.getFields();
        if (fields != null && (string = fields.getString("positionTxt")) != null) {
            return string;
        }
        JSONObject fields2 = iDMComponent.getFields();
        if (fields2 != null) {
            return fields2.getString("position");
        }
        return null;
    }
}
