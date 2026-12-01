package uc0;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.component.marketing.MarketingPopupFragment;
import com.aliexpress.component.marketing.pojo.MobileExchangeShoppingCoupon;
import com.aliexpress.framework.widget.IconView;
import com.aliexpress.service.task.task.BusinessResult;
import java.text.DateFormat;
import java.text.MessageFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.TimeZone;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i extends a implements View.OnClickListener, sc0.f.a {
    public final TextView e;
    public final TextView f;
    public final TextView g;
    public final TextView h;
    public final TextView i;
    public final TextView j;
    public final TextView k;
    public final TextView l;
    public final TextView m;
    public final TextView n;
    public final IconView o;
    public final ProgressBar p;
    public final ViewGroup q;
    public final CardView r;
    public final ViewGroup s;
    public final sc0.f t;
    public MobileExchangeShoppingCoupon u;

    public i(View view, MarketingPopupFragment marketingPopupFragment) {
        super(view, marketingPopupFragment);
        this.u = null;
        this.g = (TextView) view.findViewById(2131367232);
        this.i = (TextView) view.findViewById(2131368083);
        ((TextView) view.findViewById(2131367435)).setOnClickListener(new com.aliexpress.component.ahe.view.widgets.i(this, 4));
        this.j = (TextView) view.findViewById(2131367187);
        this.h = (TextView) view.findViewById(2131367744);
        this.k = (TextView) view.findViewById(2131368262);
        this.o = view.findViewById(2131363866);
        this.l = (TextView) view.findViewById(2131367240);
        this.m = (TextView) view.findViewById(2131367242);
        this.n = (TextView) view.findViewById(2131363001);
        this.f = (TextView) view.findViewById(2131367116);
        this.e = (TextView) view.findViewById(2131367117);
        this.p = (ProgressBar) view.findViewById(2131365347);
        ViewGroup viewGroup = (ViewGroup) view.findViewById(2131365915);
        this.q = viewGroup;
        CardView cardViewFindViewById = view.findViewById(2131363033);
        this.r = cardViewFindViewById;
        this.s = (ViewGroup) view.findViewById(2131364628);
        viewGroup.setOnClickListener(this);
        cardViewFindViewById.setOnClickListener(this);
        MarketingPopupFragment marketingPopupFragment2 = this.a;
        sc0.f fVar = new sc0.f(this, marketingPopupFragment2.m, marketingPopupFragment2.n, view.getContext(), null);
        this.t = fVar;
        this.c = fVar;
    }

    public static HashMap U(@NonNull MobileExchangeShoppingCoupon mobileExchangeShoppingCoupon) {
        HashMap map = new HashMap();
        map.put("coupon_promotion_id", String.valueOf(mobileExchangeShoppingCoupon.promotionId));
        map.put("coupon_type", "SELECT");
        map.put("spm-cnt", "a1z65.10821050.0.0");
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // uc0.a
    public final void S(pc0.a aVar) {
        if (aVar.b == 1) {
            MobileExchangeShoppingCoupon mobileExchangeShoppingCoupon = (MobileExchangeShoppingCoupon) aVar.a;
            this.u = mobileExchangeShoppingCoupon;
            if (mobileExchangeShoppingCoupon != null) {
                this.g.setText(mobileExchangeShoppingCoupon.buyerShoppingCouponBanlanceCopy);
                this.n.setText(mobileExchangeShoppingCoupon.sellerShoppingCouponActivityDetailCopy);
                MobileExchangeShoppingCoupon.ExchangeShoppingCouponCopy exchangeShoppingCouponCopy = mobileExchangeShoppingCoupon.shoppingCouponCopy;
                if (exchangeShoppingCouponCopy != null) {
                    String str = exchangeShoppingCouponCopy.myCoins;
                    TextView textView = this.i;
                    if (str == null) {
                        textView.setText(String.valueOf(mobileExchangeShoppingCoupon.coinTotalNum));
                    } else {
                        textView.setText(mobileExchangeShoppingCoupon.shoppingCouponCopy.myCoins + mobileExchangeShoppingCoupon.coinTotalNum);
                    }
                    this.h.setText(mobileExchangeShoppingCoupon.shoppingCouponCopy.value);
                    String str2 = mobileExchangeShoppingCoupon.promotionStartTimestamp;
                    TextView textView2 = this.k;
                    if (str2 == null || mobileExchangeShoppingCoupon.promotionEndTimestamp == null) {
                        Date date = mobileExchangeShoppingCoupon.promotionStartDate;
                        if (date != null && mobileExchangeShoppingCoupon.promotionEndDate != null) {
                            Date dateD = com.aliexpress.service.utils.e.d(date);
                            DateFormat dateTimeInstance = DateFormat.getDateTimeInstance(3, 3);
                            dateTimeInstance.setTimeZone(TimeZone.getDefault());
                            String str3 = dateTimeInstance.format(dateD);
                            Date dateD2 = com.aliexpress.service.utils.e.d(mobileExchangeShoppingCoupon.promotionEndDate);
                            DateFormat dateTimeInstance2 = DateFormat.getDateTimeInstance(3, 3);
                            dateTimeInstance2.setTimeZone(TimeZone.getDefault());
                            textView2.setText(MessageFormat.format(" {0} - {1}", str3, dateTimeInstance2.format(dateD2)));
                        }
                    } else {
                        textView2.setText(MessageFormat.format(" {0} - {1}", pm0.b.a(((RecyclerView.ViewHolder) this).itemView.getContext().getApplicationContext(), Long.parseLong(mobileExchangeShoppingCoupon.promotionStartTimestamp)), pm0.b.a(((RecyclerView.ViewHolder) this).itemView.getContext().getApplicationContext(), Long.parseLong(mobileExchangeShoppingCoupon.promotionEndTimestamp))));
                    }
                    int i = mobileExchangeShoppingCoupon.scoreDeduct;
                    ViewGroup viewGroup = this.s;
                    TextView textView3 = this.j;
                    if (i > 0) {
                        textView3.setText(String.valueOf(i));
                        viewGroup.setVisibility(0);
                        textView3.setVisibility(0);
                    } else {
                        viewGroup.setVisibility(8);
                        textView3.setVisibility(8);
                    }
                    boolean zIsEmpty = TextUtils.isEmpty(mobileExchangeShoppingCoupon.shoppingCouponCopy.couponIcon2);
                    IconView iconView = this.o;
                    if (zIsEmpty) {
                        iconView.setVisibility(8);
                    } else {
                        iconView.load(mobileExchangeShoppingCoupon.shoppingCouponCopy.couponIcon2);
                        iconView.setVisibility(0);
                    }
                    this.l.setText(mobileExchangeShoppingCoupon.shoppingCouponCopy.name);
                    MobileExchangeShoppingCoupon.ExchangeShoppingCouponCopy exchangeShoppingCouponCopy2 = mobileExchangeShoppingCoupon.shoppingCouponCopy;
                    if (exchangeShoppingCouponCopy2.exchangeAction != null) {
                        boolean zIsEmpty2 = TextUtils.isEmpty(exchangeShoppingCouponCopy2.detailSelectcouponFreeTimes);
                        TextView textView4 = this.e;
                        if (zIsEmpty2) {
                            textView4.setVisibility(8);
                        } else {
                            textView4.setVisibility(0);
                            textView4.setText(mobileExchangeShoppingCoupon.shoppingCouponCopy.detailSelectcouponFreeTimes);
                        }
                        this.f.setText(mobileExchangeShoppingCoupon.shoppingCouponCopy.exchangeAction);
                        if (mobileExchangeShoppingCoupon.coinTotalNum < mobileExchangeShoppingCoupon.scoreDeduct) {
                            n();
                        } else {
                            q();
                        }
                    }
                    boolean zIsEmpty3 = TextUtils.isEmpty(mobileExchangeShoppingCoupon.shoppingCouponCopy.myCouponURL);
                    TextView textView5 = this.m;
                    if (zIsEmpty3) {
                        textView5.setVisibility(8);
                    } else {
                        textView5.setVisibility(0);
                        textView5.setText(mobileExchangeShoppingCoupon.shoppingCouponCopy.myCoupon1);
                        textView5.setOnClickListener(new h(this, mobileExchangeShoppingCoupon));
                    }
                }
                this.q.setTag(mobileExchangeShoppingCoupon);
                this.r.setTag(mobileExchangeShoppingCoupon);
                MarketingPopupFragment marketingPopupFragment = this.a;
                marketingPopupFragment.K2("SelectCouponExposure", null);
                marketingPopupFragment.K2("coupon_exposure", U(mobileExchangeShoppingCoupon));
            }
        }
    }

    @Override // sc0.f.a
    public final void a() {
        ViewGroup viewGroup = this.q;
        if (viewGroup != null) {
            viewGroup.setEnabled(true);
            viewGroup.setClickable(false);
        }
        CardView cardView = this.r;
        if (cardView != null) {
            cardView.setEnabled(true);
            cardView.setClickable(false);
        }
        ProgressBar progressBar = this.p;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
        TextView textView = this.f;
        if (textView != null) {
            textView.setEnabled(false);
            textView.setVisibility(4);
        }
        TextView textView2 = this.e;
        if (textView2 == null || textView2.getVisibility() != 0) {
            return;
        }
        textView2.setEnabled(false);
        textView2.setVisibility(4);
    }

    @Override // sc0.f.a
    public final void m(String str) {
        ToastUtil.b(((RecyclerView.ViewHolder) this).itemView.getContext(), 0, str);
    }

    @Override // sc0.f.a
    public final void n() {
        ViewGroup viewGroup = this.q;
        if (viewGroup != null) {
            viewGroup.setEnabled(false);
        }
        CardView cardView = this.r;
        if (cardView != null) {
            cardView.setEnabled(false);
            cardView.setClickable(false);
        }
        ProgressBar progressBar = this.p;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        TextView textView = this.f;
        if (textView != null) {
            textView.setVisibility(0);
            textView.setEnabled(false);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        sc0.f fVar;
        if (view == null || view.getTag() == null || !(view.getTag() instanceof MobileExchangeShoppingCoupon) || (fVar = this.t) == null) {
            return;
        }
        fVar.a();
        MarketingPopupFragment marketingPopupFragment = this.a;
        marketingPopupFragment.J2("requestExchangeCoupon", null);
        marketingPopupFragment.J2("coupon_click", U((MobileExchangeShoppingCoupon) view.getTag()));
    }

    @Override // sc0.f.a
    public final void q() {
        ViewGroup viewGroup = this.q;
        if (viewGroup != null) {
            viewGroup.setEnabled(true);
            viewGroup.setClickable(true);
        }
        CardView cardView = this.r;
        if (cardView != null) {
            cardView.setEnabled(true);
            cardView.setClickable(true);
        }
        ProgressBar progressBar = this.p;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        TextView textView = this.f;
        if (textView != null) {
            textView.setVisibility(0);
            textView.setEnabled(true);
        }
    }

    @Override // sc0.f.a
    public final void v(boolean z, String str, BusinessResult businessResult) {
        MarketingPopupFragment marketingPopupFragment = this.a;
        if (marketingPopupFragment != null) {
            if (z) {
                marketingPopupFragment.G2(marketingPopupFragment.m, marketingPopupFragment.n, marketingPopupFragment.o);
            }
            MobileExchangeShoppingCoupon mobileExchangeShoppingCoupon = this.u;
            if (mobileExchangeShoppingCoupon != null) {
                HashMap mapU = U(mobileExchangeShoppingCoupon);
                if (str == null) {
                    mapU.put("error_code", "unknown_error");
                } else {
                    mapU.put("error_code", str);
                }
                marketingPopupFragment.J2("coupon_get_result", mapU);
            }
        }
    }
}
