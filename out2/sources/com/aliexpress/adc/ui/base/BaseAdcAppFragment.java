package com.aliexpress.adc.ui.base;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestManager;
import com.aliexpress.adc.monitor.MonitorDelegate;
import com.aliexpress.adc.sdk.monitor.ErrorCode;
import com.aliexpress.adc.ui.impl.c;
import com.aliexpress.adc.ui.model.bean.AdcAppInfoBean;
import com.aliexpress.adc.ui.model.bean.AdcStatusBarBean;
import com.aliexpress.adc.ui.model.mvvm.AdcAppViewModel;
import com.aliexpress.adc.ui.model.observer.AppStatusBarObserver;
import com.aliexpress.adc.ui.model.observer.ObserverManager;
import com.aliexpress.adc.utils.d;
import com.aliexpress.adc.utils.y;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.e;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tf0.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\b\u0010\u0003J\u0019\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0016\u0010\u0015J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0014¢\u0006\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010!\u001a\u00020 8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/aliexpress/adc/ui/base/BaseAdcAppFragment;", "Ltf0/b;", "<init>", "()V", "Lkotlin/l;", "initObserver", "registerObserver", "bindUI", "onBindUI", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "bundle", InitSecurityBridge.BLANK_STRING, "isRebuild", "parserData", "(Landroid/os/Bundle;Z)V", "onDestroyView", "Ljq/c;", "getAppController", "()Ljq/c;", "createAppController", "Ljq/d;", "getPageModelLoadListener", "()Ljq/d;", "Lcom/aliexpress/adc/ui/model/observer/ObserverManager;", "observerMapAdapter$delegate", "Lkotlin/e;", "getObserverMapAdapter", "()Lcom/aliexpress/adc/ui/model/observer/ObserverManager;", "observerMapAdapter", "Lcom/aliexpress/adc/monitor/MonitorDelegate;", "monitorDelegate", "Lcom/aliexpress/adc/monitor/MonitorDelegate;", "getMonitorDelegate", "()Lcom/aliexpress/adc/monitor/MonitorDelegate;", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class BaseAdcAppFragment extends b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: observerMapAdapter$delegate, reason: from kotlin metadata */
    @NotNull
    private final e observerMapAdapter = f.b(new a<ObserverManager>() { // from class: com.aliexpress.adc.ui.base.BaseAdcAppFragment$observerMapAdapter$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final ObserverManager m44invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2103310095") ? (ObserverManager) iSurgeon.surgeon$dispatch("-2103310095", new Object[]{this}) : new ObserverManager();
        }
    });

    @NotNull
    private final MonitorDelegate monitorDelegate = new MonitorDelegate(this);

    private final ObserverManager getObserverMapAdapter() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-764630149") ? (ObserverManager) iSurgeon.surgeon$dispatch("-764630149", new Object[]{this}) : (ObserverManager) this.observerMapAdapter.getValue();
    }

    private final void initObserver() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "491769820")) {
            iSurgeon.surgeon$dispatch("491769820", new Object[]{this});
        } else {
            registerObserver();
            getObserverMapAdapter().observe();
        }
    }

    private final void registerObserver() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1590066665")) {
            iSurgeon.surgeon$dispatch("1590066665", new Object[]{this});
        } else {
            getObserverMapAdapter().registerObserver(new AppStatusBarObserver(this));
        }
    }

    public final void bindUI() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1796997583")) {
            iSurgeon.surgeon$dispatch("-1796997583", new Object[]{this});
            return;
        }
        onBindUI();
        c cVar = c.a;
        cVar.a("onBindUI");
        jq.c appController = getAppController();
        if (appController == null) {
            appController = createAppController();
        }
        cVar.a("bindUI init AppController");
        if (appController == null) {
            d.k(new Throwable("appController is null"));
            this.monitorDelegate.c(ErrorCode.ERROR_CONTAINER_PREPARE.fromMsg("appController is null"));
        } else {
            this.monitorDelegate.m(appController.d());
        }
        cVar.a("bindFragment start");
        if (appController != null) {
            appController.a(this, getPageModelLoadListener());
        }
        cVar.a("bindFragment end");
    }

    @Nullable
    public final jq.c createAppController() {
        AdcAppInfoBean mAppInfoBean;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1592129547")) {
            return (jq.c) iSurgeon.surgeon$dispatch("-1592129547", new Object[]{this});
        }
        AdcAppViewModel adcAppViewModel = (AdcAppViewModel) y.a(this, AdcAppViewModel.class);
        if (adcAppViewModel == null || (mAppInfoBean = adcAppViewModel.getMAppInfoBean()) == null) {
            return null;
        }
        try {
            int manifestUrlHashCode = mAppInfoBean.getManifestUrlHashCode();
            String manifestUrl = mAppInfoBean.getManifestUrl();
            Uri originUri = mAppInfoBean.getOriginUri();
            if (mAppInfoBean.isInvalidManifestCode()) {
                manifestUrlHashCode = ManifestManager.c.b().k(originUri, manifestUrl);
                mAppInfoBean.setManifestUrlHashCode(manifestUrlHashCode);
            }
            jq.c cVarA = jq.a.a(manifestUrl, originUri, manifestUrlHashCode, true);
            mAppInfoBean.setAppControllerId(cVarA.c());
            return cVarA;
        } catch (Throwable th) {
            Throwable thA = s6.a.a(th);
            if (thA == null) {
                return null;
            }
            this.monitorDelegate.c(ErrorCode.ERROR_CONTAINER_PREPARE.fromMsg(String.valueOf(thA)));
            d.k(thA);
            return null;
        }
    }

    @Nullable
    public final jq.c getAppController() {
        AdcAppInfoBean mAppInfoBean;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "733662113")) {
            return (jq.c) iSurgeon.surgeon$dispatch("733662113", new Object[]{this});
        }
        AdcAppViewModel adcAppViewModel = (AdcAppViewModel) y.a(this, AdcAppViewModel.class);
        if (adcAppViewModel == null || (mAppInfoBean = adcAppViewModel.getMAppInfoBean()) == null) {
            return null;
        }
        return jq.b.a.a(mAppInfoBean.getAppControllerId());
    }

    @NotNull
    public final MonitorDelegate getMonitorDelegate() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1816739936") ? (MonitorDelegate) iSurgeon.surgeon$dispatch("1816739936", new Object[]{this}) : this.monitorDelegate;
    }

    @Nullable
    public jq.d getPageModelLoadListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1873298047")) {
            return (jq.d) iSurgeon.surgeon$dispatch("-1873298047", new Object[]{this});
        }
        return null;
    }

    public void onBindUI() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "664990674")) {
            iSurgeon.surgeon$dispatch("664990674", new Object[]{this});
        }
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1536313069")) {
            iSurgeon.surgeon$dispatch("1536313069", new Object[]{this, savedInstanceState});
            return;
        }
        super.onCreate(savedInstanceState);
        initObserver();
        Bundle arguments = getArguments();
        if (arguments != null) {
            try {
                parserData(arguments, savedInstanceState != null);
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                d.k(th2);
            }
            Result.box-impl(obj);
        }
    }

    public void onDestroyView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-613583736")) {
            iSurgeon.surgeon$dispatch("-613583736", new Object[]{this});
        } else {
            super/*androidx.fragment.app.Fragment*/.onDestroyView();
            getObserverMapAdapter().destroy();
        }
    }

    public void parserData(@NotNull Bundle bundle, boolean isRebuild) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1551102503")) {
            iSurgeon.surgeon$dispatch("-1551102503", new Object[]{this, bundle, Boolean.valueOf(isRebuild)});
            return;
        }
        i.f(bundle, "bundle");
        String string = bundle.getString("manifestUrl");
        if (string == null || TextUtils.isEmpty(string)) {
            this.monitorDelegate.c(ErrorCode.ERROR_CONTAINER_PREPARE.fromMsg("url is empty"));
            return;
        }
        AdcAppInfoBean adcAppInfoBean = new AdcAppInfoBean(string);
        adcAppInfoBean.setManifestUrlHashCode(bundle.getInt("manifest_uri_hashcode", -1));
        adcAppInfoBean.setAppControllerId(bundle.getLong("AppControllerInstanceId", -1L));
        Uri originUri = adcAppInfoBean.getOriginUri();
        AdcAppViewModel adcAppViewModel = (AdcAppViewModel) y.a(this, AdcAppViewModel.class);
        if (adcAppViewModel != null) {
            AdcStatusBarBean adcStatusBarBeanInitFromUrl = AdcStatusBarBean.INSTANCE.initFromUrl(originUri);
            adcAppViewModel.getMStatusBarLiveData().m(adcStatusBarBeanInitFromUrl);
            adcAppInfoBean.setNavigationBarHidden(adcStatusBarBeanInitFromUrl.getMNavigationHide());
            adcAppViewModel.setMAppInfoBean(adcAppInfoBean);
            AdcAppInfoBean mAppInfoBean = adcAppViewModel.getMAppInfoBean();
            if (mAppInfoBean == null) {
                return;
            }
            mAppInfoBean.setPageRebuild(isRebuild);
        }
    }
}
