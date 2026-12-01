package com.alibaba.android.prefetchx.core.data;

import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f9181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f9182b;

    public d(c cVar, String str) {
        this.f9182b = cVar;
        this.f9181a = str;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        String str;
        String str2 = this.f9181a;
        c cVar = this.f9182b;
        cVar.getClass();
        try {
            g gVar = cVar.f9165c;
            str = gVar != null ? (String) gVar.f9191a.get(str2) : CodeInputView.EMPTY_TEXT;
        } catch (Exception e10) {
            uh.a.c(new Throwable[0]);
            if (uh.d.b()) {
                e10.printStackTrace();
            }
            uh.b.a("-30002", e10.getMessage(), new Object[0]);
        }
        if (str != null) {
            JSONObject jSONObject = (JSONObject) JSON.parse(str);
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            jSONObject.put(AHEScrollableLayout.MSG_PROPERTY_status, (Object) (-1));
            jSONObject.put("t", (Object) String.valueOf(System.currentTimeMillis()));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("info", (Object) "error in parse prefetch");
            jSONObject2.put("network", (Object) CodeInputView.EMPTY_TEXT);
            jSONObject.put("errorExt", (Object) jSONObject2);
            cVar.a(str2, JSON.toJSONString(jSONObject));
        }
    }
}
