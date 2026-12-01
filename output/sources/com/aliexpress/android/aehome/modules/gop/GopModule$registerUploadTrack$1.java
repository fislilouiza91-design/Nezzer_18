package com.aliexpress.android.aehome.modules.gop;

import android.app.Activity;
import android.taobao.windvane.webview.h;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.module.navigation.a;
import cw.b;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.h0;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/aliexpress/android/aehome/modules/gop/GopModule$registerUploadTrack$1", "Lcom/aliexpress/module/navigation/a;", "ae-home-harness_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class GopModule$registerUploadTrack$1 extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1320013974")) {
            iSurgeon.surgeon$dispatch("1320013974", new Object[0]);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            HashMap<String, JSONObject> mapA = qb0.a.f66370a.a();
            if (mapA != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(h0.a(mapA.size()));
                for (Object obj : mapA.entrySet()) {
                    Object key = ((Map.Entry) obj).getKey();
                    Map.Entry entry = (Map.Entry) obj;
                    linkedHashMap.put(key, jSONObject.put((String) entry.getKey(), entry.getValue()));
                }
            }
            AEApp aEApp = com.aidc.immortal.a.f8351a;
            i.e(aEApp, "getContext()");
            String jSONString = jSONObject.toJSONString();
            i.e(jSONString, "data.toJSONString()");
            Result.m197constructorimpl(b.a(aEApp, jSONString));
        } catch (Throwable th2) {
            Result.m197constructorimpl(g.a(th2));
        }
    }

    @Override // com.aliexpress.module.navigation.a
    public final void run(@Nullable h hVar, @Nullable Activity activity, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1508307925")) {
            iSurgeon.surgeon$dispatch("1508307925", new Object[]{this, hVar, activity, str});
        } else if (activity != null) {
            hh0.a.f55006d.a().f11428a.execute(new cw.a());
        }
    }
}
