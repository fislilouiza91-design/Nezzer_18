package com.alibaba.global.payment.ui.widgets;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.global.payment.ui.pojo.OrderSummaryItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class SummaryItemLayout extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f12234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f12235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f12236c;

    public SummaryItemLayout(@NonNull Context context) {
        this(context, null);
    }

    public void setData(OrderSummaryItem orderSummaryItem) {
        TextView textView = this.f12234a;
        TextView textView2 = this.f12235b;
        ImageView imageView = this.f12236c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "27875482")) {
            iSurgeon.surgeon$dispatch("27875482", new Object[]{this, orderSummaryItem});
            return;
        }
        if (orderSummaryItem == null) {
            textView.setText((CharSequence) null);
            textView2.setText((CharSequence) null);
            imageView.setVisibility(8);
            return;
        }
        textView.setText(orderSummaryItem.title);
        textView2.setText(orderSummaryItem.value);
        if (TextUtils.isEmpty(orderSummaryItem.titleIcon)) {
            imageView.setVisibility(8);
        } else {
            imageView.setVisibility(0);
            yj.a.f17348b.b(imageView, orderSummaryItem.titleIcon);
        }
        String str = orderSummaryItem.itemType;
        if (str == null || !str.equals("promotion")) {
            return;
        }
        try {
            textView2.setTextColor(androidx.core.content.res.a.b(getResources(), 2131100250, getContext().getTheme()));
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public SummaryItemLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SummaryItemLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1968983914")) {
            iSurgeon.surgeon$dispatch("-1968983914", new Object[]{this});
            return;
        }
        LayoutInflater.from(getContext()).inflate(2131560392, (ViewGroup) this, true);
        this.f12234a = (TextView) findViewById(2131367537);
        this.f12235b = (TextView) findViewById(2131367846);
        this.f12236c = (ImageView) findViewById(2131363927);
    }
}
