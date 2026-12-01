package l50;

import android.text.TextUtils;
import com.alibaba.aliexpress.gundam.ocean.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.marketing.pojo.GetShareCouponResult;
import kc.c;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Ll50/a;", "Lva0/a;", "Lcom/aliexpress/component/marketing/pojo/GetShareCouponResult;", "<init>", "()V", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class a extends va0.a<GetShareCouponResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public a() {
        super(b.a);
        putRequest("umidToken", h.f(com.aidc.immortal.a.a));
        putRequest("wua", c.d());
        putRequest("channel", "Mobile");
    }

    public final void b(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1940048617")) {
            iSurgeon.surgeon$dispatch("1940048617", new Object[]{this, str});
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            putRequest("sellerId", str);
        }
    }

    public final void c(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1346452317")) {
            iSurgeon.surgeon$dispatch("-1346452317", new Object[]{this, str});
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            putRequest("spreadCode", str);
        }
    }

    public final void d(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-917068426")) {
            iSurgeon.surgeon$dispatch("-917068426", new Object[]{this, "socialShare"});
        } else {
            if (TextUtils.isEmpty("socialShare")) {
                return;
            }
            putRequest("spreadType", "socialShare");
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1172024594")) {
            iSurgeon.surgeon$dispatch("-1172024594", new Object[]{this, "ProductDetail"});
        } else {
            if (TextUtils.isEmpty("ProductDetail")) {
                return;
            }
            putRequest("srcBizType", "ProductDetail");
        }
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1632518012")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1632518012", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
