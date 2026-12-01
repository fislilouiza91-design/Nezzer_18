package com.alibaba.analytics.core.selfmonitor.exception;

import android.content.Context;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.analytics.core.model.Log;
import com.alibaba.appmonitor.event.EventType;
import com.alibaba.appmonitor.event.UTEvent;
import com.alibaba.appmonitor.pool.ReuseJSONArray;
import com.alibaba.appmonitor.pool.ReuseJSONObject;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import fh.c;
import gi.d;
import ii.a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import nh.b;
import ph.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class ExceptionEventBuilder {

    public enum ExceptionType {
        UT,
        AP,
        COMMON
    }

    public static void a(ExceptionType exceptionType, Throwable th2) {
        String str;
        try {
            a aVar = a.f14043b;
            UTEvent uTEvent = (UTEvent) aVar.c(UTEvent.class, new Object[0]);
            EventType eventType = EventType.ALARM;
            uTEvent.eventId = eventType.getEventId();
            HashMap map = new HashMap();
            map.put("meta", d.a());
            ReuseJSONArray reuseJSONArray = (ReuseJSONArray) aVar.c(ReuseJSONArray.class, new Object[0]);
            reuseJSONArray.add(b(exceptionType, th2));
            map.put(AHEScrollableLayout.MSG_PROPERTY_data, reuseJSONArray);
            uTEvent.args.put(eventType.getAggregateEventArgsKey(), JSON.toJSONString(map));
            uTEvent.arg1 = "APPMONITOR";
            if (ExceptionType.UT == exceptionType) {
                str = "ut-exception";
            } else {
                str = ExceptionType.COMMON == exceptionType ? "ut-common-exception" : "sdk-exception";
            }
            uTEvent.arg2 = str;
            b.f14890f.b(new Log(uTEvent.page, String.valueOf(uTEvent.eventId), uTEvent.arg1, uTEvent.arg2, uTEvent.arg3, uTEvent.args));
            aVar.b(uTEvent);
            aVar.b(reuseJSONArray);
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
    }

    public static JSONObject b(ExceptionType exceptionType, Throwable th2) throws IOException {
        JSONObject jSONObject = (JSONObject) a.f14043b.c(ReuseJSONObject.class, new Object[0]);
        Context context = c.E.f13359b;
        if (context != null) {
            jSONObject.put("pname", (Object) ph.a.a(context));
        }
        jSONObject.put("page", (Object) "APPMONITOR");
        jSONObject.put("monitorPoint", (Object) (ExceptionType.UT == exceptionType ? "ut-exception" : ExceptionType.COMMON == exceptionType ? "ut-common-exception" : "sdk-exception"));
        jSONObject.put("arg", (Object) th2.getClass().getSimpleName());
        jSONObject.put("successCount", (Object) 0);
        jSONObject.put("failCount", (Object) 1);
        ArrayList arrayList = new ArrayList();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(th2.getClass().getName());
        StackTraceElement[] stackTrace = th2.getStackTrace();
        if (stackTrace != null) {
            for (StackTraceElement stackTraceElement : stackTrace) {
                sb2.append(stackTraceElement.toString());
            }
        }
        String string = sb2.toString();
        if (m.d(string)) {
            string = th2.toString();
        }
        if (string != null) {
            JSONObject jSONObject2 = (JSONObject) a.f14043b.c(ReuseJSONObject.class, new Object[0]);
            jSONObject2.put("errorCode", (Object) string);
            jSONObject2.put("errorCount", (Object) 1);
            arrayList.add(jSONObject2);
        }
        jSONObject.put("errors", (Object) arrayList);
        return jSONObject;
    }
}
