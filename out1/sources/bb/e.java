package bb;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.x;
import java.util.LinkedHashSet;
import kotlin.collections.y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f4536a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final LinkedHashSet f4537b;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final boolean a(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2137728817")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-2137728817", new Object[]{this, str})).booleanValue();
            }
            if (x.c(str)) {
                return false;
            }
            return y.A(e.f4537b, str);
        }
    }

    static {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        f4537b = linkedHashSet;
        linkedHashSet.add("appJustForYouNew");
        linkedHashSet.add("appShoppingCartRecommend");
        linkedHashSet.add("appMyAeRecommend");
        linkedHashSet.add("appDetailPlatformRecommend");
        linkedHashSet.add("appOrderListRecommend");
        linkedHashSet.add("appOrderCompletedRecommend");
        linkedHashSet.add("appOrderRefundRecommend");
        linkedHashSet.add("appOrderReviewRecommend");
        linkedHashSet.add("appPaySuccessRecommend");
        linkedHashSet.add("appPaymentResultRecommend");
        linkedHashSet.add("appShippedRecommend");
        linkedHashSet.add("appOrderDetailRecommend");
        linkedHashSet.add("appAwaitingShipmentRecommend");
        linkedHashSet.add("appTrackingRecommend");
        linkedHashSet.add("appAwaitingPaymentRecommend");
    }
}
