package r50;

import com.alibaba.aliexpress.gundam.ocean.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.aliexpress.module.product.service.pojo.SkuAutoGetCouponResult;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import tg0.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001¨\u0006\u0003"}, d2 = {"Lr50/a;", "Lva0/a;", "Lcom/aliexpress/module/product/service/pojo/SkuAutoGetCouponResult;", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class a extends va0.a<SkuAutoGetCouponResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public a(@NotNull String str) {
        super(b.a());
        putRequest("scenario", "AssignSingleCoupon");
        if (e.q().g() != null) {
            putRequest("shipTo", e.q().g());
        }
        putRequest("umidTokenType", "SECURITY_TOKEN");
        putRequest("couponMetaList", str);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1307209786")) {
            iSurgeon.surgeon$dispatch("1307209786", new Object[]{this});
            return;
        }
        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
        if (baseInitApplication != null) {
            String strF = h.f(baseInitApplication);
            String strG = h.g(baseInitApplication);
            putRequest("umidToken", strF);
            putRequest("wua", strG);
        }
    }
}
