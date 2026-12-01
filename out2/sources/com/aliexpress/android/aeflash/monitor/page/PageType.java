package com.aliexpress.android.aeflash.monitor.page;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/aliexpress/android/aeflash/monitor/page/PageType;", InitSecurityBridge.BLANK_STRING, "<init>", "(Ljava/lang/String;I)V", InitSecurityBridge.BLANK_STRING, "shouldSkip", "()Z", "Companion", "a", "NATIVE", "WEEX", "H5", "LIGHTAPP", "DX", "ae-sre-flash_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public enum PageType {
    NATIVE,
    WEEX,
    H5,
    LIGHTAPP,
    DX;


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: com.aliexpress.android.aeflash.monitor.page.PageType$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final boolean a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2129043925")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-2129043925", new Object[]{this, null})).booleanValue();
            }
            return PageType.WEEX == null || PageType.H5 == null || PageType.LIGHTAPP == null;
        }
    }

    public final boolean shouldSkip() {
        return this == H5 || this == LIGHTAPP;
    }
}
