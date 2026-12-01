package com.aliexpress.adc.utils;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.ta.utdid2.device.UTDevice;
import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Result;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nPerfLogFileUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PerfLogFileUtil.kt\ncom/aliexpress/adc/utils/PerfLogFileUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,68:1\n1#2:69\n*E\n"})
public final class r {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmStatic
    public static final void a(@NotNull JSONObject jSONObject, @NotNull JSONObject jSONObject2) {
        Object obj;
        String utdid;
        Object obj2;
        Object obj3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1388253202")) {
            iSurgeon.surgeon$dispatch("1388253202", new Object[]{jSONObject, jSONObject2});
            return;
        }
        kotlin.jvm.internal.i.f(jSONObject, "performanceData");
        kotlin.jvm.internal.i.f(jSONObject2, "whiteInfo");
        try {
            File externalFilesDir = com.aidc.immortal.a.a.getExternalFilesDir("adcPerformance");
            if (externalFilesDir.exists()) {
                kotlin.io.d.a(externalFilesDir);
            }
            externalFilesDir.mkdirs();
            d.z("writePerfLogToFile + " + jSONObject.toJSONString());
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("isWhiteByJS", jSONObject2.get("isWhiteByJS"));
            jSONObject3.put("vcScore", jSONObject2.get("vcScore"));
            jSONObject3.put("stayTime", jSONObject2.get("stayTime"));
            jSONObject3.put("renderType", jSONObject.get("renderType"));
            jSONObject3.put("tti", jSONObject.get("adcTTI"));
            Object obj4 = jSONObject.get("pageId");
            if (obj4 == null) {
                obj4 = jSONObject.get("whPid");
            }
            jSONObject3.put("pageId", obj4);
            jSONObject3.put("isWhite", jSONObject2.get("isWhiteBySnapShot"));
            try {
                utdid = UTDevice.getUtdid(com.aidc.immortal.a.a);
            } catch (Exception unused) {
                utdid = null;
            }
            jSONObject3.put("deviceId", utdid);
            m mVar = m.a;
            jSONObject3.put("deviceLevel", Integer.valueOf(mVar.a()));
            jSONObject3.put("deviceScore", Integer.valueOf(mVar.b()));
            jSONObject3.put("traceId", jSONObject.get("traceId"));
            try {
                Object obj5 = jSONObject.get("pageEnterMem");
                String str = obj5 instanceof String ? (String) obj5 : null;
                obj2 = Result.constructor-impl(str != null ? Float.valueOf(Float.parseFloat(str)) : null);
            } catch (Throwable th) {
                obj2 = Result.constructor-impl(kotlin.g.a(th));
            }
            if (Result.isFailure-impl(obj2)) {
                obj2 = null;
            }
            jSONObject3.put("pageEnterMem", obj2);
            jSONObject3.put("pageExitMem", Float.valueOf(dh0.t.a(com.aidc.immortal.a.a) / 1024.0f));
            jSONObject3.put("totalMem", Float.valueOf(dh0.t.b(com.aidc.immortal.a.a) / 1024.0f));
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddhhmmss", Locale.ENGLISH);
            StringBuilder sb = new StringBuilder();
            String str2 = obj4 instanceof String ? (String) obj4 : null;
            sb.append(str2 != null ? kotlin.text.t.p(str2, "/", "_") : null);
            sb.append('_');
            sb.append(simpleDateFormat.format(new Date()));
            File file = new File(externalFilesDir, sb.toString());
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    String jSONString = jSONObject3.toJSONString();
                    kotlin.jvm.internal.i.e(jSONString, "result.toJSONString()");
                    byte[] bytes = jSONString.getBytes(kotlin.text.d.b);
                    kotlin.jvm.internal.i.e(bytes, "this as java.lang.String).getBytes(charset)");
                    fileOutputStream.write(bytes);
                    fileOutputStream.flush();
                    kotlin.l lVar = kotlin.l.a;
                    fileOutputStream.close();
                    d.z("writePerfLogToFile success + " + file.getAbsolutePath());
                    obj3 = Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        kotlin.io.b.a(fileOutputStream, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                obj3 = Result.constructor-impl(kotlin.g.a(th4));
            }
            Throwable th5 = Result.exceptionOrNull-impl(obj3);
            if (th5 != null) {
                d.z("writePerfLogToFile error + " + th5.getMessage());
            }
            obj = Result.constructor-impl(Result.box-impl(obj3));
        } catch (Throwable th6) {
            obj = Result.constructor-impl(kotlin.g.a(th6));
        }
        Throwable th7 = Result.exceptionOrNull-impl(obj);
        if (th7 != null) {
            d.z("writePerfLogToFile error1 + " + th7.getMessage());
        }
    }
}
