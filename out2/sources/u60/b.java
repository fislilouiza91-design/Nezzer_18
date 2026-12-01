package u60;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel$requestShareBackCoupon$1;
import com.aliexpress.component.marketing.pojo.GetShareCouponResult;
import com.aliexpress.service.task.task.BusinessResult;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(b bVar, String str, AIProductDetailViewModel$requestShareBackCoupon$1 aIProductDetailViewModel$requestShareBackCoupon$1, BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-509686412")) {
            iSurgeon.surgeon$dispatch("-509686412", new Object[]{bVar, str, aIProductDetailViewModel$requestShareBackCoupon$1, businessResult});
            return;
        }
        i.f(bVar, "this$0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1936997043")) {
            iSurgeon2.surgeon$dispatch("-1936997043", new Object[]{bVar, businessResult, str, aIProductDetailViewModel$requestShareBackCoupon$1});
            return;
        }
        Integer numValueOf = businessResult != null ? Integer.valueOf(businessResult.mResultCode) : null;
        if (numValueOf == null || numValueOf.intValue() != 0) {
            if (numValueOf != null && numValueOf.intValue() == 1) {
                ke.i.u("ProductDetailGetShareCouponsTaskFailure", i0.g(new Pair[]{new Pair("code", String.valueOf(businessResult.mResultCode))}));
                return;
            }
            return;
        }
        Object data = businessResult.getData();
        GetShareCouponResult getShareCouponResult = data instanceof GetShareCouponResult ? (GetShareCouponResult) data : null;
        if (getShareCouponResult == null) {
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1796851735")) {
            iSurgeon3.surgeon$dispatch("1796851735", new Object[]{bVar, getShareCouponResult, str});
        } else {
            GetShareCouponResult.resultData resultdata = getShareCouponResult.data;
            List<GetShareCouponResult.resultData.ShareCouon> list = resultdata != null ? resultdata.respondRewards : null;
            if (list != null && !list.isEmpty()) {
                HashMap map = new HashMap();
                if (str != null) {
                    if (str.length() <= 0) {
                        str = null;
                    }
                    if (str != null) {
                        map.put("productId", str);
                    }
                }
                ke.i.u("detail_coupon_show", map);
            }
            int i = getShareCouponResult.code;
            if (i != 0) {
                ke.i.u("ProductDetailGetShareCouponsAPIError", i0.g(new Pair[]{new Pair("code", String.valueOf(i))}));
            }
        }
        aIProductDetailViewModel$requestShareBackCoupon$1.invoke(getShareCouponResult);
    }

    public final void b(@NotNull String str, @NotNull String str2, @Nullable final String str3, @NotNull final AIProductDetailViewModel$requestShareBackCoupon$1 aIProductDetailViewModel$requestShareBackCoupon$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2059557046")) {
            iSurgeon.surgeon$dispatch("2059557046", new Object[]{this, str, str2, str3, aIProductDetailViewModel$requestShareBackCoupon$1});
            return;
        }
        l50.a aVar = new l50.a();
        aVar.e();
        aVar.d("socialShare");
        aVar.b(str);
        aVar.c(str2);
        aVar.asyncRequest(new b61.b() { // from class: u60.a
            public final void onBusinessResult(BusinessResult businessResult) {
                b.a(this.a, str3, aIProductDetailViewModel$requestShareBackCoupon$1, businessResult);
            }
        });
    }
}
