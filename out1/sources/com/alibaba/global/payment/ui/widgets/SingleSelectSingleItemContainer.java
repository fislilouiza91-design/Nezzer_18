package com.alibaba.global.payment.ui.widgets;

import android.content.Context;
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
import com.alibaba.global.payment.ui.pojo.SingleSelectedList;
import com.alibaba.global.payment.ui.viewholder2.PaymentSingleSelectViewHolder;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class SingleSelectSingleItemContainer extends FrameLayout implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f12224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f12225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FrameLayout f12226c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f12227d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public SingleSelectedList.Item f12228e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f12229f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a f12230g;

    public interface a {
    }

    public SingleSelectSingleItemContainer(@NonNull Context context) {
        this(context, null);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1548810920")) {
            iSurgeon.surgeon$dispatch("-1548810920", new Object[]{this, view});
            return;
        }
        SingleSelectedList.Item item = this.f12228e;
        if (item == null) {
            return;
        }
        if (item.disable) {
            if (TextUtils.isEmpty(item.disableTip)) {
                return;
            }
            com.alibaba.global.payment.ui.utils.h.b(getContext(), this.f12228e.disableTip);
        } else {
            if (TextUtils.equals(item.id, this.f12229f) || (aVar = this.f12230g) == null) {
                return;
            }
            PaymentSingleSelectViewHolder.U((PaymentSingleSelectViewHolder.c) ((com.alibaba.global.payment.ui.viewholder2.t0) aVar).f11647a, this.f12228e);
        }
    }

    public void setData(SingleSelectedList.Item item, String str) {
        dp0.f fVar;
        TextView textView = this.f12225b;
        ImageView imageView = this.f12224a;
        View view = this.f12227d;
        FrameLayout frameLayout = this.f12226c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1959008578")) {
            iSurgeon.surgeon$dispatch("-1959008578", new Object[]{this, item, str});
            return;
        }
        this.f12228e = item;
        this.f12229f = str;
        if (item == null) {
            imageView.setVisibility(4);
            textView.setVisibility(8);
            view.setVisibility(0);
            frameLayout.setEnabled(false);
            frameLayout.setSelected(false);
            return;
        }
        if (item.showTitle) {
            textView.setVisibility(0);
            textView.setText(item.title);
        }
        if (!TextUtils.isEmpty(item.icon)) {
            imageView.setVisibility(0);
            String str2 = item.icon;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "884982034")) {
                iSurgeon2.surgeon$dispatch("884982034", new Object[]{this, str2, imageView});
            } else if (imageView != null && !TextUtils.isEmpty(str2) && (fVar = yj.a.f17348b) != null) {
                fVar.b(imageView, str2);
            }
        }
        if (TextUtils.equals(item.id, str)) {
            frameLayout.setEnabled(true);
            frameLayout.setSelected(true);
            view.setVisibility(4);
        } else if (item.disable) {
            view.setVisibility(0);
            frameLayout.setEnabled(false);
            frameLayout.setSelected(false);
        } else {
            view.setVisibility(4);
            frameLayout.setEnabled(true);
            frameLayout.setSelected(false);
        }
    }

    public void setOnSelectedChangeListener(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "269574987")) {
            iSurgeon.surgeon$dispatch("269574987", new Object[]{this, aVar});
        } else {
            this.f12230g = aVar;
        }
    }

    public SingleSelectSingleItemContainer(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SingleSelectSingleItemContainer(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-627428366")) {
            iSurgeon.surgeon$dispatch("-627428366", new Object[]{this});
            return;
        }
        LayoutInflater.from(getContext()).inflate(2131560433, (ViewGroup) this, true);
        this.f12226c = (FrameLayout) findViewById(2131364691);
        this.f12224a = (ImageView) findViewById(2131364269);
        this.f12225b = (TextView) findViewById(2131367501);
        this.f12227d = findViewById(2131364237);
        setOnClickListener(this);
    }
}
