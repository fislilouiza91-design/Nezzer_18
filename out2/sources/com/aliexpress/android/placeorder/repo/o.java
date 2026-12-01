package com.aliexpress.android.placeorder.repo;

import android.content.Context;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Context a;

    @Nullable
    public JSONObject b;

    public o(@NotNull Context context) {
        this.a = context;
    }

    @Nullable
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1529622402")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1529622402", new Object[]{this});
        }
        JSONObject jSONObject = this.b;
        if (jSONObject == null) {
            return null;
        }
        jSONObject.remove("pickupInfo");
        return jSONObject;
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-540945722")) {
            iSurgeon.surgeon$dispatch("-540945722", new Object[]{this});
            return;
        }
        if (this.b == null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            String string = InstrumentAPI.support(iSurgeon2, "105066943") ? (String) iSurgeon2.surgeon$dispatch("105066943", new Object[]{this}) : this.a.getSharedPreferences("po_address", 0).getString("local_po_address", InitSecurityBridge.BLANK_STRING);
            if (string == null || string.length() == 0) {
                return;
            }
            this.b = JSON.parseObject(string);
        }
    }
}
