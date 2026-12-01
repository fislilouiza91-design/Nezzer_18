package com.aliexpress.adc.ui.impl.page;

import aa0.u0;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import com.alibaba.aliexpress.masonry.track.visibility.VisibilityLifecycle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.manifest.model.PageModel;
import com.aliexpress.adc.monitor.TrackDelegate;
import com.aliexpress.adc.sdk.monitor.ErrorCode;
import com.aliexpress.adc.sdk.pullrefresh.IPullRefreshLayout;
import com.aliexpress.adc.sre.white.WhiteDetectConfig;
import com.aliexpress.adc.sre.white.WhiteScreenDetectorV2;
import com.aliexpress.adc.sre.white.f;
import com.aliexpress.adc.ui.base.BaseAdcAppFragment;
import com.aliexpress.adc.ui.model.bean.AdcAppInfoBean;
import com.aliexpress.adc.ui.model.mvvm.AdcAppViewModel;
import com.aliexpress.adc.ui.model.mvvm.AdcPageViewModel;
import com.aliexpress.adc.utils.TaskUtil;
import com.aliexpress.adc.utils.y;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 d2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001eB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0011\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b \u0010!J)\u0010'\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\b\u0010&\u001a\u0004\u0018\u00010%H\u0017¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\b2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\bH\u0016¢\u0006\u0004\b-\u0010\u0005J\u0011\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0016H\u0016¢\u0006\u0004\b1\u00102J\u0011\u00103\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b3\u00100J\u000f\u00104\u001a\u00020.H\u0016¢\u0006\u0004\b4\u00100J\u000f\u00106\u001a\u000205H\u0016¢\u0006\u0004\b6\u00107J\u0019\u00109\u001a\u00020\b2\b\u00108\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020.H\u0016¢\u0006\u0004\b;\u00100J\u000f\u0010<\u001a\u00020\bH\u0002¢\u0006\u0004\b<\u0010\u0005J\u000f\u0010=\u001a\u00020\bH\u0002¢\u0006\u0004\b=\u0010\u0005J\u000f\u0010>\u001a\u00020\bH\u0002¢\u0006\u0004\b>\u0010\u0005J!\u0010?\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\bH\u0002¢\u0006\u0004\bA\u0010\u0005R\u0018\u0010C\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010F\u001a\u00020E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u001b\u0010M\u001a\u00020H8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u0018\u0010N\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010P\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010R\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u001b\u0010X\u001a\u00020T8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bU\u0010J\u001a\u0004\bV\u0010WR\u001b\u0010]\u001a\u00020Y8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010J\u001a\u0004\b[\u0010\\R\u0018\u0010_\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0014\u0010b\u001a\u00020a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010c¨\u0006f"}, d2 = {"Lcom/aliexpress/adc/ui/impl/page/AdcPageFragment;", "Lcom/aliexpress/adc/ui/base/BaseAdcAppFragment;", "Ljq/d;", "Lxr/b;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "rootView", InitSecurityBridge.BLANK_STRING, "buildPage", "(Landroid/view/ViewGroup;)Z", "getPageModelLoadListener", "()Ljq/d;", "Lcom/aliexpress/adc/manifest/model/PageModel;", "pageModel", "onPageLoad", "(Lcom/aliexpress/adc/manifest/model/PageModel;)V", "Las/c;", "getPageView", "()Las/c;", InitSecurityBridge.BLANK_STRING, "requestCode", "resultCode", "Landroid/content/Intent;", AHEWrapperView.DATA, "onActivityResult", "(IILandroid/content/Intent;)V", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onDestroyView", InitSecurityBridge.BLANK_STRING, "getCurrentUrl", "()Ljava/lang/String;", "needTrack", "()Z", "getSPM_A", "getSPM_B", "Lke/g;", "getSpmTracker", "()Lke/g;", "s", "setPage", "(Ljava/lang/String;)V", "getPage", "registerVisibleObserver", "initLazyLoad", "adaptiveTabScene", "onCreatePullLayout", "(Landroid/view/ViewGroup;Lcom/aliexpress/adc/manifest/model/PageModel;)Landroid/view/ViewGroup;", "bindDetectTarget", "Lcom/aliexpress/adc/sre/white/WhiteScreenDetectorV2;", "mWhiteDetector", "Lcom/aliexpress/adc/sre/white/WhiteScreenDetectorV2;", "Lcom/aliexpress/adc/monitor/c;", "spmTracker", "Lcom/aliexpress/adc/monitor/c;", "Landroid/os/Handler;", "mMainHandler$delegate", "Lkotlin/e;", "getMMainHandler", "()Landroid/os/Handler;", "mMainHandler", "mPageView", "Las/c;", "mRootView", "Landroid/view/ViewGroup;", "mAdcRootView", "Landroid/view/View;", "Lcom/aliexpress/adc/ui/impl/page/PullRefreshDelegate;", "mRefreshDelegate$delegate", "getMRefreshDelegate", "()Lcom/aliexpress/adc/ui/impl/page/PullRefreshDelegate;", "mRefreshDelegate", "Lcom/aliexpress/adc/ui/impl/page/PageStatusDelegate;", "mPageStatusDelegate$delegate", "getMPageStatusDelegate", "()Lcom/aliexpress/adc/ui/impl/page/PageStatusDelegate;", "mPageStatusDelegate", "Lmq/a;", "lazyLoadDelegate", "Lmq/a;", "Lcom/aliexpress/adc/monitor/TrackDelegate;", "trackDelegate", "Lcom/aliexpress/adc/monitor/TrackDelegate;", "Companion", "a", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class AdcPageFragment extends BaseAdcAppFragment implements jq.d, xr.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    private static final String TAG = "AdcPageFragment";

    @Nullable
    private mq.a lazyLoadDelegate;

    @Nullable
    private View mAdcRootView;

    /* JADX INFO: renamed from: mMainHandler$delegate, reason: from kotlin metadata */
    @NotNull
    private final kotlin.e mMainHandler;

    /* JADX INFO: renamed from: mPageStatusDelegate$delegate, reason: from kotlin metadata */
    @NotNull
    private final kotlin.e mPageStatusDelegate;

    @Nullable
    private as.c mPageView;

    /* JADX INFO: renamed from: mRefreshDelegate$delegate, reason: from kotlin metadata */
    @NotNull
    private final kotlin.e mRefreshDelegate;
    private ViewGroup mRootView;

    @Nullable
    private WhiteScreenDetectorV2 mWhiteDetector;

    @NotNull
    private com.aliexpress.adc.monitor.c spmTracker;

    @NotNull
    private final TrackDelegate trackDelegate;

    public static final class b implements f {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // com.aliexpress.adc.sre.white.f
        public final void a(@Nullable com.aliexpress.adc.sre.white.c cVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-466641436")) {
                iSurgeon.surgeon$dispatch("-466641436", new Object[]{this, cVar});
            } else {
                if (cVar == null || !cVar.f()) {
                    return;
                }
                AdcPageFragment.this.getMonitorDelegate().l("detected");
            }
        }
    }

    public static final class c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-839102271")) {
                iSurgeon.surgeon$dispatch("-839102271", new Object[]{this});
                return;
            }
            AdcPageFragment adcPageFragment = AdcPageFragment.this;
            adcPageFragment.getMPageStatusDelegate().g(adcPageFragment.mAdcRootView);
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.aliexpress.adc.ui.impl.c.a.a("start bindUI");
            adcPageFragment.bindUI();
            adcPageFragment.getMonitorDelegate().k(jCurrentTimeMillis);
            com.aliexpress.adc.utils.d.n("onLoadUI: " + this);
        }
    }

    public static final class d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public d() {
        }

        public final void a(@NotNull Throwable th) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1100053861")) {
                iSurgeon.surgeon$dispatch("-1100053861", new Object[]{this, th});
            } else {
                AdcPageFragment.this.getMonitorDelegate().c(ErrorCode.ERROR_CONTAINER_RUNTIME.fromMsg(String.valueOf(th)));
            }
        }
    }

    public static final class e {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public e() {
        }

        public final void a(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "340960658")) {
                iSurgeon.surgeon$dispatch("340960658", new Object[]{this, Boolean.valueOf(z)});
                return;
            }
            as.c cVar = AdcPageFragment.this.mPageView;
            if (cVar != null) {
                cVar.onVisibilityChange(z);
            }
        }
    }

    public AdcPageFragment() {
        com.aliexpress.adc.monitor.c cVar = new com.aliexpress.adc.monitor.c(this);
        cVar.c = "a1z65";
        cVar.d = "adc";
        this.spmTracker = cVar;
        this.mMainHandler = kotlin.f.b(new kv1.a<Handler>() { // from class: com.aliexpress.adc.ui.impl.page.AdcPageFragment$mMainHandler$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Handler m45invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-611294497") ? (Handler) iSurgeon.surgeon$dispatch("-611294497", new Object[]{this}) : new Handler(Looper.getMainLooper());
            }
        });
        this.mRefreshDelegate = kotlin.f.b(new kv1.a<PullRefreshDelegate>() { // from class: com.aliexpress.adc.ui.impl.page.AdcPageFragment$mRefreshDelegate$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final PullRefreshDelegate m47invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1862761980") ? (PullRefreshDelegate) iSurgeon.surgeon$dispatch("1862761980", new Object[]{this}) : new PullRefreshDelegate();
            }
        });
        this.mPageStatusDelegate = kotlin.f.b(new kv1.a<PageStatusDelegate>() { // from class: com.aliexpress.adc.ui.impl.page.AdcPageFragment$mPageStatusDelegate$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final PageStatusDelegate m46invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1724300819") ? (PageStatusDelegate) iSurgeon.surgeon$dispatch("1724300819", new Object[]{this}) : new PageStatusDelegate(this.this$0);
            }
        });
        this.trackDelegate = new TrackDelegate(this);
    }

    private final void adaptiveTabScene() {
        AdcAppInfoBean mAppInfoBean;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1253437530")) {
            iSurgeon.surgeon$dispatch("-1253437530", new Object[]{this});
            return;
        }
        try {
            if (AdcConfigManager.a.e("enable_adjust_tab_scene_height", true)) {
                AdcAppViewModel adcAppViewModel = (AdcAppViewModel) y.a(this, AdcAppViewModel.class);
                if ((adcAppViewModel == null || (mAppInfoBean = adcAppViewModel.getMAppInfoBean()) == null) ? false : mAppInfoBean.isTabScene()) {
                    View view = this.mAdcRootView;
                    View viewFindViewById = view != null ? view.findViewById(2131361952) : null;
                    if (viewFindViewById != null) {
                        viewFindViewById.setVisibility(0);
                    }
                }
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    private final void bindDetectTarget() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "735184066")) {
            iSurgeon.surgeon$dispatch("735184066", new Object[]{this});
            return;
        }
        as.c cVar = this.mPageView;
        l lVar = null;
        Object webview = cVar != null ? cVar.getWebview() : null;
        View view = webview instanceof View ? (View) webview : null;
        if (view != null) {
            try {
                if (WhiteDetectConfig.d.L()) {
                    b bVar = new b();
                    WhiteScreenDetectorV2 whiteScreenDetectorV2 = this.mWhiteDetector;
                    if (whiteScreenDetectorV2 != null) {
                        ViewGroup viewGroup = this.mRootView;
                        if (viewGroup == null) {
                            i.o("mRootView");
                            throw null;
                        }
                        whiteScreenDetectorV2.c(view, viewGroup, bVar);
                        lVar = l.a;
                    }
                } else {
                    WhiteScreenDetectorV2 whiteScreenDetectorV3 = this.mWhiteDetector;
                    if (whiteScreenDetectorV3 != null) {
                        ViewGroup viewGroup2 = this.mRootView;
                        if (viewGroup2 == null) {
                            i.o("mRootView");
                            throw null;
                        }
                        whiteScreenDetectorV3.c(view, viewGroup2, null);
                        lVar = l.a;
                    }
                }
                obj = Result.constructor-impl(lVar);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            Result.box-impl(obj);
        }
    }

    private final Handler getMMainHandler() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "445070121") ? (Handler) iSurgeon.surgeon$dispatch("445070121", new Object[]{this}) : (Handler) this.mMainHandler.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PageStatusDelegate getMPageStatusDelegate() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "10895867") ? (PageStatusDelegate) iSurgeon.surgeon$dispatch("10895867", new Object[]{this}) : (PageStatusDelegate) this.mPageStatusDelegate.getValue();
    }

    private final PullRefreshDelegate getMRefreshDelegate() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1396558002") ? (PullRefreshDelegate) iSurgeon.surgeon$dispatch("1396558002", new Object[]{this}) : (PullRefreshDelegate) this.mRefreshDelegate.getValue();
    }

    private final void initLazyLoad() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "930731113")) {
            iSurgeon.surgeon$dispatch("930731113", new Object[]{this});
            return;
        }
        c cVar = new c();
        mq.a aVar = new mq.a();
        aVar.a = this;
        aVar.b = cVar;
        VisibilityLifecycle visibilityLifecycle = getVisibilityLifecycle();
        if (visibilityLifecycle != null) {
            visibilityLifecycle.b(aVar);
        }
        this.lazyLoadDelegate = aVar;
    }

    private final ViewGroup onCreatePullLayout(ViewGroup rootView, PageModel pageModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "331955822")) {
            return (ViewGroup) iSurgeon.surgeon$dispatch("331955822", new Object[]{this, rootView, pageModel});
        }
        if (!pageModel.isEnableSoftPullRefresh() && !pageModel.isEnableHardPullRefresh()) {
            return null;
        }
        IPullRefreshLayout iPullRefreshLayoutA = ir.c.a().m().a(getContext());
        PullRefreshDelegate mRefreshDelegate = getMRefreshDelegate();
        i.e(iPullRefreshLayoutA, "pullRefreshLayout");
        as.c cVar = this.mPageView;
        mRefreshDelegate.h(pageModel, iPullRefreshLayoutA, this, cVar != null ? cVar.getWebview() : null);
        rootView.addView(iPullRefreshLayoutA.getView());
        ViewGroup view = iPullRefreshLayoutA.getView();
        view.setId(2131361955);
        return view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPageLoad$lambda$5(AdcPageFragment adcPageFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "49991809")) {
            iSurgeon.surgeon$dispatch("49991809", new Object[]{adcPageFragment});
            return;
        }
        i.f(adcPageFragment, "this$0");
        com.aliexpress.adc.ui.impl.c cVar = com.aliexpress.adc.ui.impl.c.a;
        cVar.a("onPageLoad 3");
        ViewGroup viewGroup = adcPageFragment.mRootView;
        if (viewGroup == null) {
            i.o("mRootView");
            throw null;
        }
        adcPageFragment.buildPage(viewGroup);
        adcPageFragment.bindDetectTarget();
        cVar.a("onPageLoad 4");
    }

    private final void registerVisibleObserver() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-965885582")) {
            iSurgeon.surgeon$dispatch("-965885582", new Object[]{this});
        } else {
            initLazyLoad();
            this.trackDelegate.g(new e());
        }
    }

    public boolean buildPage(@NotNull ViewGroup rootView) {
        PageModel pageModel;
        jq.c appController;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-204819875")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-204819875", new Object[]{this, rootView})).booleanValue();
        }
        i.f(rootView, "rootView");
        com.aliexpress.adc.ui.impl.c.a.a("buildPage 1");
        AdcPageViewModel adcPageViewModel = (AdcPageViewModel) y.a(this, AdcPageViewModel.class);
        if (adcPageViewModel == null || (pageModel = adcPageViewModel.getPageModel()) == null || !adcPageViewModel.isPageValid() || ((appController = getAppController()) == null && (appController = createAppController()) == null)) {
            return false;
        }
        as.c cVarB = new com.aliexpress.adc.webview.impl.page.a().c(appController).e(pageModel).d(this).f(getMonitorDelegate().g()).b();
        this.mPageView = cVarB;
        if (cVarB == null) {
            getMonitorDelegate().c(ErrorCode.ERROR_CONTAINER_RUNTIME.fromMsg("pageView is null"));
            return false;
        }
        View view = cVarB.getView();
        ViewGroup viewGroupOnCreatePullLayout = onCreatePullLayout(rootView, pageModel);
        if (viewGroupOnCreatePullLayout != null) {
            FrameLayout frameLayout = new FrameLayout(rootView.getContext());
            frameLayout.addView(view);
            viewGroupOnCreatePullLayout.addView(frameLayout);
        } else {
            rootView.addView(view);
        }
        getMPageStatusDelegate().j(cVarB.getWebview());
        return true;
    }

    @Override // xr.b
    @Nullable
    public String getCurrentUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1031655851")) {
            return (String) iSurgeon.surgeon$dispatch("-1031655851", new Object[]{this});
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getString("manifestUrl");
        }
        return null;
    }

    @NotNull
    public String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1196996562") ? (String) iSurgeon.surgeon$dispatch("-1196996562", new Object[]{this}) : this.trackDelegate.d();
    }

    @Override // com.aliexpress.adc.ui.base.BaseAdcAppFragment
    @Nullable
    public jq.d getPageModelLoadListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1662311184") ? (jq.d) iSurgeon.surgeon$dispatch("-1662311184", new Object[]{this}) : this;
    }

    @Override // xr.b
    @Nullable
    public as.c getPageView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-748649109") ? (as.c) iSurgeon.surgeon$dispatch("-748649109", new Object[]{this}) : this.mPageView;
    }

    @Nullable
    public String getSPM_A() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "488535913") ? (String) iSurgeon.surgeon$dispatch("488535913", new Object[]{this}) : this.spmTracker.m();
    }

    @NotNull
    public String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "699886826") ? (String) iSurgeon.surgeon$dispatch("699886826", new Object[]{this}) : this.spmTracker.n();
    }

    @NotNull
    public ke.g getSpmTracker() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1143913144") ? (ke.g) iSurgeon.surgeon$dispatch("1143913144", new Object[]{this}) : this.spmTracker;
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2142828774") ? ((Boolean) iSurgeon.surgeon$dispatch("2142828774", new Object[]{this})).booleanValue() : this.trackDelegate.f();
    }

    @Deprecated(message = "Deprecated in Java")
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1749049285")) {
            iSurgeon.surgeon$dispatch("1749049285", new Object[]{this, Integer.valueOf(requestCode), Integer.valueOf(resultCode), data});
            return;
        }
        as.c cVar = this.mPageView;
        if (cVar != null) {
            cVar.onActivityResult(requestCode, resultCode, data);
        }
    }

    public void onConfigurationChanged(@NotNull Configuration newConfig) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1662072358")) {
            iSurgeon.surgeon$dispatch("-1662072358", new Object[]{this, newConfig});
            return;
        }
        i.f(newConfig, "newConfig");
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(newConfig);
        as.c cVar = this.mPageView;
        if (cVar != null) {
            cVar.onConfigurationChange(newConfig);
        }
    }

    @Override // com.aliexpress.adc.ui.base.BaseAdcAppFragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-190220260")) {
            iSurgeon.surgeon$dispatch("-190220260", new Object[]{this, savedInstanceState});
            return;
        }
        registerVisibleObserver();
        super.onCreate(savedInstanceState);
        com.aliexpress.adc.ui.impl.c.a.a("onCreateFragment");
        com.aliexpress.adc.utils.d.n("onCreate " + this);
        VisibilityLifecycle visibilityLifecycle = getVisibilityLifecycle();
        i.e(visibilityLifecycle, "visibilityLifecycle");
        Lifecycle lifecycle = getLifecycle();
        i.e(lifecycle, "lifecycle");
        this.mWhiteDetector = new WhiteScreenDetectorV2(visibilityLifecycle, lifecycle);
        getMonitorDelegate().n(this.mWhiteDetector);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "588033512")) {
            return (View) iSurgeon.surgeon$dispatch("588033512", new Object[]{this, inflater, container, savedInstanceState});
        }
        i.f(inflater, "inflater");
        View viewInflate = inflater.inflate(2131558539, container, false);
        FrameLayout frameLayout = (FrameLayout) viewInflate.findViewById(2131363644);
        i.e(frameLayout, "rootView");
        this.mRootView = frameLayout;
        this.mAdcRootView = viewInflate;
        getMPageStatusDelegate().h();
        adaptiveTabScene();
        return viewInflate;
    }

    @Override // com.aliexpress.adc.ui.base.BaseAdcAppFragment
    public void onDestroyView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1416877047")) {
            iSurgeon.surgeon$dispatch("1416877047", new Object[]{this});
            return;
        }
        super.onDestroyView();
        getMonitorDelegate().j();
        getMMainHandler().removeCallbacksAndMessages(null);
        mq.a aVar = this.lazyLoadDelegate;
        if (aVar != null) {
            aVar.a();
        }
        getMPageStatusDelegate().i();
        jq.c appController = getAppController();
        if (appController != null) {
            appController.destroy();
        }
    }

    @Override // jq.d
    public void onPageLoad(@Nullable PageModel pageModel) {
        int i = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-472251440")) {
            iSurgeon.surgeon$dispatch("-472251440", new Object[]{this, pageModel});
            return;
        }
        com.aliexpress.adc.ui.impl.c cVar = com.aliexpress.adc.ui.impl.c.a;
        cVar.a("onPageLoad 1");
        if (pageModel == null) {
            getMonitorDelegate().c(ErrorCode.ERROR_CONTAINER_PREPARE.fromMsg("pageModel is null"));
            return;
        }
        cVar.a("webPageLoad");
        AdcPageViewModel adcPageViewModel = (AdcPageViewModel) y.a(this, AdcPageViewModel.class);
        if (adcPageViewModel == null) {
            com.aliexpress.adc.utils.d.l("onPageLoad , pageViewMode == null");
            return;
        }
        adcPageViewModel.setPageModel(pageModel);
        d dVar = new d();
        cVar.a("onPageLoad 2");
        TaskUtil.o(new u0(this, i), getMMainHandler(), dVar);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1989562165")) {
            iSurgeon.surgeon$dispatch("1989562165", new Object[]{this, view, savedInstanceState});
            return;
        }
        i.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        com.aliexpress.adc.utils.d.n("onViewCreated " + this);
        mq.a aVar = this.lazyLoadDelegate;
        if (aVar != null) {
            aVar.b();
        }
    }

    public void setPage(@Nullable String s) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1255055472")) {
            iSurgeon.surgeon$dispatch("1255055472", new Object[]{this, s});
            return;
        }
        super.setPage(s);
        if (s == null || TextUtils.isEmpty(s)) {
            return;
        }
        this.trackDelegate.i(s);
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
