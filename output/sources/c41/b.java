package c41;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.data.PublicAccountId;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmStatic
    @Nullable
    public static final String a(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "904800809")) {
            return (String) iSurgeon.surgeon$dispatch("904800809", new Object[]{str});
        }
        if (str != null && str.length() != 0) {
            if (i.a(str, "04")) {
                return PublicAccountId.PROMOTIONS;
            }
            if (i.a(str, "05")) {
                return PublicAccountId.ORDERS;
            }
        }
        return null;
    }
}
