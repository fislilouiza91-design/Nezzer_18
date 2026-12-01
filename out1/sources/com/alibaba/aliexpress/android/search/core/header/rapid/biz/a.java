package com.alibaba.aliexpress.android.search.core.header.rapid.biz;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.eventcenter.EventBean;
import java.util.Set;
import kotlin.Result;
import kotlin.collections.y;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements com.aliexpress.service.eventcenter.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public void onEventHandler(@Nullable EventBean eventBean) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "336632482")) {
            iSurgeon.surgeon$dispatch("336632482", new Object[]{this, eventBean});
            return;
        }
        if (eventBean != null) {
            try {
                obj = eventBean.object;
            } catch (Throwable th2) {
                Result.constructor-impl(g.a(th2));
                return;
            }
        } else {
            obj = null;
        }
        JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
        if (i.a(jSONObject != null ? jSONObject.getString("eventId") : null, "1000")) {
            JSONObject object = JSON.parseObject(eventBean.object.toString());
            Set<String> setKeySet = object.keySet();
            i.e(setKeySet, "obj.keys");
            object.getString((String) y.F(setKeySet));
            throw null;
        }
        Object obj2 = eventBean != null ? eventBean.object : null;
        JSONObject jSONObject2 = obj2 instanceof JSONObject ? (JSONObject) obj2 : null;
        if (i.a(jSONObject2 != null ? jSONObject2.getString("eventId") : null, "1001")) {
            throw null;
        }
        Result.constructor-impl(l.a);
    }
}
