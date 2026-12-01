package com.aliexpress.android.aeaicart.types.collectbill;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/aliexpress/android/aeaicart/types/collectbill/CollectBillEntryType;", InitSecurityBridge.BLANK_STRING, "Ljava/io/Serializable;", InitSecurityBridge.BLANK_STRING, "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getRawValue", "()Ljava/lang/String;", "Companion", "a", "ACTIVITY", "HOME_PAGE", "DETAIL_PAGE", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum CollectBillEntryType implements Serializable {
    ACTIVITY("awake_new_shopcart_activity"),
    HOME_PAGE("awake_home_page_shopcart"),
    DETAIL_PAGE("awake_from_detail_page");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    private final String rawValue;

    /* JADX INFO: renamed from: com.aliexpress.android.aeaicart.types.collectbill.CollectBillEntryType$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX WARN: Code duplicated, block: B:14:0x0033  */
        /* JADX WARN: Code duplicated, block: B:16:0x0036 A[RETURN] */
        @NotNull
        public final CollectBillEntryType a(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1092662096")) {
                return (CollectBillEntryType) iSurgeon.surgeon$dispatch("-1092662096", new Object[]{this, str});
            }
            for (CollectBillEntryType collectBillEntryType : CollectBillEntryType.values()) {
                if (i.a(collectBillEntryType.getRawValue(), str)) {
                    if (collectBillEntryType == null) {
                        return CollectBillEntryType.DETAIL_PAGE;
                    }
                    return collectBillEntryType;
                }
            }
            collectBillEntryType = null;
            if (collectBillEntryType == null) {
                return CollectBillEntryType.DETAIL_PAGE;
            }
            return collectBillEntryType;
        }
    }

    CollectBillEntryType(String str) {
        this.rawValue = str;
    }

    @NotNull
    public final String getRawValue() {
        return this.rawValue;
    }
}
