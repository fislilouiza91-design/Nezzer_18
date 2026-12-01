package com.aliexpress.android.aesearch.srp.module.appbar.smartnav.types;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/module/appbar/smartnav/types/SmartNavSelectMode;", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "protocolValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getProtocolValue", "()Ljava/lang/String;", "Companion", "a", "SINGLE", "MULTI", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum SmartNavSelectMode {
    SINGLE("SINGLE"),
    MULTI("MULTI");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    private final String protocolValue;

    /* JADX INFO: renamed from: com.aliexpress.android.aesearch.srp.module.appbar.smartnav.types.SmartNavSelectMode$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX WARN: Code duplicated, block: B:14:0x0033  */
        /* JADX WARN: Code duplicated, block: B:16:0x0036 A[RETURN] */
        @NotNull
        public final SmartNavSelectMode a(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1168036898")) {
                return (SmartNavSelectMode) iSurgeon.surgeon$dispatch("-1168036898", new Object[]{this, str});
            }
            for (SmartNavSelectMode smartNavSelectMode : SmartNavSelectMode.values()) {
                if (i.a(smartNavSelectMode.getProtocolValue(), str)) {
                    if (smartNavSelectMode == null) {
                        return SmartNavSelectMode.SINGLE;
                    }
                    return smartNavSelectMode;
                }
            }
            smartNavSelectMode = null;
            if (smartNavSelectMode == null) {
                return SmartNavSelectMode.SINGLE;
            }
            return smartNavSelectMode;
        }
    }

    SmartNavSelectMode(String str) {
        this.protocolValue = str;
    }

    @NotNull
    public final String getProtocolValue() {
        return this.protocolValue;
    }
}
