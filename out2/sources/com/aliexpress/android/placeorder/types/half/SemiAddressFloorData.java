package com.aliexpress.android.placeorder.types.half;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR*\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\b\"\u0004\b\u001b\u0010\n¨\u0006\u001e"}, d2 = {"Lcom/aliexpress/android/placeorder/types/half/SemiAddressFloorData;", "Ljava/io/Serializable;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "cornerMode", "getCornerMode", "setCornerMode", "bottomDividerUrl", "getBottomDividerUrl", "setBottomDividerUrl", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/android/placeorder/types/half/SemiAddressItem;", "addresses", "Ljava/util/List;", "getAddresses", "()Ljava/util/List;", "setAddresses", "(Ljava/util/List;)V", "targetAddressLanguage", "getTargetAddressLanguage", "setTargetAddressLanguage", "Companion", "a", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SemiAddressFloorData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String COMP_NAME = "aeg_detail_semi_address_checkout_std";

    @Nullable
    private List<SemiAddressItem> addresses;

    @Nullable
    private String bottomDividerUrl;

    @Nullable
    private String cornerMode;

    @Nullable
    private String targetAddressLanguage;

    @Nullable
    private String title;

    @Nullable
    public final List<SemiAddressItem> getAddresses() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-926873364") ? (List) iSurgeon.surgeon$dispatch("-926873364", new Object[]{this}) : this.addresses;
    }

    @Nullable
    public final String getBottomDividerUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1785937196") ? (String) iSurgeon.surgeon$dispatch("-1785937196", new Object[]{this}) : this.bottomDividerUrl;
    }

    @Nullable
    public final String getCornerMode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-864663349") ? (String) iSurgeon.surgeon$dispatch("-864663349", new Object[]{this}) : this.cornerMode;
    }

    @Nullable
    public final String getTargetAddressLanguage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "537031038") ? (String) iSurgeon.surgeon$dispatch("537031038", new Object[]{this}) : this.targetAddressLanguage;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1196151227") ? (String) iSurgeon.surgeon$dispatch("1196151227", new Object[]{this}) : this.title;
    }

    public final void setAddresses(@Nullable List<SemiAddressItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "620989944")) {
            iSurgeon.surgeon$dispatch("620989944", new Object[]{this, list});
        } else {
            this.addresses = list;
        }
    }

    public final void setBottomDividerUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-701272950")) {
            iSurgeon.surgeon$dispatch("-701272950", new Object[]{this, str});
        } else {
            this.bottomDividerUrl = str;
        }
    }

    public final void setCornerMode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1150323827")) {
            iSurgeon.surgeon$dispatch("1150323827", new Object[]{this, str});
        } else {
            this.cornerMode = str;
        }
    }

    public final void setTargetAddressLanguage(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-996841800")) {
            iSurgeon.surgeon$dispatch("-996841800", new Object[]{this, str});
        } else {
            this.targetAddressLanguage = str;
        }
    }

    public final void setTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "917349915")) {
            iSurgeon.surgeon$dispatch("917349915", new Object[]{this, str});
        } else {
            this.title = str;
        }
    }
}
