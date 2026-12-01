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
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f17596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f17597b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f17599d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public f f17601f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f17602g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final PageType f17598c = PageType.NATIVE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final ConcurrentHashMap<Long, f> f17600e = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final String f17603h = "pageVisitInfo";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final String f17604i = "";

    public static final void a(AndroidPage androidPage, final Activity activity) {
        androidPage.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1945111609")) {
            iSurgeon.surgeon$dispatch("-1945111609", new Object[]{androidPage, activity});
            return;
        }
        if (!com.aliexpress.android.aeflash.config.a.f17366a.b(activity).shouldSkip() && Boolean.parseBoolean(com.aliexpress.android.aeflash.ability.switcher.a.f17354a.a("enableUiAnalyzer", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES))) {
            Pair pairA = i.f17653a.a(new kv1.a<f>() { // from class: com.aliexpress.android.aeflash.monitor.page.AndroidPage$uiCheck$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kv1.a
                @NotNull
                public final f invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon2, "1890207591") ? (f) iSurgeon2.surgeon$dispatch("1890207591", new Object[]{this}) : new UIAnalyzer(activity).p();
                }
            });
            f fVar = (f) pairA.component1();
            long jLongValue = ((Number) pairA.component2()).longValue();
            fVar.l(androidPage.f17597b);
            fVar.h(jLongValue);
            f fVar2 = androidPage.f17601f;
            if (fVar2 != null) {
                androidPage.f17600e.put(Long.valueOf(fVar2.c()), fVar2);
            }
            androidPage.f17601f = fVar;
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
            ActivitySizeController.f17577a.d(activity);
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [com.aliexpress.android.aeflash.monitor.page.AndroidPage$onLeave$1] */
    public final void d(@NotNull final Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1069226237")) {
            iSurgeon.surgeon$dispatch("-1069226237", new Object[]{this, activity});
            return;
        }
        this.f17597b = i.f17653a.c(this.f17596a);
        ActivitySizeController.f17577a.e(activity);
        if (!com.aliexpress.android.aeflash.config.a.f17366a.b(activity).shouldSkip() && activity.isFinishing()) {
            ExecutorInObject executorInObject = ExecutorInObject.f17626a;
            ExecutorInObject.d(activity, new kv1.a<l>() { // from class: com.aliexpress.android.aeflash.monitor.page.AndroidPage$onLeave$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kv1.a
                public /* bridge */ /* synthetic */ l invoke() {
                    invoke2();
                    return l.f58020a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-575198840")) {
                        iSurgeon2.surgeon$dispatch("-575198840", new Object[]{this});
                        return;
                    }
                    AndroidPage.a(this.this$0, activity);
                    cv.a aVar = new cv.a(SreErrorType.UI_ERROR);
                    AndroidPage androidPage = this.this$0;
                    f fVar = androidPage.f17601f;
                    if (fVar != null) {
                        if (fVar.g()) {
                            androidPage.f17602g = true;
                            aVar.g(androidPage.f17604i);
                        }
                        fVar.g();
                    }
                    if (this.this$0.f17602g) {
                        HashMap map = new HashMap();
                        for (Map.Entry<Long, f> entry : this.this$0.f17600e.entrySet()) {
                            Long key = entry.getKey();
                            String jSONString = JSON.toJSONString(entry.getValue());
                            kotlin.jvm.internal.i.e(jSONString, "toJSONString(it.value)");
                            map.put(key, jSONString);
                        }
                        AndroidPage androidPage2 = this.this$0;
                        ConcurrentHashMap<Long, f> concurrentHashMap = androidPage2.f17600e;
                        f fVar2 = androidPage2.f17601f;
                        kotlin.jvm.internal.i.c(fVar2);
                        Long lValueOf = Long.valueOf(fVar2.c());
                        f fVar3 = this.this$0.f17601f;
                        kotlin.jvm.internal.i.c(fVar3);
                        concurrentHashMap.put(lValueOf, fVar3);
                        AndroidPage androidPage3 = this.this$0;
                        Activity activity2 = activity;
                        String str = androidPage3.f17599d;
                        if (str == null) {
                            kotlin.jvm.internal.i.o("activityName");
                            throw null;
                        }
                        aVar.f(str);
                        aVar.i();
                        HashMap<String, String> mapA = aVar.a();
                        String jSONString2 = JSON.toJSONString(androidPage3.f17600e);
                        kotlin.jvm.internal.i.e(jSONString2, "toJSONString(pageAnalyzerMap)");
                        mapA.put(androidPage3.f17603h, jSONString2);
                        aVar.a().put(DictionaryKeys.V2_PAGENAME, activity2.getClass().getSimpleName());
                        aVar.a().put("pageVisitTime", String.valueOf(androidPage3.f17597b));
                        c.f50477a.a(aVar);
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
        this.f17596a = i.f17653a.d();
        this.f17599d = activity.getClass().getSimpleName();
        ActivitySizeController.f17577a.f(activity);
        this.f17598c.shouldSkip();
    }

    @NotNull
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2141566561")) {
            return (String) iSurgeon.surgeon$dispatch("-2141566561", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("Activity: ");
        String str = this.f17599d;
        if (str == null) {
            kotlin.jvm.internal.i.o("activityName");
            throw null;
        }
        sb2.append(str);
        sb2.append(" PageVisiTime:");
        sb2.append(this.f17597b);
        sb2.append(" PageType:");
        sb2.append(this.f17598c);
        sb2.append(" --> pageUrl:");
        sb2.append(this.f17604i);
        return sb2.toString();
    }
}
