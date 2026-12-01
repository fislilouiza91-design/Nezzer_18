package com.aliexpress.adc.ui.model.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\n\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/aliexpress/adc/ui/model/bean/AdcPageStatusBean;", InitSecurityBridge.BLANK_STRING, "()V", "showError", InitSecurityBridge.BLANK_STRING, "getShowError", "()Ljava/lang/Boolean;", "setShowError", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "showLoading", "getShowLoading", "setShowLoading", "Companion", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AdcPageStatusBean {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private Boolean showError;

    @Nullable
    private Boolean showLoading;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0007¨\u0006\n"}, d2 = {"Lcom/aliexpress/adc/ui/model/bean/AdcPageStatusBean$Companion;", InitSecurityBridge.BLANK_STRING, "()V", "buildDefault", "Lcom/aliexpress/adc/ui/model/bean/AdcPageStatusBean;", "buildError", "showError", InitSecurityBridge.BLANK_STRING, "buildLoading", "showLoading", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final AdcPageStatusBean buildDefault() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1173588260")) {
                return (AdcPageStatusBean) iSurgeon.surgeon$dispatch("-1173588260", new Object[]{this});
            }
            AdcPageStatusBean adcPageStatusBean = new AdcPageStatusBean();
            Boolean bool = Boolean.FALSE;
            adcPageStatusBean.setShowLoading(bool);
            adcPageStatusBean.setShowError(bool);
            return adcPageStatusBean;
        }

        @NotNull
        public final AdcPageStatusBean buildError(boolean showError) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1407680329")) {
                return (AdcPageStatusBean) iSurgeon.surgeon$dispatch("1407680329", new Object[]{this, Boolean.valueOf(showError)});
            }
            AdcPageStatusBean adcPageStatusBean = new AdcPageStatusBean();
            adcPageStatusBean.setShowError(Boolean.valueOf(showError));
            return adcPageStatusBean;
        }

        @NotNull
        public final AdcPageStatusBean buildLoading(boolean showLoading) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1630612885")) {
                return (AdcPageStatusBean) iSurgeon.surgeon$dispatch("1630612885", new Object[]{this, Boolean.valueOf(showLoading)});
            }
            AdcPageStatusBean adcPageStatusBean = new AdcPageStatusBean();
            adcPageStatusBean.setShowLoading(Boolean.valueOf(showLoading));
            return adcPageStatusBean;
        }

        private Companion() {
        }
    }

    @Nullable
    public final Boolean getShowError() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2025260585") ? (Boolean) iSurgeon.surgeon$dispatch("-2025260585", new Object[]{this}) : this.showError;
    }

    @Nullable
    public final Boolean getShowLoading() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "633576419") ? (Boolean) iSurgeon.surgeon$dispatch("633576419", new Object[]{this}) : this.showLoading;
    }

    public final void setShowError(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-437640281")) {
            iSurgeon.surgeon$dispatch("-437640281", new Object[]{this, bool});
        } else {
            this.showError = bool;
        }
    }

    public final void setShowLoading(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1405274597")) {
            iSurgeon.surgeon$dispatch("-1405274597", new Object[]{this, bool});
        } else {
            this.showLoading = bool;
        }
    }
}
