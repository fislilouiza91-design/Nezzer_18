package com.aliexpress.android.aehome.modules.topBar.types;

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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/aliexpress/android/aehome/modules/topBar/types/TopBarItemType;", InitSecurityBridge.BLANK_STRING, "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "COIN", "PIG", "ae-home-harness_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum TopBarItemType {
    COIN,
    PIG;


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: com.aliexpress.android.aehome.modules.topBar.types.TopBarItemType$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final TopBarItemType a(@Nullable String str) {
            String string;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-430292221")) {
                return (TopBarItemType) iSurgeon.surgeon$dispatch("-430292221", new Object[]{this, str});
            }
            if (str == null || (string = w.X(str).toString()) == null) {
                return null;
            }
            String lowerCase = string.toLowerCase(Locale.ROOT);
            i.e(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            if (lowerCase.equals("coin")) {
                return TopBarItemType.COIN;
            }
            if (lowerCase.equals("pig")) {
                return TopBarItemType.PIG;
            }
            return null;
        }
    }
}
