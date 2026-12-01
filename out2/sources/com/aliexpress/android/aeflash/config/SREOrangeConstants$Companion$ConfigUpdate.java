package com.aliexpress.android.aeflash.config;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.android.aeflash.monitor.page.ActivitySizeController;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0003H&¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"com/aliexpress/android/aeflash/config/SREOrangeConstants$Companion$ConfigUpdate", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/android/aeflash/config/SREOrangeConstants$Companion$ConfigUpdate;", InitSecurityBridge.BLANK_STRING, "key", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", ManifestProperty.FetchType.CONFIG, "Lkotlin/l;", ManifestProperty.FetchType.UPDATE, "(Ljava/lang/String;)V", "Ljava/lang/String;", "getKey", "()Ljava/lang/String;", "EnableAcControl", "UpdateACControl", "UpdateUnderControlActivities", "UpdateIgnoreActivities", "ae-sre-flash_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public enum SREOrangeConstants$Companion$ConfigUpdate {
    EnableAcControl { // from class: com.aliexpress.android.aeflash.config.SREOrangeConstants$Companion$ConfigUpdate.EnableAcControl
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.aliexpress.android.aeflash.config.SREOrangeConstants$Companion$ConfigUpdate
        public void update(@NotNull String config) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1398989633")) {
                iSurgeon.surgeon$dispatch("1398989633", new Object[]{this, config});
            } else {
                i.f(config, ManifestProperty.FetchType.CONFIG);
                ActivitySizeController.a.b(Boolean.parseBoolean(config));
            }
        }
    },
    UpdateACControl { // from class: com.aliexpress.android.aeflash.config.SREOrangeConstants$Companion$ConfigUpdate.UpdateACControl
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.aliexpress.android.aeflash.config.SREOrangeConstants$Companion$ConfigUpdate
        public void update(@NotNull String config) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "439411175")) {
                iSurgeon.surgeon$dispatch("439411175", new Object[]{this, config});
            } else {
                i.f(config, ManifestProperty.FetchType.CONFIG);
                ActivitySizeController.a.j(config);
            }
        }
    },
    UpdateUnderControlActivities { // from class: com.aliexpress.android.aeflash.config.SREOrangeConstants$Companion$ConfigUpdate.UpdateUnderControlActivities
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.aliexpress.android.aeflash.config.SREOrangeConstants$Companion$ConfigUpdate
        public void update(@NotNull String config) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2113346250")) {
                iSurgeon.surgeon$dispatch("-2113346250", new Object[]{this, config});
            } else {
                i.f(config, ManifestProperty.FetchType.CONFIG);
                ActivitySizeController.a.k(config);
            }
        }
    },
    UpdateIgnoreActivities { // from class: com.aliexpress.android.aeflash.config.SREOrangeConstants$Companion$ConfigUpdate.UpdateIgnoreActivities
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.aliexpress.android.aeflash.config.SREOrangeConstants$Companion$ConfigUpdate
        public void update(@NotNull String config) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2136147049")) {
                iSurgeon.surgeon$dispatch("2136147049", new Object[]{this, config});
            } else {
                i.f(config, ManifestProperty.FetchType.CONFIG);
                ActivitySizeController.a.i(config);
            }
        }
    };


    @NotNull
    private final String key;

    /* synthetic */ SREOrangeConstants$Companion$ConfigUpdate(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    public abstract void update(@NotNull String config);

    SREOrangeConstants$Companion$ConfigUpdate(String str) {
        this.key = str;
    }
}
