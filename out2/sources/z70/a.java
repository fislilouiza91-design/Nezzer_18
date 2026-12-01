package z70;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.ui.OrderMergePaymentHolder$bindPayButton$1$1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();
    public static long b;

    public final synchronized void a(@NotNull OrderMergePaymentHolder$bindPayButton$1$1 orderMergePaymentHolder$bindPayButton$1$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1248269189")) {
            ((Boolean) iSurgeon.surgeon$dispatch("1248269189", new Object[]{this, orderMergePaymentHolder$bindPayButton$1$1})).getClass();
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - b <= 800) {
            return;
        }
        orderMergePaymentHolder$bindPayButton$1$1.invoke();
        b = jCurrentTimeMillis;
    }
}
