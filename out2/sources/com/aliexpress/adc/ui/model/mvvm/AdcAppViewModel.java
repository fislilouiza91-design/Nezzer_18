package com.aliexpress.adc.ui.model.mvvm;

import androidx.lifecycle.e0;
import androidx.lifecycle.v0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.ui.model.bean.AdcAppInfoBean;
import com.aliexpress.adc.ui.model.bean.AdcStatusBarBean;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import jq.b;
import jq.c;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\u0003R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/aliexpress/adc/ui/model/mvvm/AdcAppViewModel;", "Landroidx/lifecycle/v0;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "isFragment", "()Z", "Lkotlin/l;", "onCleared", "Landroidx/lifecycle/e0;", "Lcom/aliexpress/adc/ui/model/bean/AdcStatusBarBean;", "mStatusBarLiveData", "Landroidx/lifecycle/e0;", "getMStatusBarLiveData", "()Landroidx/lifecycle/e0;", "Lcom/aliexpress/adc/ui/model/bean/AdcAppInfoBean;", "mAppInfoBean", "Lcom/aliexpress/adc/ui/model/bean/AdcAppInfoBean;", "getMAppInfoBean", "()Lcom/aliexpress/adc/ui/model/bean/AdcAppInfoBean;", "setMAppInfoBean", "(Lcom/aliexpress/adc/ui/model/bean/AdcAppInfoBean;)V", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AdcAppViewModel extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private AdcAppInfoBean mAppInfoBean;

    @NotNull
    private final e0<AdcStatusBarBean> mStatusBarLiveData = new e0<>();

    @Nullable
    public final AdcAppInfoBean getMAppInfoBean() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2068168981") ? (AdcAppInfoBean) iSurgeon.surgeon$dispatch("-2068168981", new Object[]{this}) : this.mAppInfoBean;
    }

    @NotNull
    public final e0<AdcStatusBarBean> getMStatusBarLiveData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1434743575") ? (e0) iSurgeon.surgeon$dispatch("1434743575", new Object[]{this}) : this.mStatusBarLiveData;
    }

    public final boolean isFragment() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "628329623")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("628329623", new Object[]{this})).booleanValue();
        }
        AdcAppInfoBean adcAppInfoBean = this.mAppInfoBean;
        if (adcAppInfoBean != null) {
            return adcAppInfoBean.isFragment();
        }
        return false;
    }

    public void onCleared() {
        c cVarA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1943588752")) {
            iSurgeon.surgeon$dispatch("1943588752", new Object[]{this});
            return;
        }
        AdcAppInfoBean adcAppInfoBean = this.mAppInfoBean;
        if (adcAppInfoBean == null || (cVarA = b.a.a(adcAppInfoBean.getAppControllerId())) == null) {
            return;
        }
        cVarA.destroy();
    }

    public final void setMAppInfoBean(@Nullable AdcAppInfoBean adcAppInfoBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-909451523")) {
            iSurgeon.surgeon$dispatch("-909451523", new Object[]{this, adcAppInfoBean});
        } else {
            this.mAppInfoBean = adcAppInfoBean;
        }
    }
}
