package com.aliexpress.component.marketing;

import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.fastjson.JSON;
import com.aliexpress.component.marketing.pojo.NewcomerCoupon;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.service.nav.Nav;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class NewcomerCouponActivity extends AEBasicActivity {
    public static final String EXTRA_COUPON = "newcomerCoupon";

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NewcomerCouponActivity.this.finish();
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NewcomerCouponActivity.this.finish();
        }
    }

    public class c extends ClickableSpan {
        public final String a;

        public c(String str) {
            this.a = str;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View view) {
            String str = this.a;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            Nav.d(NewcomerCouponActivity.this).z(str);
        }
    }

    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x010e  */
    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle bundle) {
        SpannableStringBuilder spannableStringBuilder;
        super.onCreate(bundle);
        setContentView(2131559924);
        findViewById(2131362807).setOnClickListener(new a());
        findViewById(2131361906).setOnClickListener(new b());
        Intent intent = getIntent();
        if (intent != null) {
            NewcomerCoupon newcomerCoupon = (NewcomerCoupon) JSON.parseObject(intent.getStringExtra(EXTRA_COUPON), NewcomerCoupon.class);
            if (newcomerCoupon == null) {
                finish();
                return;
            }
            ((TextView) findViewById(2131366812)).setText(newcomerCoupon.returnObject.title);
            if (newcomerCoupon.success) {
                TextView textView = (TextView) findViewById(2131366585);
                textView.setMovementMethod(LinkMovementMethod.getInstance());
                textView.setText(Html.fromHtml(newcomerCoupon.returnObject.successTip));
                ((TextView) findViewById(2131363000)).setText(newcomerCoupon.returnObject.denomination);
                ((TextView) findViewById(2131362999)).setText(newcomerCoupon.returnObject.orderAmountLimit);
                if (!TextUtils.isEmpty(newcomerCoupon.returnObject.couponImgUrl)) {
                    findViewById(2131362996).load(newcomerCoupon.returnObject.couponImgUrl);
                }
                findViewById(2131362998).setVisibility(0);
                return;
            }
            TextView textView2 = (TextView) findViewById(2131363350);
            textView2.setMovementMethod(LinkMovementMethod.getInstance());
            String str = newcomerCoupon.returnObject.failTip;
            if (TextUtils.isEmpty(str)) {
                spannableStringBuilder = new SpannableStringBuilder(str);
            } else {
                Spanned spannedFromHtml = Html.fromHtml(str);
                if (spannedFromHtml instanceof SpannableStringBuilder) {
                    spannableStringBuilder = (SpannableStringBuilder) spannedFromHtml;
                    URLSpan[] uRLSpanArr = (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class);
                    if (uRLSpanArr != null && uRLSpanArr.length > 0) {
                        for (URLSpan uRLSpan : uRLSpanArr) {
                            int spanStart = spannableStringBuilder.getSpanStart(uRLSpan);
                            int spanEnd = spannableStringBuilder.getSpanEnd(uRLSpan);
                            String url = uRLSpan.getURL();
                            spannableStringBuilder.removeSpan(uRLSpan);
                            spannableStringBuilder.setSpan(new c(url), spanStart, spanEnd, 17);
                        }
                    }
                } else {
                    spannableStringBuilder = new SpannableStringBuilder(str);
                }
            }
            textView2.setText(spannableStringBuilder);
            textView2.setVisibility(0);
        }
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
