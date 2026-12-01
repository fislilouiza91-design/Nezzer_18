package com.aliexpress.adc.ui.impl.page;

import android.text.TextUtils;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import as.g;
import com.alibaba.global.payment.ui.viewholder2.m;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.model.PageModel;
import com.aliexpress.adc.sdk.pullrefresh.IPullRefreshLayout;
import com.aliexpress.adc.ui.model.bean.AdcStatusBarBean;
import com.aliexpress.adc.ui.model.mvvm.AdcPageViewModel;
import com.aliexpress.adc.utils.i;
import com.aliexpress.adc.utils.y;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Result;
import kotlin.f;
import kotlin.jvm.internal.SourceDebugExtension;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nPullRefreshDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PullRefreshDelegate.kt\ncom/aliexpress/adc/ui/impl/page/PullRefreshDelegate\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,193:1\n1#2:194\n*E\n"})
public final class PullRefreshDelegate {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public PageModel b;

    @Nullable
    public IPullRefreshLayout c;

    @Nullable
    public g d;
    public boolean a = true;

    @NotNull
    public final kotlin.e e = f.b(new kv1.a<PullRefreshDelegate$pullRefreshListener$2.a>() { // from class: com.aliexpress.adc.ui.impl.page.PullRefreshDelegate$pullRefreshListener$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static final class a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ PullRefreshDelegate a;

            public a(PullRefreshDelegate pullRefreshDelegate) {
                this.a = pullRefreshDelegate;
            }

            public final boolean a() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "82209286")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("82209286", new Object[]{this})).booleanValue();
                }
                g gVar = this.a.d;
                return gVar != null && gVar.getCoreScrollY() > 0;
            }

            public final void b() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "980336760")) {
                    iSurgeon.surgeon$dispatch("980336760", new Object[]{this});
                    return;
                }
                PullRefreshDelegate pullRefreshDelegate = this.a;
                if (pullRefreshDelegate.b == null || pullRefreshDelegate.d == null) {
                    return;
                }
                if (pullRefreshDelegate.j()) {
                    g gVar = pullRefreshDelegate.d;
                    if (gVar != null) {
                        gVar.reload();
                        return;
                    }
                    return;
                }
                String strF = i.f("pullrefresh", InitSecurityBridge.BLANK_STRING);
                g gVar2 = pullRefreshDelegate.d;
                if (gVar2 != null) {
                    gVar2.evaluateJavaScript(strF);
                }
            }
        }

        {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final a m48invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1191070094") ? (a) iSurgeon.surgeon$dispatch("1191070094", new Object[]{this}) : new a(this.this$0);
        }
    });

    public static void a(PullRefreshDelegate$bindViewModel$1$1 pullRefreshDelegate$bindViewModel$1$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1790160754")) {
            iSurgeon.surgeon$dispatch("1790160754", new Object[]{pullRefreshDelegate$bindViewModel$1$1, obj});
        } else {
            pullRefreshDelegate$bindViewModel$1$1.invoke(obj);
        }
    }

    public static void b(PullRefreshDelegate$bindViewModel$1$2 pullRefreshDelegate$bindViewModel$1$2, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2066797039")) {
            iSurgeon.surgeon$dispatch("-2066797039", new Object[]{pullRefreshDelegate$bindViewModel$1$2, obj});
        } else {
            pullRefreshDelegate$bindViewModel$1$2.invoke(obj);
        }
    }

    public static void c(PullRefreshDelegate$bindViewModel$1$4 pullRefreshDelegate$bindViewModel$1$4, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1190778033")) {
            iSurgeon.surgeon$dispatch("-1190778033", new Object[]{pullRefreshDelegate$bindViewModel$1$4, obj});
        } else {
            pullRefreshDelegate$bindViewModel$1$4.invoke(obj);
        }
    }

    public static void d(PullRefreshDelegate$bindViewModel$1$3 pullRefreshDelegate$bindViewModel$1$3, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1628787536")) {
            iSurgeon.surgeon$dispatch("-1628787536", new Object[]{pullRefreshDelegate$bindViewModel$1$3, obj});
        } else {
            pullRefreshDelegate$bindViewModel$1$3.invoke(obj);
        }
    }

    public static final void e(PullRefreshDelegate pullRefreshDelegate, boolean z) {
        IPullRefreshLayout iPullRefreshLayout;
        pullRefreshDelegate.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1127454200")) {
            ((Boolean) iSurgeon.surgeon$dispatch("1127454200", new Object[]{pullRefreshDelegate, Boolean.valueOf(z)})).getClass();
            return;
        }
        if ((pullRefreshDelegate.m() || pullRefreshDelegate.n()) && (iPullRefreshLayout = pullRefreshDelegate.c) != null) {
            if (!z) {
                iPullRefreshLayout.b(false);
            }
            iPullRefreshLayout.setEnabled(z);
            pullRefreshDelegate.a = z;
        }
    }

    public static final void f(PullRefreshDelegate pullRefreshDelegate) {
        pullRefreshDelegate.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1382942343")) {
            ((Boolean) iSurgeon.surgeon$dispatch("1382942343", new Object[]{pullRefreshDelegate})).getClass();
            return;
        }
        IPullRefreshLayout iPullRefreshLayout = pullRefreshDelegate.c;
        if (iPullRefreshLayout == null || pullRefreshDelegate.i(iPullRefreshLayout) || !pullRefreshDelegate.a) {
            return;
        }
        iPullRefreshLayout.b(true);
    }

    public static final void g(PullRefreshDelegate pullRefreshDelegate) {
        pullRefreshDelegate.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1183768413")) {
            ((Boolean) iSurgeon.surgeon$dispatch("-1183768413", new Object[]{pullRefreshDelegate})).getClass();
            return;
        }
        IPullRefreshLayout iPullRefreshLayout = pullRefreshDelegate.c;
        if (iPullRefreshLayout == null || pullRefreshDelegate.i(iPullRefreshLayout) || !pullRefreshDelegate.a) {
            return;
        }
        iPullRefreshLayout.b(false);
    }

    /* JADX WARN: Type inference failed for: r9v18, types: [com.aliexpress.adc.ui.impl.page.PullRefreshDelegate$bindViewModel$1$3] */
    public final void h(@NotNull PageModel pageModel, @NotNull IPullRefreshLayout iPullRefreshLayout, @Nullable AdcPageFragment adcPageFragment, @Nullable g gVar) {
        IPullRefreshLayout iPullRefreshLayout2;
        boolean zBooleanValue;
        Object obj;
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "679964200")) {
            iSurgeon.surgeon$dispatch("679964200", new Object[]{this, pageModel, iPullRefreshLayout, adcPageFragment, gVar});
            return;
        }
        this.b = pageModel;
        this.c = iPullRefreshLayout;
        this.d = gVar;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-520480088")) {
            iSurgeon2.surgeon$dispatch("-520480088", new Object[]{this});
        } else {
            PageModel pageModel2 = this.b;
            if (pageModel2 != null && (iPullRefreshLayout2 = this.c) != null) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1849852745")) {
                    zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("-1849852745", new Object[]{this})).booleanValue();
                } else {
                    zBooleanValue = this.a && (n() || m());
                }
                iPullRefreshLayout2.setEnabled(zBooleanValue);
                if (!TextUtils.isEmpty(pageModel2.pullRefreshColorScheme)) {
                    String str = pageModel2.pullRefreshColorScheme;
                    kotlin.jvm.internal.i.e(str, "pageMode.pullRefreshColorScheme");
                    l(str);
                }
                Integer numN = i.n(pageModel2.pullRefreshBackgroundColor);
                if (numN != null) {
                    k(numN.intValue());
                }
                ISurgeon iSurgeon4 = $surgeonFlag;
                iPullRefreshLayout2.c(InstrumentAPI.support(iSurgeon4, "1277199590") ? (PullRefreshDelegate$pullRefreshListener$2.a) iSurgeon4.surgeon$dispatch("1277199590", new Object[]{this}) : (PullRefreshDelegate$pullRefreshListener$2.a) this.e.getValue());
            }
        }
        try {
            AdcPageViewModel adcPageViewModel = (AdcPageViewModel) y.a(adcPageFragment, AdcPageViewModel.class);
            if (adcPageViewModel == null) {
                return;
            }
            adcPageViewModel.getRefreshLiveData().f(adcPageFragment, new c(new l<Boolean, kotlin.l>() { // from class: com.aliexpress.adc.ui.impl.page.PullRefreshDelegate$bindViewModel$1$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((Boolean) obj2);
                    return kotlin.l.a;
                }

                public final void invoke(Boolean bool) {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "-318213045")) {
                        iSurgeon5.surgeon$dispatch("-318213045", new Object[]{this, bool});
                        return;
                    }
                    kotlin.jvm.internal.i.e(bool, "it");
                    if (bool.booleanValue()) {
                        PullRefreshDelegate.f(this.this$0);
                    } else {
                        PullRefreshDelegate.g(this.this$0);
                    }
                }
            }, i));
            adcPageViewModel.getEnableRefreshLiveData().f(adcPageFragment, new m(new l<Boolean, kotlin.l>() { // from class: com.aliexpress.adc.ui.impl.page.PullRefreshDelegate$bindViewModel$1$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((Boolean) obj2);
                    return kotlin.l.a;
                }

                public final void invoke(Boolean bool) {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "32586892")) {
                        iSurgeon5.surgeon$dispatch("32586892", new Object[]{this, bool});
                        return;
                    }
                    PullRefreshDelegate pullRefreshDelegate = this.this$0;
                    kotlin.jvm.internal.i.e(bool, "it");
                    PullRefreshDelegate.e(pullRefreshDelegate, bool.booleanValue());
                }
            }, 1));
            e0<Integer> refreshBackgroundColor = adcPageViewModel.getRefreshBackgroundColor();
            final ?? r9 = new l<Integer, kotlin.l>() { // from class: com.aliexpress.adc.ui.impl.page.PullRefreshDelegate$bindViewModel$1$3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((Integer) obj2);
                    return kotlin.l.a;
                }

                public final void invoke(Integer num) {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "-917123081")) {
                        iSurgeon5.surgeon$dispatch("-917123081", new Object[]{this, num});
                        return;
                    }
                    PullRefreshDelegate pullRefreshDelegate = this.this$0;
                    kotlin.jvm.internal.i.e(num, "it");
                    pullRefreshDelegate.k(num.intValue());
                }
            };
            refreshBackgroundColor.f(adcPageFragment, new f0() { // from class: com.aliexpress.adc.ui.impl.page.d
                public final void onChanged(Object obj2) {
                    PullRefreshDelegate.d(r9, obj2);
                }
            });
            adcPageViewModel.getRefreshColorScheme().f(adcPageFragment, new e(new l<String, kotlin.l>() { // from class: com.aliexpress.adc.ui.impl.page.PullRefreshDelegate$bindViewModel$1$4
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((String) obj2);
                    return kotlin.l.a;
                }

                public final void invoke(String str2) {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "685436905")) {
                        iSurgeon5.surgeon$dispatch("685436905", new Object[]{this, str2});
                        return;
                    }
                    PullRefreshDelegate pullRefreshDelegate = this.this$0;
                    kotlin.jvm.internal.i.e(str2, "it");
                    pullRefreshDelegate.l(str2);
                }
            }, i));
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Result.box-impl(obj);
    }

    public final boolean i(IPullRefreshLayout iPullRefreshLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1593698797")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1593698797", new Object[]{this, iPullRefreshLayout})).booleanValue();
        }
        return iPullRefreshLayout == null || !n();
    }

    public final boolean j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "996526405")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("996526405", new Object[]{this})).booleanValue();
        }
        PageModel pageModel = this.b;
        return pageModel == null || (!pageModel.isEnableSoftPullRefresh() && pageModel.isEnableHardPullRefresh());
    }

    public final boolean k(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1091211491")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1091211491", new Object[]{this, Integer.valueOf(i)})).booleanValue();
        }
        IPullRefreshLayout iPullRefreshLayout = this.c;
        if (i(iPullRefreshLayout)) {
            return false;
        }
        if (!this.a) {
            return true;
        }
        kotlin.jvm.internal.i.c(iPullRefreshLayout);
        iPullRefreshLayout.setBackgroundColor(i);
        return true;
    }

    public final boolean l(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-425490625")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-425490625", new Object[]{this, str})).booleanValue();
        }
        IPullRefreshLayout iPullRefreshLayout = this.c;
        if (iPullRefreshLayout == null || i(iPullRefreshLayout)) {
            return false;
        }
        if (!this.a) {
            return true;
        }
        if (AdcStatusBarBean.STATUS_BAR_STYLE_LIGHT.equals(str)) {
            iPullRefreshLayout.a(IPullRefreshLayout.ColorScheme.LIGHT);
        } else if (AdcStatusBarBean.STATUS_BAR_STYLE_DARK.equals(str)) {
            iPullRefreshLayout.a(IPullRefreshLayout.ColorScheme.DARK);
        } else {
            iPullRefreshLayout.a(IPullRefreshLayout.ColorScheme.NORMAL);
        }
        return true;
    }

    public final boolean m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1052614233")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1052614233", new Object[]{this})).booleanValue();
        }
        PageModel pageModel = this.b;
        if (pageModel != null) {
            return pageModel.isEnableHardPullRefresh();
        }
        return false;
    }

    public final boolean n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "423651420")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("423651420", new Object[]{this})).booleanValue();
        }
        PageModel pageModel = this.b;
        if (pageModel != null) {
            return pageModel.isEnableSoftPullRefresh();
        }
        return false;
    }
}
