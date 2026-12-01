package com.aliexpress.adc.manifest.provider;

import android.net.Uri;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.j;
import kotlin.collections.q;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final eq.b a = new eq.b("adc_manifest", q.b("manifest_url_biz_custom"), null);

    @Override // com.aliexpress.adc.manifest.provider.b
    public final boolean a(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1663162608")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1663162608", new Object[]{this, uri})).booleanValue();
        }
        i.f(uri, "uri");
        JSONObject jSONObjectC = this.a.c("manifest_url_biz_custom");
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zBooleanValue = InstrumentAPI.support(iSurgeon2, "517559755") ? ((Boolean) iSurgeon2.surgeon$dispatch("517559755", new Object[]{this, uri, jSONObjectC})).booleanValue() : b.a.a(this, uri, jSONObjectC);
        com.aliexpress.adc.utils.d.w("hasPageHtml:: " + zBooleanValue);
        return zBooleanValue;
    }

    @Override // com.aliexpress.adc.manifest.provider.b
    @Nullable
    public final nq.a b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1362839954")) {
            return (nq.a) iSurgeon.surgeon$dispatch("1362839954", new Object[]{this});
        }
        return null;
    }

    @Override // com.aliexpress.adc.manifest.provider.b
    @Nullable
    public final JSONObject c(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "377118594")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("377118594", new Object[]{this, str});
        }
        i.f(str, "key");
        JSONObject jSONObjectC = this.a.c("manifest_url_biz_custom");
        Object obj = jSONObjectC != null ? jSONObjectC.get(str) : null;
        JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
        if (j.a.f()) {
            com.aliexpress.adc.utils.d.w("BizCustomManifestProvider getManifestByKey, key = " + str + ", result = " + jSONObject);
        }
        return jSONObject;
    }

    @Override // com.aliexpress.adc.manifest.provider.b
    public final void init() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1235233611")) {
            iSurgeon.surgeon$dispatch("1235233611", new Object[]{this});
        } else {
            b.a.c(this);
            this.a.d();
        }
    }
}
