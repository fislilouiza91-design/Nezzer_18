package com.aliexpress.android.aeflash.monitor.page;

import android.app.Activity;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.error.SreErrorType;
import com.aliexpress.android.aeflash.monitor.UIAnalyzer;
import com.aliexpress.android.aeflash.monitor.ui.f;
import com.aliexpress.android.aeflash.utils.ExecutorInObject;
import com.aliexpress.android.aeflash.utils.i;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import cv.c;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AndroidPage {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public long a;
    public long b;
    public String d;

    @Nullable
    public f f;
    public boolean g;

    @NotNull
    public final PageType c = PageType.NATIVE;

    @NotNull
    public final ConcurrentHashMap<Long, f> e = new ConcurrentHashMap<>();

    @NotNull
    public final String h = "pageVisitInfo";

    @NotNull
    public final String i = InitSecurityBridge.BLANK_STRING;

    public static final void a(AndroidPage androidPage, final Activity activity) {
        androidPage.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1945111609")) {
            iSurgeon.surgeon$dispatch("-1945111609", new Object[]{androidPage, activity});
            return;
        }
        if (!com.aliexpress.android.aeflash.config.a.a.b(activity).shouldSkip() && Boolean.parseBoolean(com.aliexpress.android.aeflash.ability.switcher.a.a.a("enableUiAnalyzer", "true"))) {
            Pair pairA = i.a.a(new kv1.a<f>() { // from class: com.aliexpress.android.aeflash.monitor.page.AndroidPage$uiCheck$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final f m185invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon2, "1890207591") ? (f) iSurgeon2.surgeon$dispatch("1890207591", new Object[]{this}) : new UIAnalyzer(activity).p();
                }
            });
            f fVar = (f) pairA.component1();
            long jLongValue = ((Number) pairA.component2()).longValue();
            fVar.l(androidPage.b);
            fVar.h(jLongValue);
            f fVar2 = androidPage.f;
            if (fVar2 != null) {
                androidPage.e.put(Long.valueOf(fVar2.c()), fVar2);
            }
            androidPage.f = fVar;
        }
    }

    public final void b(@NotNull Activity activity, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1336039324")) {
            iSurgeon.surgeon$dispatch("-1336039324", new Object[]{this, activity, str});
        }
    }

    public final void c(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1879356959")) {
            iSurgeon.surgeon$dispatch("1879356959", new Object[]{this, activity});
        } else {
            ActivitySizeController.a.d(activity);
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [com.aliexpress.android.aeflash.monitor.page.AndroidPage$onLeave$1] */
    public final void d(@NotNull final Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1069226237")) {
            iSurgeon.surgeon$dispatch("-1069226237", new Object[]{this, activity});
            return;
        }
        this.b = i.a.c(this.a);
        ActivitySizeController.a.e(activity);
        if (!com.aliexpress.android.aeflash.config.a.a.b(activity).shouldSkip() && activity.isFinishing()) {
            ExecutorInObject executorInObject = ExecutorInObject.a;
            ExecutorInObject.d(activity, new kv1.a<l>() { // from class: com.aliexpress.android.aeflash.monitor.page.AndroidPage$onLeave$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m183invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m183invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-575198840")) {
                        iSurgeon2.surgeon$dispatch("-575198840", new Object[]{this});
                        return;
                    }
                    AndroidPage.a(this.this$0, activity);
                    cv.a aVar = new cv.a(SreErrorType.UI_ERROR);
                    AndroidPage androidPage = this.this$0;
                    f fVar = androidPage.f;
                    if (fVar != null) {
                        if (fVar.g()) {
                            androidPage.g = true;
                            aVar.g(androidPage.i);
                        }
                        fVar.g();
                    }
                    if (this.this$0.g) {
                        HashMap map = new HashMap();
                        for (Map.Entry<Long, f> entry : this.this$0.e.entrySet()) {
                            Long key = entry.getKey();
                            String jSONString = JSON.toJSONString(entry.getValue());
                            kotlin.jvm.internal.i.e(jSONString, "toJSONString(it.value)");
                            map.put(key, jSONString);
                        }
                        AndroidPage androidPage2 = this.this$0;
                        ConcurrentHashMap<Long, f> concurrentHashMap = androidPage2.e;
                        f fVar2 = androidPage2.f;
                        kotlin.jvm.internal.i.c(fVar2);
                        Long lValueOf = Long.valueOf(fVar2.c());
                        f fVar3 = this.this$0.f;
                        kotlin.jvm.internal.i.c(fVar3);
                        concurrentHashMap.put(lValueOf, fVar3);
                        AndroidPage androidPage3 = this.this$0;
                        Activity activity2 = activity;
                        String str = androidPage3.d;
                        if (str == null) {
                            kotlin.jvm.internal.i.o("activityName");
                            throw null;
                        }
                        aVar.f(str);
                        aVar.i();
                        HashMap<String, String> mapA = aVar.a();
                        String jSONString2 = JSON.toJSONString(androidPage3.e);
                        kotlin.jvm.internal.i.e(jSONString2, "toJSONString(pageAnalyzerMap)");
                        mapA.put(androidPage3.h, jSONString2);
                        aVar.a().put("pageName", activity2.getClass().getSimpleName());
                        aVar.a().put("pageVisitTime", String.valueOf(androidPage3.b));
                        c.a.a(aVar);
                    }
                }
            });
        }
    }

    public final void e(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1730385848")) {
            iSurgeon.surgeon$dispatch("1730385848", new Object[]{this, activity});
            return;
        }
        this.a = i.a.d();
        this.d = activity.getClass().getSimpleName();
        ActivitySizeController.a.f(activity);
        this.c.shouldSkip();
    }

    @NotNull
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2141566561")) {
            return (String) iSurgeon.surgeon$dispatch("-2141566561", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("Activity: ");
        String str = this.d;
        if (str == null) {
            kotlin.jvm.internal.i.o("activityName");
            throw null;
        }
        sb.append(str);
        sb.append(" PageVisiTime:");
        sb.append(this.b);
        sb.append(" PageType:");
        sb.append(this.c);
        sb.append(" --> pageUrl:");
        sb.append(this.i);
        return sb.toString();
    }
}
