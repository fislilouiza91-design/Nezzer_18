package com.alibaba.global.payment.ui.widgets;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.global.payment.ui.pojo.PromotionItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class PaymentPromotionItemLayout extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f12153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f12154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f12155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ImageView f12156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public PromotionStyle f12157e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public PromotionItem f12158f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12159g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public FrameLayout f12160h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f12161i;

    public enum PromotionStyle {
        FULL_SCREEN(SplashScreen.track.spmD),
        RIGHT_PART("1");

        private String value;

        PromotionStyle(String str) {
            this.value = str;
        }

        @NonNull
        public static PromotionStyle parseStyle(String str) {
            PromotionStyle promotionStyle = RIGHT_PART;
            return promotionStyle.value.equals(str) ? promotionStyle : FULL_SCREEN;
        }
    }

    public class a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            dp0.h hVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1156688329")) {
                iSurgeon.surgeon$dispatch("1156688329", new Object[]{this, view});
                return;
            }
            PaymentPromotionItemLayout paymentPromotionItemLayout = PaymentPromotionItemLayout.this;
            if (paymentPromotionItemLayout.f12158f == null || TextUtils.isEmpty(paymentPromotionItemLayout.f12158f.action) || (hVar = yj.a.f17351e) == null) {
                return;
            }
            hVar.a(paymentPromotionItemLayout.getContext(), paymentPromotionItemLayout.f12158f.action, (Integer) null, (Bundle) null, (Integer) null);
        }
    }

    public PaymentPromotionItemLayout(@NonNull Context context) {
        this(context, null);
    }

    public final void a() {
        PromotionStyle promotionStyle;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1545973186")) {
            iSurgeon.surgeon$dispatch("-1545973186", new Object[]{this});
            return;
        }
        if (this.f12159g > 0 && (promotionStyle = this.f12157e) != null && promotionStyle == PromotionStyle.RIGHT_PART) {
            ViewGroup.LayoutParams layoutParams = this.f12160h.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.setMarginStart((int) ((this.f12159g * 0.26f) + 0.5f));
                marginLayoutParams.leftMargin = (int) ((this.f12159g * 0.26f) + 0.5f);
                this.f12160h.setLayoutParams(marginLayoutParams);
            }
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1324566319")) {
            iSurgeon.surgeon$dispatch("1324566319", new Object[]{this});
            return;
        }
        PromotionItem promotionItem = this.f12158f;
        if (promotionItem == null) {
            removeAllViews();
            return;
        }
        this.f12153a.setText(promotionItem.denomination);
        this.f12153a.setVisibility(TextUtils.isEmpty(this.f12158f.denomination) ? 8 : 0);
        this.f12154b.setText(this.f12158f.threshold);
        this.f12154b.setVisibility(TextUtils.isEmpty(this.f12158f.threshold) ? 8 : 0);
        this.f12155c.setText(this.f12158f.termOfValidity);
        this.f12155c.setVisibility(TextUtils.isEmpty(this.f12158f.termOfValidity) ? 8 : 0);
        if (TextUtils.isEmpty(this.f12158f.backgroundPictureUrl)) {
            this.f12156d.setVisibility(8);
            return;
        }
        this.f12156d.setVisibility(0);
        String str = this.f12158f.backgroundPictureUrl;
        ImageView imageView = this.f12156d;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1565902988")) {
            iSurgeon2.surgeon$dispatch("-1565902988", new Object[]{this, str, imageView});
            return;
        }
        if (imageView == null || yj.a.f17348b == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            yj.a.f17348b.b(imageView, (String) null);
        } else {
            yj.a.f17348b.b(imageView, str);
        }
    }

    public void setData(PromotionItem promotionItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1082105034")) {
            iSurgeon.surgeon$dispatch("-1082105034", new Object[]{this, promotionItem});
            return;
        }
        setOnClickListener(this.f12161i);
        this.f12158f = promotionItem;
        if (promotionItem == null) {
            this.f12157e = null;
            removeAllViews();
            return;
        }
        PromotionStyle style = PromotionStyle.parseStyle(promotionItem.promotionType);
        if (style == this.f12157e) {
            b();
            return;
        }
        this.f12157e = style;
        removeAllViews();
        if (this.f12157e == PromotionStyle.FULL_SCREEN) {
            LayoutInflater.from(getContext()).inflate(2131560414, (ViewGroup) this, true);
        } else {
            LayoutInflater.from(getContext()).inflate(2131560419, (ViewGroup) this, true);
        }
        this.f12160h = (FrameLayout) findViewById(2131363490);
        this.f12153a = (TextView) findViewById(2131367238);
        this.f12154b = (TextView) findViewById(2131368053);
        this.f12155c = (TextView) findViewById(2131368114);
        this.f12156d = (ImageView) findViewById(2131365835);
        b();
        a();
    }

    public void setMyViewWidth(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1313148913")) {
            iSurgeon.surgeon$dispatch("1313148913", new Object[]{this, Integer.valueOf(i10)});
        } else {
            if (this.f12159g == i10) {
                return;
            }
            this.f12159g = i10;
            a();
        }
    }

    public PaymentPromotionItemLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PaymentPromotionItemLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f12161i = new a();
    }
}
