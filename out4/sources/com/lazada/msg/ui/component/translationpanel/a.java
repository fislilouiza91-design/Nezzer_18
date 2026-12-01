package com.lazada.msg.ui.component.translationpanel;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.network.IResultListener;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements IResultListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ ro1.c a;

    public a(ro1.c cVar) {
        this.a = cVar;
    }

    public final void onResult(int i, Map<String, Object> map) {
        JSONObject object;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1913707162")) {
            iSurgeon.surgeon$dispatch("-1913707162", new Object[]{this, Integer.valueOf(i), map});
            return;
        }
        ro1.c cVar = this.a;
        if (200 != i) {
            cVar.b();
            return;
        }
        if (map == null || map.isEmpty() || (object = JSON.parseObject((String) map.get("responseData"))) == null) {
            return;
        }
        JSONObject jSONObject = object.getJSONObject("data");
        String string = jSONObject.getString("translationAgreement");
        String string2 = jSONObject.getString("accessibleToTranslate");
        if (!km1.a.b().e() && !TextUtils.equals(string2, "true")) {
            cVar.a(1);
            return;
        }
        if (TextUtils.equals("Y", string) || TextUtils.equals(qo1.b.f, string)) {
            cVar.c();
        } else if (TextUtils.equals("N", string) || TextUtils.equals(qo1.b.g, string)) {
            cVar.a(2);
        } else {
            cVar.d();
        }
    }
}
