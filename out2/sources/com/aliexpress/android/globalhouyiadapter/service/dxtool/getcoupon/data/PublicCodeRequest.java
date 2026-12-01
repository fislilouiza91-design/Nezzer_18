package com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.data;

import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.AsacHolder;
import com.aliexpress.service.utils.x;
import ec.g;
import java.util.Map;
import va0.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PublicCodeRequest extends a<PublicCodeResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private g headers;

    public PublicCodeRequest(String str, String str2, String str3, String str4) {
        super(str, str2, str3, str4);
        this.headers = null;
    }

    public boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1080810045")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1080810045", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public g getExtraHeaders() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1669636004")) {
            return (g) iSurgeon.surgeon$dispatch("-1669636004", new Object[]{this});
        }
        g gVar = this.headers;
        return gVar != null ? gVar : super/*com.alibaba.aliexpress.gundam.ocean.netscene.e*/.getExtraHeaders();
    }

    public boolean isNeedAddMteeHeader() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "74464793")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("74464793", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1953088757")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1953088757", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public void putRequests(Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1607602226")) {
            iSurgeon.surgeon$dispatch("-1607602226", new Object[]{this, map});
            return;
        }
        if (map == null || map.isEmpty()) {
            return;
        }
        String string = map.get("bizExtension") == null ? null : map.get("bizExtension").toString();
        if (x.f(string)) {
            String string2 = JSON.parseObject(string).getString(AsacHolder.ASAC);
            if (x.f(string2)) {
                g.a aVar = new g.a();
                aVar.a(AsacHolder.ASAC, string2);
                this.headers = aVar.c();
                putRequest(AsacHolder.ASAC, string2);
            }
        }
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (entry.getKey() != null) {
                putRequest(entry.getKey(), entry.getValue() == null ? "null" : entry.getValue().toString());
            }
        }
    }
}
