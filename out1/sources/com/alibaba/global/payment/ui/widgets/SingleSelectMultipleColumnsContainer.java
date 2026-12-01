package com.alibaba.global.payment.ui.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.global.payment.ui.pojo.SingleSelectedList;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class SingleSelectMultipleColumnsContainer extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int ROW_SIZE_DEFAULT = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f12221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f12222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SingleSelectSingleItemContainer.a f12223c;

    public SingleSelectMultipleColumnsContainer(@NonNull Context context) {
        this(context, null);
    }

    public void setData(List<SingleSelectedList.Item> list, String str, int i10) {
        LinearLayout linearLayout = this.f12221a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1031494607")) {
            iSurgeon.surgeon$dispatch("-1031494607", new Object[]{this, list, str, Integer.valueOf(i10)});
            return;
        }
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
        if (i10 <= 0) {
            i10 = 2;
        }
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 < list.size()) {
                SingleSelectSingleItemContainer singleSelectSingleItemContainer = new SingleSelectSingleItemContainer(this.f12222b);
                singleSelectSingleItemContainer.setData(list.get(i11), str);
                singleSelectSingleItemContainer.setOnSelectedChangeListener(this.f12223c);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
                if (i11 != 0) {
                    layoutParams.leftMargin = com.alibaba.global.payment.sdk.util.h.a(getContext(), 10.0f);
                }
                linearLayout.addView(singleSelectSingleItemContainer, layoutParams);
            } else {
                linearLayout.addView(new View(getContext()), new LinearLayout.LayoutParams(0, 1, 1.0f));
            }
        }
    }

    public void setOnSelectedChangeListener(SingleSelectSingleItemContainer.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "204846987")) {
            iSurgeon.surgeon$dispatch("204846987", new Object[]{this, aVar});
        } else {
            this.f12223c = aVar;
        }
    }

    public SingleSelectMultipleColumnsContainer(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SingleSelectMultipleColumnsContainer(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f12222b = context;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1551054926")) {
            iSurgeon.surgeon$dispatch("-1551054926", new Object[]{this});
        } else {
            LayoutInflater.from(getContext()).inflate(2131560432, (ViewGroup) this, true);
            this.f12221a = (LinearLayout) findViewById(2131364635);
        }
    }
}
