package bs;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.error.ADCError;
import com.aliexpress.adc.utils.d;
import com.aliexpress.adc.utils.m;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nPreRenderInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreRenderInfo.kt\ncom/aliexpress/adc/webview/base/prerender/PreRenderInfo\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,103:1\n1855#2,2:104\n*S KotlinDebug\n*F\n+ 1 PreRenderInfo.kt\ncom/aliexpress/adc/webview/base/prerender/PreRenderInfo\n*L\n70#1:104,2\n*E\n"})
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final JSONObject a = new JSONObject();

    @NotNull
    public final ArrayList<ADCError> b = new ArrayList<>();

    @NotNull
    public final ArrayList<String> c = new ArrayList<>();

    public final void a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-32592247")) {
            iSurgeon.surgeon$dispatch("-32592247", new Object[]{this, str});
            return;
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                ArrayList<String> arrayList = this.c;
                if (arrayList.size() >= 4) {
                    return;
                }
                if (str.length() > 80) {
                    String strSubstring = str.substring(0, 80);
                    i.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring);
                } else {
                    arrayList.add(str);
                }
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final void b(@NotNull ADCError aDCError) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-307533874")) {
            iSurgeon.surgeon$dispatch("-307533874", new Object[]{this, aDCError});
            return;
        }
        try {
            Result.constructor-impl(Boolean.valueOf(this.b.add(aDCError)));
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final void c(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1962215202")) {
            iSurgeon.surgeon$dispatch("-1962215202", new Object[]{this, str, str2});
            return;
        }
        i.f(str2, "value");
        try {
            this.a.put(str, str2);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    @NotNull
    public final HashMap<String, String> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-427248466")) {
            return (HashMap) iSurgeon.surgeon$dispatch("-427248466", new Object[]{this});
        }
        HashMap<String, String> map = new HashMap<>();
        JSONObject jSONObject = this.a;
        try {
            if (jSONObject.size() > 0) {
                Set<String> setKeySet = jSONObject.keySet();
                i.e(setKeySet, "preRenderInfos.keys");
                for (String str : setKeySet) {
                    i.e(str, "it");
                    String string = jSONObject.getString(str);
                    if (string == null) {
                        string = InitSecurityBridge.BLANK_STRING;
                    }
                    map.put(str, string);
                }
            }
            ArrayList<ADCError> arrayList = this.b;
            if (arrayList.size() > 0) {
                StringBuilder sb = new StringBuilder();
                for (ADCError aDCError : arrayList) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", aDCError.code);
                    String str2 = aDCError.message;
                    if (str2 == null) {
                        str2 = InitSecurityBridge.BLANK_STRING;
                    }
                    jSONObject2.put("message", str2);
                    jSONObject2.put("subCode", Integer.valueOf(aDCError.subCode));
                    sb.append(jSONObject2.toJSONString());
                }
                String string2 = sb.toString();
                i.e(string2, "errorInfo.toString()");
                map.put("errorList", string2);
            }
            ArrayList<String> arrayList2 = this.c;
            if (arrayList2.size() > 0) {
                StringBuilder sb2 = new StringBuilder();
                Iterator<String> it = arrayList2.iterator();
                while (it.hasNext()) {
                    sb2.append(it.next());
                }
                String string3 = sb2.toString();
                i.e(string3, "errorInfo.toString()");
                map.put("errorLogList", string3);
            }
            m mVar = m.a;
            map.put("deviceLevel", String.valueOf(mVar.a()));
            map.put("deviceScore", String.valueOf(mVar.b()));
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
        d.c("PreRenderInfo", "prerender args = " + map);
        return map;
    }
}
