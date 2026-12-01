package nk;

import com.alibaba.global.payment.sdk.pojo.NavToolbarData;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.global.payment.AEGlobalPaymentActivity;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public interface b extends c {

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static void a(@NotNull AEGlobalPaymentActivity aEGlobalPaymentActivity, @Nullable String str, @Nullable NavToolbarData navToolbarData) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "851593897")) {
                iSurgeon.surgeon$dispatch("851593897", new Object[]{aEGlobalPaymentActivity, str, navToolbarData});
            } else {
                c.a.a(aEGlobalPaymentActivity, str, navToolbarData);
            }
        }
    }

    void showLossTipDialog(@NotNull String str, @Nullable kv1.a<l> aVar);
}
