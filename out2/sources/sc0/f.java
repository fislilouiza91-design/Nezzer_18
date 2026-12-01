package sc0;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.aliexpress.common.apibase.exception.AeResultException;
import com.aliexpress.common.io.net.akita.exception.AkException;
import com.aliexpress.component.marketing.pojo.MarketingExchangeCoupon;
import com.aliexpress.framework.base.h;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.utils.Pack;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f extends h {
    public final Context a;
    public final String b;
    public final String c;
    public final HashMap d;
    public final a e;

    public interface a {
        void a();

        void m(String str);

        void n();

        void q();

        void v(boolean z, String str, BusinessResult businessResult);
    }

    public f(@NonNull a aVar, String str, String str2, Context context, @Nullable HashMap map) {
        super((cb0.b) null);
        this.e = aVar;
        this.b = str;
        this.c = str2;
        this.a = context;
        this.d = map;
    }

    public final void a() {
        this.e.a();
        rc0.d dVar = new rc0.d();
        hc.f fVar = new hc.f(6204);
        fVar.l(((h) this).taskManager).k(dVar).g(this);
        HashMap map = this.d;
        if (map != null && map.size() > 0) {
            Pack pack = new Pack();
            pack.put("seller_id", this.b);
            pack.put("product_id", this.c);
            for (Map.Entry entry : map.entrySet()) {
                pack.put((String) entry.getKey(), entry.getValue());
            }
            fVar.i(pack);
        }
        execute(fVar.f());
    }

    public final boolean handleEvent(eg0.a<?> aVar) {
        Context context;
        String str = aVar.name;
        str.getClass();
        if (str.equals("component.selectcoupon.getcoins") && (context = this.a) != null) {
            Nav.d(context).z("https://sale.aliexpress.com/coin_channel.htm?_immersiveMode=true&wx_navbar_hidden=true&wx_navbar_transparent=true");
        }
        return super.handleEvent(aVar);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x007d  */
    public final void onBusinessResultImpl(BusinessResult businessResult) {
        String str;
        if (businessResult.id != 6204) {
            return;
        }
        int i = businessResult.mResultCode;
        a aVar = this.e;
        boolean z = true;
        boolean z2 = false;
        if (i == 0) {
            MarketingExchangeCoupon marketingExchangeCoupon = (MarketingExchangeCoupon) businessResult.getData();
            if (marketingExchangeCoupon == null) {
                z = false;
            } else {
                String str2 = marketingExchangeCoupon.resultCode;
                if (str2 != null && marketingExchangeCoupon.resultFlag && str2.equals("SUCCESS")) {
                    aVar.m(marketingExchangeCoupon.resultMSG);
                    aVar.q();
                } else {
                    if (marketingExchangeCoupon.shoppingCouponCopy != null) {
                        aVar.n();
                        aVar.m(marketingExchangeCoupon.shoppingCouponCopy.failCoinsToast);
                    } else {
                        aVar.q();
                        aVar.m(marketingExchangeCoupon.resultMSG);
                    }
                    z = false;
                }
            }
            str = "success";
            z2 = z;
        } else if (i == 1) {
            aVar.q();
            aVar.m(com.aidc.immortal.a.a.getResources().getString(2131887848));
            GdmBaseException gdmBaseException = (AkException) businessResult.getData();
            if (gdmBaseException != null) {
                yg0.b.a("MARKETING_MODULE", "MarketingPopupFragment", gdmBaseException);
                if (gdmBaseException instanceof AeResultException) {
                    str = ((AeResultException) gdmBaseException).code;
                } else {
                    str = null;
                }
            } else {
                str = null;
            }
        } else {
            str = null;
        }
        aVar.v(z2, str, businessResult);
    }
}
