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
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class MultipleLinesSingleSelectContainer extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f12097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayout f12098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SingleSelectedList f12099c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SingleSelectSingleItemContainer.a f12100d;

    public MultipleLinesSingleSelectContainer(@NonNull Context context) {
        this(context, null);
    }

    public SingleSelectedList getSelectedList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-400809322") ? (SingleSelectedList) iSurgeon.surgeon$dispatch("-400809322", new Object[]{this}) : this.f12099c;
    }

    public void setData(SingleSelectedList singleSelectedList) {
        List<SingleSelectedList.Item> list;
        int i10 = 2;
        LinearLayout linearLayout = this.f12098b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1402727599")) {
            iSurgeon.surgeon$dispatch("1402727599", new Object[]{this, singleSelectedList});
            return;
        }
        this.f12099c = singleSelectedList;
        if (singleSelectedList == null || (list = singleSelectedList.selectItemList) == null || list.isEmpty()) {
            if (linearLayout.getChildCount() > 0) {
                for (int childCount = linearLayout.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = linearLayout.getChildAt(childCount);
                    if (childAt instanceof SingleSelectMultipleColumnsContainer) {
                        ((SingleSelectMultipleColumnsContainer) childAt).setOnSelectedChangeListener(null);
                    }
                }
            }
            linearLayout.removeAllViews();
            return;
        }
        linearLayout.removeAllViews();
        int size = this.f12099c.selectItemList.size();
        int i11 = this.f12099c.rowSize;
        if (i11 > 0 && i11 < 5) {
            i10 = i11;
        }
        int i12 = size % i10 == 0 ? size / i10 : (size / i10) + 1;
        ArrayList arrayList = new ArrayList();
        for (int i13 = 0; i13 < i12; i13++) {
            ArrayList arrayList2 = new ArrayList();
            for (int i14 = 0; i14 < i10; i14++) {
                int i15 = (i13 * i10) + i14;
                if (i15 < size) {
                    arrayList2.add(this.f12099c.selectItemList.get(i15));
                }
            }
            arrayList.add(arrayList2);
        }
        for (int i16 = 0; i16 < i12; i16++) {
            SingleSelectMultipleColumnsContainer singleSelectMultipleColumnsContainer = new SingleSelectMultipleColumnsContainer(this.f12097a);
            singleSelectMultipleColumnsContainer.setOnSelectedChangeListener(this.f12100d);
            singleSelectMultipleColumnsContainer.setData((List) arrayList.get(i16), this.f12099c.selectedId, i10);
            linearLayout.addView(singleSelectMultipleColumnsContainer);
        }
    }

    public void setOnSelectedChangeListener(SingleSelectSingleItemContainer.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1872754657")) {
            iSurgeon.surgeon$dispatch("1872754657", new Object[]{this, aVar});
        } else {
            this.f12100d = aVar;
        }
    }

    public MultipleLinesSingleSelectContainer(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MultipleLinesSingleSelectContainer(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, 0);
        this.f12097a = context;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2129453852")) {
            iSurgeon.surgeon$dispatch("2129453852", new Object[]{this});
        } else {
            LayoutInflater.from(getContext()).inflate(2131560382, (ViewGroup) this, true);
            this.f12098b = (LinearLayout) findViewById(2131364635);
        }
    }
}
