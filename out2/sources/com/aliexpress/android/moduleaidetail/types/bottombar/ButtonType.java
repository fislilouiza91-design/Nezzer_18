package com.aliexpress.android.moduleaidetail.types.bottombar;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0018\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019¨\u0006\u001a"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/types/bottombar/ButtonType;", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "wireName", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getWireName", "()Ljava/lang/String;", "Companion", "a", "AddToCart", "BuyNow", "RemindMe", "AddToCartMulti", "GroupBuyNow", "GroupBuyShare", "SkipPage", "FindSimilar", "Message", "Store", "WishList", "Cart", "ChoiceChannel", "Hidden", "Unknown", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum ButtonType {
    AddToCart("addToCart"),
    BuyNow("buyNow"),
    RemindMe("remindMe"),
    AddToCartMulti("addToCartMulti"),
    GroupBuyNow("groupBuyNow"),
    GroupBuyShare("groupBuyShare"),
    SkipPage("skipPage"),
    FindSimilar("findSimilar"),
    Message("message"),
    Store("store"),
    WishList("wishList"),
    Cart("cart"),
    ChoiceChannel("choiceChannel"),
    Hidden("hidden"),
    Unknown("unknown");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    private final String wireName;

    /* JADX INFO: renamed from: com.aliexpress.android.moduleaidetail.types.bottombar.ButtonType$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX WARN: Code duplicated, block: B:18:0x003c  */
        /* JADX WARN: Code duplicated, block: B:20:0x003f A[RETURN] */
        @NotNull
        public final ButtonType a(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "804290232")) {
                return (ButtonType) iSurgeon.surgeon$dispatch("804290232", new Object[]{this, str});
            }
            if (str == null || str.length() == 0) {
                return ButtonType.Unknown;
            }
            for (ButtonType buttonType : ButtonType.values()) {
                if (t.m(buttonType.getWireName(), str, true)) {
                    if (buttonType == null) {
                        return ButtonType.Unknown;
                    }
                    return buttonType;
                }
            }
            buttonType = null;
            if (buttonType == null) {
                return ButtonType.Unknown;
            }
            return buttonType;
        }
    }

    ButtonType(String str) {
        this.wireName = str;
    }

    @NotNull
    public final String getWireName() {
        return this.wireName;
    }
}
