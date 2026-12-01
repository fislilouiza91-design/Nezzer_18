package as;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final k0.g f5147a = new k0.g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final CopyOnWriteArrayList<String> f5148b = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final CopyOnWriteArrayList<ADCError> f5149c = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5150d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5151e;

    public static void c(m mVar, String key, String value) {
        mVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "988004596")) {
            iSurgeon.surgeon$dispatch("988004596", new Object[]{mVar, key, value, true});
            return;
        }
        kotlin.jvm.internal.i.f(key, "key");
        kotlin.jvm.internal.i.f(value, "value");
        k0.g gVar = mVar.f5147a;
        JSONObject jSONObject = gVar.f57401a;
        kotlin.jvm.internal.i.e(jSONObject, "mPerformance.performanceInfo");
        if (jSONObject.containsKey(key)) {
            JSONObject jSONObject2 = gVar.f57401a;
            kotlin.jvm.internal.i.e(jSONObject2, "mPerformance.performanceInfo");
            jSONObject2.put(key, value);
        } else {
            JSONObject jSONObject3 = gVar.f57401a;
            kotlin.jvm.internal.i.e(jSONObject3, "mPerformance.performanceInfo");
            jSONObject3.put(key, value);
        }
    }

    public final void a(@Nullable List<String> list) {
        Object objM197constructorimpl;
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
                        CopyOnWriteArrayList<String> copyOnWriteArrayList = this.f5148b;
                        if (!copyOnWriteArrayList.contains(str)) {
                            copyOnWriteArrayList.add(str);
                        }
                    }
                }
            }
            objM197constructorimpl = Result.m197constructorimpl(kotlin.l.f58020a);
        } catch (Throwable th2) {
            objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
        }
        Result.m200exceptionOrNullimpl(objM197constructorimpl);
    }

    public final void b(@NotNull ADCError adcError) {
        ADCError next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "790969238")) {
            iSurgeon.surgeon$dispatch("790969238", new Object[]{this, adcError});
            return;
        }
        kotlin.jvm.internal.i.f(adcError, "adcError");
        CopyOnWriteArrayList<ADCError> copyOnWriteArrayList = this.f5149c;
        try {
            Iterator<ADCError> it = copyOnWriteArrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                ADCError aDCError = next;
                if (kotlin.jvm.internal.i.a(aDCError.code, adcError.code) && aDCError.subCode == adcError.subCode && t.m(aDCError.message, adcError.message, false)) {
                    break;
                }
            }
            if (next == null) {
                if (copyOnWriteArrayList.size() < 10) {
                    copyOnWriteArrayList.add(adcError);
                }
                Result.m197constructorimpl(kotlin.l.f58020a);
            } else {
                com.aliexpress.adc.utils.d.z("error exist, code: " + adcError.code + ", subCode: " + adcError.subCode);
            }
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }

    @NotNull
    public final CopyOnWriteArrayList<String> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1905539850") ? (CopyOnWriteArrayList) iSurgeon.surgeon$dispatch("-1905539850", new Object[]{this}) : this.f5148b;
    }

    @NotNull
    public final List<ErrorInfo> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-815778510")) {
            return (List) iSurgeon.surgeon$dispatch("-815778510", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.f5149c.iterator();
        while (it.hasNext()) {
            arrayList.add(((ADCError) it.next()).geErrorInfo());
        }
        return arrayList;
    }

    @NotNull
    public final k0.g f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1157237707") ? (k0.g) iSurgeon.surgeon$dispatch("-1157237707", new Object[]{this}) : this.f5147a;
    }

    @NotNull
    public final JSONObject g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-527739427")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-527739427", new Object[]{this});
        }
        JSONObject performance = this.f5147a.f57401a;
        kotlin.jvm.internal.i.e(performance, "performance");
        performance.put("dataPrefetchCount", Integer.valueOf(this.f5150d + this.f5151e));
        performance.put("dataPrefetchSuccessCount", Integer.valueOf(this.f5150d));
        performance.put("dataPrefetchFailCount", Integer.valueOf(this.f5151e));
        return performance;
    }

    public final int h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1474306867") ? ((Integer) iSurgeon.surgeon$dispatch("1474306867", new Object[]{this})).intValue() : this.f5151e;
    }

    public final int i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "236235999") ? ((Integer) iSurgeon.surgeon$dispatch("236235999", new Object[]{this})).intValue() : this.f5150d;
    }

    public final void j(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1168859849")) {
            iSurgeon.surgeon$dispatch("-1168859849", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f5151e = i12;
        }
    }

    public final void k(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1682844835")) {
            iSurgeon.surgeon$dispatch("1682844835", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f5150d = i12;
        }
    }
}
