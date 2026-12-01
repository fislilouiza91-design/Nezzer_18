package as;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.api.PerformanceApi;
import com.aliexpress.adc.bridge.error.ADCError;
import com.aliexpress.adc.sdk.monitor.ErrorInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nWebMonitorInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebMonitorInfo.kt\ncom/aliexpress/adc/webview/base/WebMonitorInfo\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,103:1\n1855#2,2:104\n*S KotlinDebug\n*F\n+ 1 WebMonitorInfo.kt\ncom/aliexpress/adc/webview/base/WebMonitorInfo\n*L\n79#1:104,2\n*E\n"})
public final class m {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final k0.g a = new k0.g();

    @NotNull
    public final CopyOnWriteArrayList<String> b = new CopyOnWriteArrayList<>();

    @NotNull
    public final CopyOnWriteArrayList<ADCError> c = new CopyOnWriteArrayList<>();
    public int d;
    public int e;

    public static void c(m mVar, String str, String str2) {
        mVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "988004596")) {
            iSurgeon.surgeon$dispatch("988004596", new Object[]{mVar, str, str2, true});
            return;
        }
        kotlin.jvm.internal.i.f(str, "key");
        kotlin.jvm.internal.i.f(str2, "value");
        k0.g gVar = mVar.a;
        JSONObject jSONObject = gVar.a;
        kotlin.jvm.internal.i.e(jSONObject, "mPerformance.performanceInfo");
        if (jSONObject.containsKey(str)) {
            JSONObject jSONObject2 = gVar.a;
            kotlin.jvm.internal.i.e(jSONObject2, "mPerformance.performanceInfo");
            jSONObject2.put(str, str2);
        } else {
            JSONObject jSONObject3 = gVar.a;
            kotlin.jvm.internal.i.e(jSONObject3, "mPerformance.performanceInfo");
            jSONObject3.put(str, str2);
        }
    }

    public final void a(@Nullable List<String> list) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-277838513")) {
            iSurgeon.surgeon$dispatch("-277838513", new Object[]{this, list});
            return;
        }
        try {
            List<String> list2 = list;
            if (list2 != null && !list2.isEmpty()) {
                for (String str : list) {
                    if (str != null) {
                        CopyOnWriteArrayList<String> copyOnWriteArrayList = this.b;
                        if (!copyOnWriteArrayList.contains(str)) {
                            copyOnWriteArrayList.add(str);
                        }
                    }
                }
            }
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Result.exceptionOrNull-impl(obj);
    }

    public final void b(@NotNull ADCError aDCError) {
        ADCError next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "790969238")) {
            iSurgeon.surgeon$dispatch("790969238", new Object[]{this, aDCError});
            return;
        }
        kotlin.jvm.internal.i.f(aDCError, "adcError");
        CopyOnWriteArrayList<ADCError> copyOnWriteArrayList = this.c;
        try {
            Iterator<ADCError> it = copyOnWriteArrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                ADCError aDCError2 = next;
                if (kotlin.jvm.internal.i.a(aDCError2.code, aDCError.code) && aDCError2.subCode == aDCError.subCode && t.m(aDCError2.message, aDCError.message, false)) {
                    break;
                }
            }
            if (next == null) {
                if (copyOnWriteArrayList.size() < 10) {
                    copyOnWriteArrayList.add(aDCError);
                }
                Result.constructor-impl(kotlin.l.a);
            } else {
                com.aliexpress.adc.utils.d.z("error exist, code: " + aDCError.code + ", subCode: " + aDCError.subCode);
            }
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @NotNull
    public final CopyOnWriteArrayList<String> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1905539850") ? (CopyOnWriteArrayList) iSurgeon.surgeon$dispatch("-1905539850", new Object[]{this}) : this.b;
    }

    @NotNull
    public final List<ErrorInfo> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-815778510")) {
            return (List) iSurgeon.surgeon$dispatch("-815778510", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.c.iterator();
        while (it.hasNext()) {
            arrayList.add(((ADCError) it.next()).geErrorInfo());
        }
        return arrayList;
    }

    @NotNull
    public final k0.g f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1157237707") ? (k0.g) iSurgeon.surgeon$dispatch("-1157237707", new Object[]{this}) : this.a;
    }

    @NotNull
    public final JSONObject g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-527739427")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-527739427", new Object[]{this});
        }
        JSONObject jSONObject = this.a.a;
        kotlin.jvm.internal.i.e(jSONObject, PerformanceApi.NAME);
        jSONObject.put("dataPrefetchCount", Integer.valueOf(this.d + this.e));
        jSONObject.put("dataPrefetchSuccessCount", Integer.valueOf(this.d));
        jSONObject.put("dataPrefetchFailCount", Integer.valueOf(this.e));
        return jSONObject;
    }

    public final int h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1474306867") ? ((Integer) iSurgeon.surgeon$dispatch("1474306867", new Object[]{this})).intValue() : this.e;
    }

    public final int i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "236235999") ? ((Integer) iSurgeon.surgeon$dispatch("236235999", new Object[]{this})).intValue() : this.d;
    }

    public final void j(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1168859849")) {
            iSurgeon.surgeon$dispatch("-1168859849", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.e = i;
        }
    }

    public final void k(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1682844835")) {
            iSurgeon.surgeon$dispatch("1682844835", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.d = i;
        }
    }
}
