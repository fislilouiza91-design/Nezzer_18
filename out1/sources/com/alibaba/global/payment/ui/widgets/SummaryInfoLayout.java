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
    public final ImageView f12231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayout f12232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f12233c;

    public interface a {
    }

    public SummaryInfoLayout(@NonNull Context context) {
        this(context, null);
    }

    public void setData(OrderInfo orderInfo) {
        List<OrderSummaryItem> list;
        LinearLayout linearLayout = this.f12232b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2046497546")) {
            iSurgeon.surgeon$dispatch("2046497546", new Object[]{this, orderInfo});
            return;
        }
        linearLayout.removeAllViews();
        if (orderInfo == null || (list = orderInfo.summaryList) == null || list.isEmpty()) {
            return;
        }
        for (int i10 = 0; i10 < orderInfo.summaryList.size(); i10++) {
            SummaryItemLayout summaryItemLayout = new SummaryItemLayout(getContext());
            summaryItemLayout.setData(orderInfo.summaryList.get(i10));
            linearLayout.addView(summaryItemLayout, new ViewGroup.LayoutParams(-1, -2));
        }
    }

    public void setOnCloseClickListener(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-696372423")) {
            iSurgeon.surgeon$dispatch("-696372423", new Object[]{this, aVar});
        } else {
            this.f12233c = aVar;
        }
    }

    public SummaryInfoLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SummaryInfoLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "50724251")) {
            iSurgeon.surgeon$dispatch("50724251", new Object[]{this});
            return;
        }
        LayoutInflater.from(getContext()).inflate(2131560391, (ViewGroup) this, true);
        this.f12231a = (ImageView) findViewById(2131364161);
        this.f12232b = (LinearLayout) findViewById(2131364724);
        this.f12231a.setOnClickListener(new q1(this));
        setOnClickListener(new r1());
    }
}
