package com.aliexpress.android.aeaicart.viewmodel.floor;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends com.aliexpress.android.aeaicart.viewmodel.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.android.aeaicart.viewmodel.a
    public final void Z0() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1097145487")) {
            iSurgeon.surgeon$dispatch("1097145487", new Object[]{this});
            return;
        }
        JSONObject fields = getData().getFields();
        if (fields == null) {
            return;
        }
        try {
            String string = fields.getString("height");
            obj = Result.constructor-impl(string != null ? Float.valueOf(Float.parseFloat(string)) : null);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Float f = (Float) (Result.isFailure-impl(obj) ? null : obj);
        float fFloatValue = f != null ? f.floatValue() : 8.0f;
        String string2 = fields.getString("bgColor");
        fields.put("paddingTop", Float.valueOf(fFloatValue));
        if (string2 == null || string2.length() == 0) {
            string2 = "#f5f5f5";
        }
        fields.put("backgroundColor", string2);
    }
}
