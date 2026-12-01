package com.alibaba.global.payment.ui.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.global.payment.ui.pojo.OrderInfo;
import com.alibaba.global.payment.ui.pojo.OrderSummaryItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class SummaryInfoLayout extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f14348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayout f14349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f14350c;

    public interface a {
    }

    public SummaryInfoLayout(@NonNull Context context) {
        this(context, null);
    }

    public void setData(OrderInfo orderInfo) {
        List<OrderSummaryItem> list;
        LinearLayout linearLayout = this.f14349b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2046497546")) {
            iSurgeon.surgeon$dispatch("2046497546", new Object[]{this, orderInfo});
            return;
        }
        linearLayout.removeAllViews();
        if (orderInfo == null || (list = orderInfo.summaryList) == null || list.isEmpty()) {
            return;
        }
        for (int i12 = 0; i12 < orderInfo.summaryList.size(); i12++) {
            SummaryItemLayout summaryItemLayout = new SummaryItemLayout(getContext());
            summaryItemLayout.setData(orderInfo.summaryList.get(i12));
            linearLayout.addView(summaryItemLayout, new ViewGroup.LayoutParams(-1, -2));
        }
    }

    public void setOnCloseClickListener(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-696372423")) {
            iSurgeon.surgeon$dispatch("-696372423", new Object[]{this, aVar});
        } else {
            this.f14350c = aVar;
        }
    }

    public SummaryInfoLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SummaryInfoLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "50724251")) {
            iSurgeon.surgeon$dispatch("50724251", new Object[]{this});
            return;
        }
        LayoutInflater.from(getContext()).inflate(2131560391, (ViewGroup) this, true);
        this.f14348a = (ImageView) findViewById(2131364161);
        this.f14349b = (LinearLayout) findViewById(2131364724);
        this.f14348a.setOnClickListener(new q1(this));
        setOnClickListener(new r1());
    }
}
