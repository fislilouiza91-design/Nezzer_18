package com.aliexpress.android.placeorder.types.half;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/aliexpress/android/placeorder/types/half/SemiAddressCornerMode;", InitSecurityBridge.BLANK_STRING, "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "ALL", "TOP", "BOTTOM", "NONE", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum SemiAddressCornerMode {
    ALL,
    TOP,
    BOTTOM,
    NONE;


    @NotNull
    private static final String CODE_ALL = "all";

    @NotNull
    private static final String CODE_BOTTOM = "bottom";

    @NotNull
    private static final String CODE_NONE = "none";

    @NotNull
    private static final String CODE_TOP = "top";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: com.aliexpress.android.placeorder.types.half.SemiAddressCornerMode$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @NotNull
        public final SemiAddressCornerMode a(@Nullable String str) {
            String lowerCase;
            String string;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "250809878")) {
                return (SemiAddressCornerMode) iSurgeon.surgeon$dispatch("250809878", new Object[]{this, str});
            }
            if (str == null || (string = w.X(str).toString()) == null) {
                lowerCase = null;
            } else {
                lowerCase = string.toLowerCase(Locale.ROOT);
                i.e(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            }
            if (lowerCase != null) {
                switch (lowerCase.hashCode()) {
                    case -1383228885:
                        if (lowerCase.equals(SemiAddressCornerMode.CODE_BOTTOM)) {
                            return SemiAddressCornerMode.BOTTOM;
                        }
                        break;
                    case 96673:
                        if (lowerCase.equals(SemiAddressCornerMode.CODE_ALL)) {
                            return SemiAddressCornerMode.ALL;
                        }
                        break;
                    case 115029:
                        if (lowerCase.equals(SemiAddressCornerMode.CODE_TOP)) {
                            return SemiAddressCornerMode.TOP;
                        }
                        break;
                    case 3387192:
                        if (lowerCase.equals(SemiAddressCornerMode.CODE_NONE)) {
                            return SemiAddressCornerMode.NONE;
                        }
                        break;
                }
            }
            return SemiAddressCornerMode.NONE;
        }
    }
}
