package com.alibaba.aliexpress.android.search.core.refine;

import androidx.annotation.WorkerThread;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap<String, String> f7162a = new LinkedHashMap<>();

    @WorkerThread
    public final void a(@Nullable JSONObject jSONObject, @Nullable LinkedHashMap linkedHashMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "49456566")) {
            iSurgeon.surgeon$dispatch("49456566", new Object[]{this, linkedHashMap, jSONObject});
            return;
        }
        if (linkedHashMap == null || jSONObject == null) {
            return;
        }
        LinkedHashMap<String, String> linkedHashMap2 = this.f7162a;
        try {
            linkedHashMap2.clear();
            String strB = bn.a.b(JSON.toJSONString(linkedHashMap));
            String jSONString = jSONObject.toJSONString();
            i.e(jSONString, "filterContent.toJSONString()");
            linkedHashMap2.put(strB, jSONString);
            Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    @WorkerThread
    @Nullable
    public final JSONObject b(@Nullable LinkedHashMap linkedHashMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "777248622")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("777248622", new Object[]{this, linkedHashMap});
        }
        if (linkedHashMap != null) {
            try {
                String strB = bn.a.b(JSON.toJSONString(linkedHashMap));
                LinkedHashMap<String, String> linkedHashMap2 = this.f7162a;
                if (linkedHashMap2.containsKey(strB)) {
                    return JSON.parseObject(linkedHashMap2.get(strB));
                }
                Result.constructor-impl(l.a);
                return null;
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
            }
        }
        return null;
    }
}
