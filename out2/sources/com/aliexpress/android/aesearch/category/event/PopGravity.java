package com.aliexpress.android.aesearch.category.event;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/aliexpress/android/aesearch/category/event/PopGravity;", InitSecurityBridge.BLANK_STRING, "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "CENTER", "BOTTOM", "harness-ae-category_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum PopGravity {
    CENTER,
    BOTTOM;


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: com.aliexpress.android.aesearch.category.event.PopGravity$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final PopGravity a(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2057747991")) {
                return (PopGravity) iSurgeon.surgeon$dispatch("-2057747991", new Object[]{this, str});
            }
            return (str == null || !str.equalsIgnoreCase("CENTER")) ? PopGravity.BOTTOM : PopGravity.CENTER;
        }
    }
}
