package com.aliexpress.android.aesearch.category.module.content.floor.lv3;

import android.content.Context;
import android.os.Bundle;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.service.nav.Nav;
import com.ut.mini.UTAnalytics;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Context a;

    public h(@NotNull Context context) {
        this.a = context;
    }

    public final void a(@NotNull String str, @NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "283464405")) {
            iSurgeon.surgeon$dispatch("283464405", new Object[]{this, str, map});
            return;
        }
        i.f(str, DialogData.ActionBtn.ACTION_URL);
        i.f(map, "utParams");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1581741078")) {
            iSurgeon2.surgeon$dispatch("-1581741078", new Object[]{this, map});
        } else if (!map.isEmpty()) {
            try {
                UTAnalytics.getInstance().getDefaultTracker().updateNextPageUtparam(JSON.toJSONString(map));
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
        try {
            Result.constructor-impl(Boolean.valueOf(Nav.d(this.a).z(str)));
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    public final void b(@NotNull LinkedHashMap linkedHashMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1367320217")) {
            iSurgeon.surgeon$dispatch("1367320217", new Object[]{this, linkedHashMap});
            return;
        }
        try {
            Bundle bundle = new Bundle();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                bundle.putString((String) entry.getKey(), (String) entry.getValue());
            }
            Result.constructor-impl(Boolean.valueOf(Nav.d(this.a).C(bundle).z("https://m.aliexpress.com/category/viewMore.html")));
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }
}
