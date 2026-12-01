package com.aliexpress.adc.ui.model.mvvm;

import androidx.lifecycle.e0;
import androidx.lifecycle.v0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.model.PageModel;
import com.aliexpress.adc.ui.model.bean.AdcPageStatusBean;
import com.aliexpress.adc.utils.d;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\nJ\u0017\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\u001c8\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010!R\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00040\u001c8\u0006¢\u0006\f\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010!R\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001c8\u0006¢\u0006\f\n\u0004\b&\u0010\u001f\u001a\u0004\b'\u0010!R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00110\u001c8\u0006¢\u0006\f\n\u0004\b(\u0010\u001f\u001a\u0004\b)\u0010!R\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00110\u001c8\u0006¢\u0006\f\n\u0004\b*\u0010\u001f\u001a\u0004\b+\u0010!¨\u0006,"}, d2 = {"Lcom/aliexpress/adc/ui/model/mvvm/AdcPageViewModel;", "Landroidx/lifecycle/v0;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "isPageValid", "()Z", "isLoading", "Lkotlin/l;", "setLoadingStatus", "(Z)V", InitSecurityBridge.BLANK_STRING, "progress", "updateLoadProgress", "(I)V", "isError", "setErrorStatus", InitSecurityBridge.BLANK_STRING, "title", "onReceivedTitle", "(Ljava/lang/String;)V", "Lcom/aliexpress/adc/manifest/model/PageModel;", "pageModel", "Lcom/aliexpress/adc/manifest/model/PageModel;", "getPageModel", "()Lcom/aliexpress/adc/manifest/model/PageModel;", "setPageModel", "(Lcom/aliexpress/adc/manifest/model/PageModel;)V", "Landroidx/lifecycle/e0;", "Lcom/aliexpress/adc/ui/model/bean/AdcPageStatusBean;", "pageStatusLiveData", "Landroidx/lifecycle/e0;", "getPageStatusLiveData", "()Landroidx/lifecycle/e0;", "refreshLiveData", "getRefreshLiveData", "enableRefreshLiveData", "getEnableRefreshLiveData", "refreshBackgroundColor", "getRefreshBackgroundColor", "refreshColorScheme", "getRefreshColorScheme", "receivedTitle", "getReceivedTitle", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AdcPageViewModel extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private PageModel pageModel;

    @NotNull
    private final e0<AdcPageStatusBean> pageStatusLiveData = new e0<>();

    @NotNull
    private final e0<Boolean> refreshLiveData = new e0<>();

    @NotNull
    private final e0<Boolean> enableRefreshLiveData = new e0<>();

    @NotNull
    private final e0<Integer> refreshBackgroundColor = new e0<>();

    @NotNull
    private final e0<String> refreshColorScheme = new e0<>();

    @NotNull
    private final e0<String> receivedTitle = new e0<>();

    @NotNull
    public final e0<Boolean> getEnableRefreshLiveData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "9504233") ? (e0) iSurgeon.surgeon$dispatch("9504233", new Object[]{this}) : this.enableRefreshLiveData;
    }

    @Nullable
    public final PageModel getPageModel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "576500542") ? (PageModel) iSurgeon.surgeon$dispatch("576500542", new Object[]{this}) : this.pageModel;
    }

    @NotNull
    public final e0<AdcPageStatusBean> getPageStatusLiveData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "607421626") ? (e0) iSurgeon.surgeon$dispatch("607421626", new Object[]{this}) : this.pageStatusLiveData;
    }

    @NotNull
    public final e0<String> getReceivedTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1243928206") ? (e0) iSurgeon.surgeon$dispatch("-1243928206", new Object[]{this}) : this.receivedTitle;
    }

    @NotNull
    public final e0<Integer> getRefreshBackgroundColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "923105725") ? (e0) iSurgeon.surgeon$dispatch("923105725", new Object[]{this}) : this.refreshBackgroundColor;
    }

    @NotNull
    public final e0<String> getRefreshColorScheme() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1305498640") ? (e0) iSurgeon.surgeon$dispatch("1305498640", new Object[]{this}) : this.refreshColorScheme;
    }

    @NotNull
    public final e0<Boolean> getRefreshLiveData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1314163884") ? (e0) iSurgeon.surgeon$dispatch("1314163884", new Object[]{this}) : this.refreshLiveData;
    }

    public final boolean isPageValid() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2097083496")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2097083496", new Object[]{this})).booleanValue();
        }
        return this.pageModel != null;
    }

    public final void onReceivedTitle(@Nullable String title) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-182745447")) {
            iSurgeon.surgeon$dispatch("-182745447", new Object[]{this, title});
        } else {
            this.receivedTitle.m(title);
        }
    }

    public final void setErrorStatus(boolean isError) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1667347401")) {
            iSurgeon.surgeon$dispatch("1667347401", new Object[]{this, Boolean.valueOf(isError)});
        } else {
            this.pageStatusLiveData.m(AdcPageStatusBean.INSTANCE.buildError(isError));
        }
    }

    public final void setLoadingStatus(boolean isLoading) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "321742333")) {
            iSurgeon.surgeon$dispatch("321742333", new Object[]{this, Boolean.valueOf(isLoading)});
            return;
        }
        d.v("setLoadingStatus, isLoading = " + isLoading);
        this.pageStatusLiveData.m(AdcPageStatusBean.INSTANCE.buildLoading(isLoading));
    }

    public final void setPageModel(@Nullable PageModel pageModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1811041508")) {
            iSurgeon.surgeon$dispatch("1811041508", new Object[]{this, pageModel});
        } else {
            this.pageModel = pageModel;
        }
    }

    public final void updateLoadProgress(int progress) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1109437636")) {
            iSurgeon.surgeon$dispatch("-1109437636", new Object[]{this, Integer.valueOf(progress)});
            return;
        }
        if (progress > 10) {
            AdcPageStatusBean adcPageStatusBean = (AdcPageStatusBean) this.pageStatusLiveData.d();
            if (adcPageStatusBean != null ? i.a(adcPageStatusBean.getShowLoading(), Boolean.TRUE) : false) {
                d.v("hide loading, updateLoadProgress progress: " + progress);
                this.pageStatusLiveData.m(AdcPageStatusBean.INSTANCE.buildDefault());
            }
        }
    }
}
