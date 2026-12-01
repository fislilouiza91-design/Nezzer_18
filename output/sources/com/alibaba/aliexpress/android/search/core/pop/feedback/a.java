package com.alibaba.aliexpress.android.search.core.pop.feedback;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Iterator;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f9227a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final JSONObject f9228b = new JSONObject();

    public final void a(@Nullable JSONObject jSONObject, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2074833888")) {
            iSurgeon.surgeon$dispatch("2074833888", new Object[]{this, str, jSONObject});
        } else {
            if (str == null || jSONObject == null) {
                return;
            }
            f9228b.put(str, (Object) jSONObject);
        }
    }

    @Nullable
    public final JSONObject b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2109679173")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-2109679173", new Object[]{this});
        }
        return null;
    }

    @NotNull
    public final JSONArray c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "916501366")) {
            return (JSONArray) iSurgeon.surgeon$dispatch("916501366", new Object[]{this});
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<Map.Entry<String, Object>> it = f9228b.entrySet().iterator();
        while (it.hasNext()) {
            jSONArray.add(it.next().getValue());
        }
        return jSONArray;
    }

    public final long d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-314145425")) {
            return ((Long) iSurgeon.surgeon$dispatch("-314145425", new Object[]{this})).longValue();
        }
        return 0L;
    }

    @Nullable
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-208527701")) {
            return (String) iSurgeon.surgeon$dispatch("-208527701", new Object[]{this});
        }
        return null;
    }

    public final void f(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2040076373")) {
            iSurgeon.surgeon$dispatch("-2040076373", new Object[]{this, str});
        } else {
            if (str == null) {
                return;
            }
            f9228b.remove(str);
        }
    }
}
