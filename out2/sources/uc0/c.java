package uc0;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aliexpress.common.util.j;
import com.aliexpress.component.marketing.MarketingPopupFragment;
import com.aliexpress.component.marketing.pojo.MobileFixedDiscount;
import com.aliexpress.service.nav.Nav;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends uc0.a {
    public static final /* synthetic */ int j = 0;
    public final RelativeLayout e;
    public final TextView f;
    public final ImageView g;
    public final String h;
    public final String i;

    public class a implements View.OnClickListener {
        public final /* synthetic */ MobileFixedDiscount a;

        public a(MobileFixedDiscount mobileFixedDiscount) {
            this.a = mobileFixedDiscount;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Bundle bundleA = androidx.recyclerview.widget.c.a("scene_id", "010100");
            int i = c.j;
            c cVar = c.this;
            cVar.getClass();
            if (!TextUtils.isEmpty(null)) {
                bundleA.putString("cateId", null);
            }
            if (!TextUtils.isEmpty(cVar.h)) {
                bundleA.putString("pinProductIds", cVar.h);
            }
            bundleA.putString("priceBreak", "1");
            bundleA.putString("shopCartType", "awake_from_detail_page");
            if (!TextUtils.isEmpty(cVar.i)) {
                bundleA.putString("sellerId", cVar.i);
            }
            MobileFixedDiscount mobileFixedDiscount = this.a;
            HashMap<String, String> mapE = j.e(mobileFixedDiscount.collectLink);
            if (mapE != null && mapE.containsKey("campBannerText")) {
                bundleA.putString("campBannerText", mapE.get("campBannerText"));
            }
            StringBuilder sb = new StringBuilder();
            String str = mobileFixedDiscount.collectLink;
            if (mapE == null || !str.contains("?")) {
                cVar.a.J2("storediscounts", null);
                Nav.d(cVar.a.getActivity()).C(bundleA).z(mobileFixedDiscount.collectLink);
                return;
            }
            sb.append(str.substring(0, str.indexOf("?") + 1));
            for (Map.Entry<String, String> entry : mapE.entrySet()) {
                if (!entry.getKey().equals("campBannerText")) {
                    sb.append(((Object) entry.getKey()) + "=" + ((Object) entry.getValue()) + "&");
                }
            }
            cVar.a.J2("storediscounts", null);
            Nav.d(cVar.a.getActivity()).C(bundleA).z(sb.toString());
        }
    }

    public c(View view, MarketingPopupFragment marketingPopupFragment) {
        super(view, marketingPopupFragment);
        this.e = (RelativeLayout) view.findViewById(2131364655);
        this.f = (TextView) view.findViewById(2131367295);
        this.g = (ImageView) view.findViewById(2131364196);
        marketingPopupFragment.getClass();
        this.h = marketingPopupFragment.n;
        this.i = marketingPopupFragment.m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // uc0.a
    public final void S(pc0.a aVar) {
        String str;
        if (aVar.b == 3) {
            MobileFixedDiscount mobileFixedDiscount = (MobileFixedDiscount) aVar.a;
            if (mobileFixedDiscount != null && (str = mobileFixedDiscount.discountCopy) != null) {
                this.f.setText(str);
            }
            ImageView imageView = this.g;
            if (mobileFixedDiscount == null || TextUtils.isEmpty(mobileFixedDiscount.collectLink)) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.e.setOnClickListener(new a(mobileFixedDiscount));
            }
            this.a.K2("StoreDiscountExposure", null);
        }
    }
}
