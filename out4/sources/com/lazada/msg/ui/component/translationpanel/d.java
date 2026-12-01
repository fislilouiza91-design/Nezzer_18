package com.lazada.msg.ui.component.translationpanel;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.network.IResultListener;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements IResultListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ c.b a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;
    public final /* synthetic */ c d;

    public d(int i, c.b bVar, c cVar, String str) {
        this.d = cVar;
        this.a = bVar;
        this.b = i;
        this.c = str;
    }

    public final void onResult(int i, Map<String, Object> map) {
        JSONObject object;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "814455422")) {
            iSurgeon.surgeon$dispatch("814455422", new Object[]{this, Integer.valueOf(i), map});
            return;
        }
        if (200 == i) {
            this.a.onTranslateError(false);
            if (map != null && !map.isEmpty()) {
                String str = (String) map.get("responseData");
                if (!TextUtils.isEmpty(str) && (object = JSON.parseObject(str)) != null) {
                    String string = object.getString("translateText");
                    if (TextUtils.isEmpty(string) && (jSONObject = object.getJSONObject("result")) != null) {
                        string = jSONObject.getString("translateText");
                    }
                    if (this.b >= this.d.b) {
                        this.d.b = this.b;
                        this.a.onTranslation(this.c, string);
                    }
                }
            }
        } else {
            this.a.onTranslateError(true);
        }
        this.a.onEndLoadingView(this.c);
    }
}
