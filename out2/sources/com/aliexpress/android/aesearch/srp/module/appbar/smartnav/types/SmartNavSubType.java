package com.aliexpress.android.aesearch.srp.module.appbar.smartnav.types;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/module/appbar/smartnav/types/SmartNavSubType;", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "protocolValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getProtocolValue", "()Ljava/lang/String;", "Companion", "a", "RESEARCH_NAV", "SMART_FILTER", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum SmartNavSubType {
    RESEARCH_NAV("research_nav"),
    SMART_FILTER("smart_filter");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    private final String protocolValue;

    /* JADX INFO: renamed from: com.aliexpress.android.aesearch.srp.module.appbar.smartnav.types.SmartNavSubType$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final SmartNavSubType a(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-809827894")) {
                return (SmartNavSubType) iSurgeon.surgeon$dispatch("-809827894", new Object[]{this, str});
            }
            for (SmartNavSubType smartNavSubType : SmartNavSubType.values()) {
                if (i.a(smartNavSubType.getProtocolValue(), str)) {
                    return smartNavSubType;
                }
            }
            return null;
        }
    }

    SmartNavSubType(String str) {
        this.protocolValue = str;
    }

    @NotNull
    public final String getProtocolValue() {
        return this.protocolValue;
    }
}
