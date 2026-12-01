package com.aliexpress.component.monitor.business;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.global.experiment.AEGlobalExperimentSDK;
import com.aliexpress.component.monitor.blockcanary.LooperMonitor;
import com.aliexpress.module.launcher.biz.task.q;
import com.taobao.monitor.impl.extension.PageProcessExtension;
import com.taobao.monitor.impl.processor.custom.Page;
import dh0.v;
import ed0.b;
import ed0.g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.e;
import kotlin.f;
import kotlin.text.w;
import kv1.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AEPageProcessExtension extends PageProcessExtension {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public String d;

    @Nullable
    public String e;

    @NotNull
    public final List<String> a = r.g(new String[]{"MainActivity", "PlaceOrderActivity", "PlaceOrderHalfScreenActivity", "UltronDetailFragment", "ProductListActivity", "CartFragment", "ShopingCartActivity", "ANCMyAEMixFragment", "ArabVerticalFragment", "USHorizontalFragment", "KRVerticalFragment", "ArabHorizontalFragment"});

    @NotNull
    public final ArrayList<String> b = new ArrayList<>();

    @NotNull
    public final ArrayList<String> c = new ArrayList<>();

    @NotNull
    public final Object f = new Object();

    @NotNull
    public final e g = f.b(new a<Handler>() { // from class: com.aliexpress.component.monitor.business.AEPageProcessExtension$mainHandler$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Handler m967invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1261926514") ? (Handler) iSurgeon.surgeon$dispatch("1261926514", new Object[]{this}) : new Handler(Looper.getMainLooper());
        }
    });

    public static void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2078620404")) {
            iSurgeon.surgeon$dispatch("2078620404", new Object[0]);
        } else if (LooperMonitor.a.c() == LooperMonitor.SamplerType.APM) {
            dd0.a.a.d(LooperMonitor.SamplerType.JANK);
        }
    }

    @Nullable
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-387005587") ? (String) iSurgeon.surgeon$dispatch("-387005587", new Object[]{this}) : this.d;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1992675858") ? (String) iSurgeon.surgeon$dispatch("1992675858", new Object[]{this}) : this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.List] */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final boolean d(Page page) {
        ArrayList<String> arrayList;
        boolean zBooleanValue;
        String pageName;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1323878461")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1323878461", new Object[]{this, page})).booleanValue();
        }
        if (!this.c.contains(page == null ? null : page.getPageName())) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1685395503")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1685395503", new Object[]{this, page})).booleanValue();
            } else {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1014837893")) {
                    arrayList = (List) iSurgeon3.surgeon$dispatch("1014837893", new Object[]{this});
                } else {
                    arrayList = this.b;
                    if (arrayList.isEmpty()) {
                        arrayList.addAll(this.a);
                        String string = com.aidc.immortal.a.a.getSharedPreferences("ae_enable_startup_optimize_sp", 0).getString("apm_collect_pages", null);
                        if (string != null) {
                            Iterator it = w.M(string, new String[]{","}, 0, 6).iterator();
                            while (it.hasNext()) {
                                arrayList.add((String) it.next());
                            }
                        }
                    }
                }
                for (String str : (Iterable) arrayList) {
                    if (page != null && (pageName = page.getPageName()) != null && w.u(pageName, str, false)) {
                        zBooleanValue = true;
                    }
                }
                zBooleanValue = false;
            }
            if (zBooleanValue) {
                return true;
            }
        }
        return false;
    }

    public final boolean isValidActivityPage(@Nullable Activity activity, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-906649805")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-906649805", new Object[]{this, activity, bundle})).booleanValue();
        }
        return true;
    }

    public final boolean isValidFragmentPage(@Nullable FragmentManager fragmentManager, @Nullable Fragment fragment, @Nullable Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1792368549")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1792368549", new Object[]{this, fragmentManager, fragment, context})).booleanValue();
        }
        return true;
    }

    @Nullable
    public final Map<String, String> onProcessPageCreate(@Nullable Page page, @Nullable String str, @Nullable Map<String, Object> map, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1796094606")) {
            return (Map) iSurgeon.surgeon$dispatch("1796094606", new Object[]{this, page, str, map, Long.valueOf(j)});
        }
        b.a.b(page, j);
        if (d(page)) {
            this.d = page == null ? null : page.getPageName();
            this.e = "pageCreate";
            ISurgeon iSurgeon2 = $surgeonFlag;
            boolean zSupport = InstrumentAPI.support(iSurgeon2, "337056218");
            e eVar = this.g;
            Handler handler = zSupport ? (Handler) iSurgeon2.surgeon$dispatch("337056218", new Object[]{this}) : (Handler) eVar.getValue();
            Object obj = this.f;
            handler.removeCallbacksAndMessages(obj);
            ISurgeon iSurgeon3 = $surgeonFlag;
            (InstrumentAPI.support(iSurgeon3, "337056218") ? (Handler) iSurgeon3.surgeon$dispatch("337056218", new Object[]{this}) : (Handler) eVar.getValue()).postAtTime(new q(1), obj, SystemClock.uptimeMillis() + ((long) SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_PARAM_ACTIVITY_IS_NULL));
            dd0.a.a.d(LooperMonitor.SamplerType.APM);
        }
        return super.onProcessPageCreate(page, str, map, j);
    }

    @Nullable
    public final Map<String, String> onProcessPageInteractive(@Nullable Page page, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-818649435")) {
            return (Map) iSurgeon.surgeon$dispatch("-818649435", new Object[]{this, page, Long.valueOf(j)});
        }
        b.a.c(page, j);
        if (d(page)) {
            this.e = null;
            this.d = null;
            this.c.add(page != null ? page.getPageName() : null);
            dd0.a.a.d(LooperMonitor.SamplerType.JANK);
        }
        return super.onProcessPageInteractive(page, j);
    }

    @Nullable
    public final Map<String, String> onProcessPageRenderStart(@Nullable Page page, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1147365797")) {
            return (Map) iSurgeon.surgeon$dispatch("-1147365797", new Object[]{this, page, Long.valueOf(j)});
        }
        b.a.d(page, j);
        if (d(page)) {
            this.e = "pageRenderStart";
        }
        return super.onProcessPageRenderStart(page, j);
    }

    @Nullable
    public final Map<String, String> onProcessPageVisible(@Nullable Page page, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-498169963")) {
            return (Map) iSurgeon.surgeon$dispatch("-498169963", new Object[]{this, page, Long.valueOf(j)});
        }
        b.a.e(page, j);
        if (d(page)) {
            this.e = "pageVisible";
        }
        HashMap map = new HashMap();
        v.a aVar = v.a;
        map.put("deviceLevel", String.valueOf(aVar.a()));
        map.put("deviceScore", String.valueOf(aVar.b()));
        map.putAll(g.a.a());
        String strN = AEGlobalExperimentSDK.a.n();
        if (strN == null) {
            return map;
        }
        map.put("global-utparam", strN);
        return map;
    }
}
