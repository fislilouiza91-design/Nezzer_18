package com.aliexpress.android.aesearch.common.floor.product;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f18793b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public static volatile e f18794c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ConcurrentHashMap<String, String> f18795a = new ConcurrentHashMap<>();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final e a() {
            e eVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1272159823")) {
                return (e) iSurgeon.surgeon$dispatch("-1272159823", new Object[]{this});
            }
            e eVar2 = e.f18794c;
            if (eVar2 != null) {
                return eVar2;
            }
            synchronized (this) {
                eVar = e.f18794c;
                if (eVar == null) {
                    eVar = new e();
                    e.f18794c = eVar;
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
        for (Map.Entry<String, String> entry : this.f18795a.entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        return jSONObject;
    }

    public final void b(@NotNull String str, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-104648812")) {
            iSurgeon.surgeon$dispatch("-104648812", new Object[]{this, str, Boolean.valueOf(z12)});
        } else {
            this.f18795a.put(str, z12 ? MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES : "false");
        }
    }
}
