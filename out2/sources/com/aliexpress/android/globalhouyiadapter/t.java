package com.aliexpress.android.globalhouyiadapter;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class t {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a {
        public static final t a = new t();
    }

    public static t d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "260912680") ? (t) iSurgeon.surgeon$dispatch("260912680", new Object[0]) : a.a;
    }

    public final void a(com.aliexpress.android.globalhouyi.layermanager.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "121102444")) {
            iSurgeon.surgeon$dispatch("121102444", new Object[]{this, dVar});
        }
    }

    public final String b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1767404926")) {
            return (String) iSurgeon.surgeon$dispatch("1767404926", new Object[]{this, str});
        }
        if ("layer_manager_config".equals(str)) {
            return ManifestProperty.FetchType.DEFAULT;
        }
        if (ManifestProperty.FetchType.DEFAULT.equals(str)) {
            return "{\"level5\":{\"level\":5,\"enqueue\":true},\"level4\":{\"level\":4,\"enqueue\":true},\"level3\":{\"level\":3,\"enqueue\":true},\"level2\":{\"level\":2,\"enqueue\":true},\"level1\":{\"level\":1,\"enqueue\":true}}";
        }
        return null;
    }

    public final void c(com.aliexpress.android.globalhouyi.layermanager.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2094080950")) {
            iSurgeon.surgeon$dispatch("2094080950", new Object[]{this, dVar});
        }
    }
}
