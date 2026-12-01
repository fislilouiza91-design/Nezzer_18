package com.aliexpress.component.countrypickerv2;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 \u00182\u00020\u0001:\u0002\u0019\u001aB\t\b\u0012¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048F@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\f\u001a\u0004\u0018\u00010\u000b8F@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0012\u001a\u0004\u0018\u00010\u00048F@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0006\u001a\u0004\b\u0013\u0010\b\"\u0004\b\u0014\u0010\nR$\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0016\u0010\b\"\u0004\b\u0017\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/aliexpress/component/countrypickerv2/CyPrCtPickerV2ResultParams;", "Ljava/io/Serializable;", "<init>", "()V", "", "type", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "Lcom/aliexpress/component/countrypickerv2/SelectedAddress;", "selectedAddress", "Lcom/aliexpress/component/countrypickerv2/SelectedAddress;", "getSelectedAddress", "()Lcom/aliexpress/component/countrypickerv2/SelectedAddress;", "setSelectedAddress", "(Lcom/aliexpress/component/countrypickerv2/SelectedAddress;)V", "echo", "getEcho", "setEcho", "postCode", "getPostCode", "setPostCode", "Companion", "a", "b", "library_release"}, k = 1, mv = {1, 4, 0})
public final class CyPrCtPickerV2ResultParams implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TYPE_NORMAL = "normal";

    @NotNull
    public static final String TYPE_OTHER = "other";

    @NotNull
    public static final String TYPE_SKIP = "skip";

    @Nullable
    private String echo;

    @Nullable
    private String postCode;

    @Nullable
    private SelectedAddress selectedAddress;

    @Nullable
    private String type;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final CyPrCtPickerV2ResultParams f26046a = new CyPrCtPickerV2ResultParams(null);

        @NotNull
        public final CyPrCtPickerV2ResultParams a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-178682978") ? (CyPrCtPickerV2ResultParams) iSurgeon.surgeon$dispatch("-178682978", new Object[]{this}) : this.f26046a;
        }

        @NotNull
        public final a b(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-999969384")) {
                return (a) iSurgeon.surgeon$dispatch("-999969384", new Object[]{this, str});
            }
            this.f26046a.setEcho(str);
            return this;
        }

        @NotNull
        public final void c(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1828378352")) {
            } else {
                this.f26046a.setPostCode(str);
            }
        }

        @NotNull
        public final void d(@Nullable SelectedAddress selectedAddress) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1957753420")) {
            } else {
                this.f26046a.setSelectedAddress(selectedAddress);
            }
        }

        @NotNull
        public final a e(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "102786851")) {
                return (a) iSurgeon.surgeon$dispatch("102786851", new Object[]{this, str});
            }
            this.f26046a.setType(str);
            return this;
        }
    }

    public /* synthetic */ CyPrCtPickerV2ResultParams(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Nullable
    public final String getEcho() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "592948689") ? (String) iSurgeon.surgeon$dispatch("592948689", new Object[]{this}) : this.echo;
    }

    @Nullable
    public final String getPostCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "210633177") ? (String) iSurgeon.surgeon$dispatch("210633177", new Object[]{this}) : this.postCode;
    }

    @Nullable
    public final SelectedAddress getSelectedAddress() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "868893407") ? (SelectedAddress) iSurgeon.surgeon$dispatch("868893407", new Object[]{this}) : this.selectedAddress;
    }

    @Nullable
    public final String getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-35228058") ? (String) iSurgeon.surgeon$dispatch("-35228058", new Object[]{this}) : this.type;
    }

    public final void setEcho(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "908783405")) {
            iSurgeon.surgeon$dispatch("908783405", new Object[]{this, str});
        } else {
            this.echo = str;
        }
    }

    public final void setPostCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1942633947")) {
            iSurgeon.surgeon$dispatch("-1942633947", new Object[]{this, str});
        } else {
            this.postCode = str;
        }
    }

    public final void setSelectedAddress(@Nullable SelectedAddress selectedAddress) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1077595025")) {
            iSurgeon.surgeon$dispatch("-1077595025", new Object[]{this, selectedAddress});
        } else {
            this.selectedAddress = selectedAddress;
        }
    }

    public final void setType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1384826568")) {
            iSurgeon.surgeon$dispatch("-1384826568", new Object[]{this, str});
        } else {
            this.type = str;
        }
    }

    private CyPrCtPickerV2ResultParams() {
    }
}
