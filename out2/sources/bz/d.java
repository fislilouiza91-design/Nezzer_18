package bz;

import android.content.Context;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopicker.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final e a;

    @Nullable
    public final e b;

    public d(@NotNull String str) {
        kotlin.jvm.internal.i.f(str, "bizType");
        int length = str.length();
        e.a aVar = e.b;
        xy.a aVar2 = xy.a.a;
        e eVarB = null;
        this.a = (length <= 0 || !aVar2.a()) ? null : aVar.a(str);
        if (str.length() > 0 && aVar2.a()) {
            eVarB = aVar.b(str);
        }
        this.b = eVarB;
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "853857739")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("853857739", new Object[]{this})).booleanValue();
        }
        return this.a != null;
    }

    @Nullable
    public final JSONObject b(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1111412889")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-1111412889", new Object[]{this, context});
        }
        kotlin.jvm.internal.i.f(context, "context");
        e eVar = this.a;
        if (eVar == null) {
            return null;
        }
        try {
            String strB = eVar.b(context);
            if (strB != null) {
                return JSON.parseObject(strB);
            }
            return null;
        } catch (Exception e) {
            if (!ky.b.a.b()) {
                return null;
            }
            StringBuilder sb = new StringBuilder();
            System.out.println((Object) m.a(e, com.aliexpress.android.aesearch.category.module.categorynav.d.a("RcmdCacheRepository", ": ", "readTabCache failed: ", sb), sb));
            return null;
        }
    }

    @Nullable
    public final JSONObject c(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "136987722")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("136987722", new Object[]{this, context});
        }
        kotlin.jvm.internal.i.f(context, "context");
        e eVar = this.b;
        if (eVar == null) {
            return null;
        }
        try {
            String strB = eVar.b(context);
            if (strB != null) {
                return JSON.parseObject(strB);
            }
            return null;
        } catch (Exception e) {
            if (!ky.b.a.b()) {
                return null;
            }
            StringBuilder sb = new StringBuilder();
            System.out.println((Object) m.a(e, com.aliexpress.android.aesearch.category.module.categorynav.d.a("RcmdCacheRepository", ": ", "readWaterfallCache failed: ", sb), sb));
            return null;
        }
    }

    public final void d(@NotNull Context context, @NotNull JSONArray jSONArray) {
        e eVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1022892807")) {
            iSurgeon.surgeon$dispatch("-1022892807", new Object[]{this, context, jSONArray});
            return;
        }
        kotlin.jvm.internal.i.f(context, "context");
        kotlin.jvm.internal.i.f(jSONArray, "componentsJson");
        e eVar2 = this.a;
        if (eVar2 == null || (eVar = this.b) == null) {
            return;
        }
        try {
            int size = jSONArray.size();
            for (int i = 0; i < size; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                if (jSONObject != null) {
                    String string = jSONObject.getString("compName");
                    if (kotlin.jvm.internal.i.a(string, "more_to_love_tab")) {
                        eVar2.c(context, jSONObject);
                    } else if (kotlin.jvm.internal.i.a(string, "more_to_love_product_list")) {
                        eVar.c(context, jSONObject);
                    }
                }
            }
        } catch (Exception e) {
            if (ky.b.a.b()) {
                StringBuilder sb = new StringBuilder();
                System.out.println((Object) m.a(e, com.aliexpress.android.aesearch.category.module.categorynav.d.a("RcmdCacheRepository", ": ", "writeComponentsCache failed: ", sb), sb));
            }
        }
    }
}
