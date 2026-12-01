package com.aliexpress.android.aehome.page;

import android.view.View;
import com.alibaba.fastjson.JSONObject;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class f {
    public static int a(View view, String str, float f12) {
        kotlin.jvm.internal.i.e(view, str);
        return com.aliexpress.service.utils.a.a(view.getContext(), f12);
    }

    public static JSONObject b(JSONObject jSONObject, JSONObject jSONObject2, String str) {
        jSONObject.put(str, (Object) jSONObject2);
        return new JSONObject();
    }

    public static Map c(HashMap map) {
        return Collections.unmodifiableMap(new HashMap(map));
    }
}
