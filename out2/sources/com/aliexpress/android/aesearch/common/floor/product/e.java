package com.aliexpress.android.aesearch.common.floor.product;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a b = new a();

    @Nullable
    public static volatile e c;

    @NotNull
    public final ConcurrentHashMap<String, String> a = new ConcurrentHashMap<>();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final e a() {
            e eVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1272159823")) {
                return (e) iSurgeon.surgeon$dispatch("-1272159823", new Object[]{this});
            }
            e eVar2 = e.c;
            if (eVar2 != null) {
                return eVar2;
            }
            synchronized (this) {
                eVar = e.c;
                if (eVar == null) {
                    eVar = new e();
                    e.c = eVar;
                }
            }
            return eVar;
        }
    }

    @NotNull
    public final JSONObject a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1771098952")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-1771098952", new Object[]{this});
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, String> entry : this.a.entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        return jSONObject;
    }

    public final void b(@NotNull String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-104648812")) {
            iSurgeon.surgeon$dispatch("-104648812", new Object[]{this, str, Boolean.valueOf(z)});
        } else {
            this.a.put(str, z ? "true" : "false");
        }
    }
}
