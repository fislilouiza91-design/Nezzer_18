package uc0;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.aliexpress.android.placeorder.types.popup.AePlatformCouponInfo;
import com.aliexpress.common.apibase.exception.AeResultException;
import com.aliexpress.common.apibase.pojo.Amount;
import com.aliexpress.common.io.net.akita.exception.AkException;
import com.aliexpress.common.util.CurrencyConstants;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.component.marketing.MarketingPopupFragment;
import com.aliexpress.component.marketing.pojo.AssignSellerCouponResult;
import com.aliexpress.component.marketing.pojo.MobileSellerCoupon;
import com.aliexpress.component.marketing.pojo.MobileSellerCouponCopy;
import com.aliexpress.component.marketing.presenter.MarketingReceiveCouponPresenter;
import com.aliexpress.service.task.task.BusinessResult;
import com.taobao.orange.OrangeConfig;
import java.text.DateFormat;
import java.text.MessageFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.TimeZone;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class b extends a implements View.OnClickListener, MarketingReceiveCouponPresenter.a {
    public final ViewGroup e;
    public final ViewGroup f;
    public final ProgressBar g;
    public final TextView h;
    public final TextView i;
    public final TextView j;
    public final TextView k;
    public final TextView l;
    public final TextView m;
    public final MarketingReceiveCouponPresenter n;
    public final RemoteImageView o;
    public MobileSellerCoupon p;

    public b(View view, MarketingPopupFragment marketingPopupFragment) {
        super(view, marketingPopupFragment);
        this.p = null;
        ViewGroup viewGroup = (ViewGroup) view.findViewById(2131365914);
        this.e = viewGroup;
        ViewGroup viewGroup2 = (ViewGroup) view.findViewById(2131362992);
        this.f = viewGroup2;
        this.g = (ProgressBar) view.findViewById(2131365351);
        this.h = (TextView) view.findViewById(2131367119);
        view.findViewById(2131364646);
        this.i = (TextView) view.findViewById(2131367744);
        this.j = (TextView) view.findViewById(2131367976);
        this.k = (TextView) view.findViewById(2131367357);
        this.l = (TextView) view.findViewById(2131367542);
        TextView textView = (TextView) view.findViewById(2131368458);
        this.m = textView;
        this.o = view.findViewById(2131363865);
        textView.setOnClickListener(new com.aliexpress.anc.recyclerview.a(this, 6));
        viewGroup.setOnClickListener(this);
        viewGroup.setTag(this);
        if (viewGroup2 != null) {
            viewGroup2.setOnClickListener(this);
            viewGroup2.setTag(this);
        }
        this.n = new MarketingReceiveCouponPresenter(this);
    }

    public static HashMap W(@NonNull MobileSellerCoupon mobileSellerCoupon) {
        HashMap map = new HashMap();
        map.put("coupon_promotion_id", String.valueOf(mobileSellerCoupon.activityId));
        map.put("coupon_type", "STORE");
        map.put("spm-cnt", "a1z65.10821050.0.0");
        return map;
    }

    @Override // com.aliexpress.component.marketing.presenter.MarketingReceiveCouponPresenter.a
    public final void E() {
        ViewGroup viewGroup = this.e;
        if (viewGroup != null) {
            viewGroup.setEnabled(true);
        }
        V(true);
        ProgressBar progressBar = this.g;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        TextView textView = this.h;
        if (textView != null) {
            textView.setVisibility(0);
            textView.setText(this.b.getContext().getString(2131887104));
            textView.setEnabled(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // uc0.a
    public void S(pc0.a aVar) {
        if (aVar.b == 2) {
            MobileSellerCoupon mobileSellerCoupon = (MobileSellerCoupon) aVar.a;
            this.p = mobileSellerCoupon;
            TextView textView = this.h;
            textView.setVisibility(0);
            ViewGroup viewGroup = this.e;
            viewGroup.setTag(mobileSellerCoupon);
            ViewGroup viewGroup2 = this.f;
            if (viewGroup2 != null) {
                viewGroup2.setTag(mobileSellerCoupon);
            }
            T(textView);
            if (mobileSellerCoupon == null) {
                viewGroup.setVisibility(8);
                V(false);
                return;
            }
            if (mobileSellerCoupon.acquirable) {
                viewGroup.setEnabled(true);
                View view = this.b;
                textView.setText(view.getContext().getString(2131887104));
                textView.setEnabled(true);
                textView.setTextColor(ContextCompat.b(view.getContext(), 2131099903));
                viewGroup.setBackgroundResource(2131232950);
                V(true);
            } else {
                U();
            }
            this.g.setVisibility(8);
            Amount amount = mobileSellerCoupon.denomination;
            TextView textView2 = this.i;
            if (amount != null) {
                textView2.setText(CurrencyConstants.getLocalPriceView(amount));
                textView2.setVisibility(0);
            } else {
                textView2.setVisibility(8);
            }
            TextView textView3 = this.m;
            textView3.setTag(null);
            if (!mobileSellerCoupon.showTargetURL || mobileSellerCoupon.mobileSellerCouponCopy.sellerCouponTargetURLCopy == null || mobileSellerCoupon.mobileSellerCouponRangeUrl == null) {
                textView3.setVisibility(8);
            } else {
                textView3.setVisibility(0);
                textView3.setText(mobileSellerCoupon.mobileSellerCouponCopy.sellerCouponTargetURLCopy);
                textView3.setTag(mobileSellerCoupon.mobileSellerCouponRangeUrl);
            }
            MobileSellerCouponCopy mobileSellerCouponCopy = mobileSellerCoupon.mobileSellerCouponCopy;
            TextView textView4 = this.l;
            if (mobileSellerCouponCopy == null || TextUtils.isEmpty(mobileSellerCouponCopy.sellerCouponMemberLevelCopy)) {
                textView4.setVisibility(8);
            } else {
                textView4.setText(mobileSellerCoupon.mobileSellerCouponCopy.sellerCouponMemberLevelCopy);
                textView4.setVisibility(0);
            }
            Amount amount2 = mobileSellerCoupon.orderAmountLimit;
            TextView textView5 = this.j;
            if (amount2 != null) {
                StringBuilder sb = new StringBuilder(MessageFormat.format(((RecyclerView.ViewHolder) this).itemView.getContext().getString(2131887579), CurrencyConstants.getLocalPriceView(amount2), CurrencyConstants.getLocalPriceView(mobileSellerCoupon.denomination)));
                String str = mobileSellerCoupon.mobileSellerCouponCopy.sellerCouponExplainCopy;
                if (str != null) {
                    sb.append(str);
                }
                textView5.setText(sb.toString());
                textView5.setVisibility(0);
            } else {
                textView5.setVisibility(8);
            }
            String str2 = mobileSellerCoupon.startTimestamp;
            TextView textView6 = this.k;
            if (str2 == null || mobileSellerCoupon.endTimestamp == null) {
                Date date = mobileSellerCoupon.startDate;
                if (date != null && mobileSellerCoupon.endDate != null) {
                    textView6.setText(MessageFormat.format("{0} - {1}", com.aliexpress.service.utils.e.a(date), com.aliexpress.service.utils.e.a(mobileSellerCoupon.endDate)));
                    textView6.setVisibility(0);
                } else if (mobileSellerCoupon.expireTime > 0) {
                    if ("true".equals(OrangeConfig.getInstance().getConfig("CLDR", "useNewTimeLocal", "true"))) {
                        textView6.setText(MessageFormat.format(((RecyclerView.ViewHolder) this).itemView.getContext().getString(2131887578), pm0.b.a(((RecyclerView.ViewHolder) this).itemView.getContext().getApplicationContext(), pm0.b.c() + mobileSellerCoupon.expireTime)));
                    } else {
                        String string = ((RecyclerView.ViewHolder) this).itemView.getContext().getString(2131887578);
                        Date dateD = com.aliexpress.service.utils.e.d(Long.valueOf(System.currentTimeMillis() + mobileSellerCoupon.expireTime));
                        DateFormat dateInstance = DateFormat.getDateInstance(3);
                        dateInstance.setTimeZone(TimeZone.getDefault());
                        textView6.setText(MessageFormat.format(string, dateInstance.format(dateD)));
                    }
                    textView6.setVisibility(0);
                } else {
                    textView6.setVisibility(8);
                }
            } else {
                textView6.setText(MessageFormat.format("{0} - {1}", pm0.b.a(((RecyclerView.ViewHolder) this).itemView.getContext().getApplicationContext(), Long.parseLong(mobileSellerCoupon.startTimestamp)), pm0.b.a(((RecyclerView.ViewHolder) this).itemView.getContext().getApplicationContext(), Long.parseLong(mobileSellerCoupon.endTimestamp))));
                textView6.setVisibility(0);
            }
            MarketingPopupFragment marketingPopupFragment = this.a;
            marketingPopupFragment.K2("StoreCouponExposure", null);
            marketingPopupFragment.K2("coupon_exposure", W(mobileSellerCoupon));
        }
    }

    public final void U() {
        ViewGroup viewGroup = this.e;
        if (viewGroup != null) {
            viewGroup.setEnabled(false);
            viewGroup.setBackgroundResource(2131232949);
        }
        V(false);
        ProgressBar progressBar = this.g;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        TextView textView = this.h;
        if (textView != null) {
            textView.setVisibility(0);
            textView.setEnabled(false);
            View view = this.b;
            textView.setText(view.getContext().getString(2131887577));
            textView.setTextColor(ContextCompat.b(view.getContext(), 2131100320));
        }
    }

    public final void V(boolean z) {
        ViewGroup viewGroup = this.f;
        if (viewGroup == null) {
            return;
        }
        if (z) {
            viewGroup.setOnClickListener(this);
        } else {
            viewGroup.setOnClickListener(null);
        }
    }

    @Override // com.aliexpress.component.marketing.presenter.MarketingReceiveCouponPresenter.a, sc0.f.a
    public final void a() {
        ViewGroup viewGroup = this.e;
        if (viewGroup != null) {
            viewGroup.setEnabled(false);
        }
        V(false);
        ProgressBar progressBar = this.g;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
        TextView textView = this.h;
        if (textView != null) {
            textView.setEnabled(false);
            textView.setVisibility(4);
        }
    }

    @Override // com.aliexpress.component.marketing.presenter.MarketingReceiveCouponPresenter.a
    public void handleResult(BusinessResult businessResult) {
        String str;
        String str2;
        MobileSellerCoupon mobileSellerCoupon = (MobileSellerCoupon) businessResult.get(AePlatformCouponInfo.USE_COUPON);
        int i = businessResult.mResultCode;
        if (i == 0) {
            AssignSellerCouponResult assignSellerCouponResult = (AssignSellerCouponResult) businessResult.getData();
            if (assignSellerCouponResult.resultFlag) {
                mobileSellerCoupon.acquirable = false;
                U();
                List<MobileSellerCoupon> list = assignSellerCouponResult.couponList;
                if (list != null && list.size() > 0) {
                    m(MessageFormat.format(com.aidc.immortal.a.a.getString(2131887576), CurrencyConstants.getLocalPriceView(list.get(0).denomination)));
                    TextView textView = this.m;
                    if (textView.getTag() != null && textView.getVisibility() != 8) {
                        textView.setVisibility(0);
                    }
                }
            } else {
                if (MarketingReceiveCouponPresenter.SellerCouponErrorCodeEnum.BUYER_COUPON_UPPER_LIMIT.getDesc().equals(assignSellerCouponResult.resultCode)) {
                    mobileSellerCoupon.acquirable = false;
                    U();
                } else {
                    mobileSellerCoupon.acquirable = true;
                    E();
                }
                m(assignSellerCouponResult.resultMSG);
            }
            str = "success";
        } else if (i == 1) {
            mobileSellerCoupon.acquirable = true;
            GdmBaseException gdmBaseException = (AkException) businessResult.getData();
            if (gdmBaseException == null) {
                str2 = null;
            } else if (gdmBaseException instanceof AeResultException) {
                AeResultException aeResultException = (AeResultException) gdmBaseException;
                String str3 = aeResultException.code;
                if (str3 != null && str3.trim().equalsIgnoreCase("500")) {
                    m(aeResultException.getMessage());
                }
                str2 = aeResultException.code;
            } else {
                ToastUtil.b(((RecyclerView.ViewHolder) this).itemView.getContext(), 0, ((RecyclerView.ViewHolder) this).itemView.getContext().getString(2131887848));
                str2 = null;
            }
            yg0.b.a("MARKETING_MODULE", "MarketingPopupFragment", gdmBaseException);
            str = str2;
        } else {
            str = null;
        }
        MobileSellerCoupon mobileSellerCoupon2 = this.p;
        if (mobileSellerCoupon2 != null) {
            HashMap mapW = W(mobileSellerCoupon2);
            if (str == null) {
                mapW.put("error_code", "unknown_error");
            } else {
                mapW.put("error_code", str);
            }
            this.a.J2("coupon_get_result", mapW);
        }
    }

    public final void m(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ToastUtil.b(((RecyclerView.ViewHolder) this).itemView.getContext(), 0, str);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getTag() instanceof MobileSellerCoupon) {
            MobileSellerCoupon mobileSellerCoupon = (MobileSellerCoupon) view.getTag();
            HashMap map = new HashMap();
            map.put(AePlatformCouponInfo.USE_COUPON, mobileSellerCoupon);
            this.n.a(String.valueOf(mobileSellerCoupon.sellerAdminId), map, String.valueOf(mobileSellerCoupon.activityId), 0);
            MarketingPopupFragment marketingPopupFragment = this.a;
            marketingPopupFragment.J2("requireSellerCoupon", null);
            marketingPopupFragment.J2("coupon_click", W(mobileSellerCoupon));
        }
    }
}
