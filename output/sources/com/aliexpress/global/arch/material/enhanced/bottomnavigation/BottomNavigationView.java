package com.aliexpress.global.arch.material.enhanced.bottomnavigation;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.content.ContextCompat;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.d;
import com.aliexpress.global.arch.material.enhanced.internal.g;
import com.aliexpress.global.arch.material.enhanced.navigation.NavigationBarMenuView;
import com.aliexpress.global.arch.material.enhanced.navigation.NavigationBarView;
import com.uc.webview.export.extension.UCCore;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@SuppressLint({"RestrictedApi"})
public class BottomNavigationView extends NavigationBarView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    static final int MAX_ITEM_COUNT = 5;

    @Deprecated
    public interface a extends NavigationBarView.b {
    }

    @Deprecated
    public interface b extends NavigationBarView.c {
    }

    public BottomNavigationView(@NonNull Context context) {
        this(context, null);
    }

    @Override // com.aliexpress.global.arch.material.enhanced.navigation.NavigationBarView
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public NavigationBarMenuView createNavigationBarMenuView(@NonNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1760296097") ? (NavigationBarMenuView) iSurgeon.surgeon$dispatch("-1760296097", new Object[]{this, context}) : new BottomNavigationMenuView(context);
    }

    @Override // com.aliexpress.global.arch.material.enhanced.navigation.NavigationBarView
    public int getMaxItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1002708017")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1002708017", new Object[]{this})).intValue();
        }
        return 5;
    }

    public boolean isItemHorizontalTranslationEnabled() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1009969457") ? ((Boolean) iSurgeon.surgeon$dispatch("1009969457", new Object[]{this})).booleanValue() : ((BottomNavigationMenuView) getMenuView()).isItemHorizontalTranslationEnabled();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "190457261")) {
            iSurgeon.surgeon$dispatch("190457261", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1039165648")) {
            i13 = ((Integer) iSurgeon2.surgeon$dispatch("-1039165648", new Object[]{this, Integer.valueOf(i13)})).intValue();
        } else {
            int suggestedMinimumHeight = getSuggestedMinimumHeight();
            if (View.MeasureSpec.getMode(i13) != 1073741824 && suggestedMinimumHeight > 0) {
                i13 = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i13), getPaddingBottom() + getPaddingTop() + suggestedMinimumHeight), UCCore.VERIFY_POLICY_QUICK);
            }
        }
        super.onMeasure(i12, i13);
    }

    public void setEnableSelectedTransition(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "346410461")) {
            iSurgeon.surgeon$dispatch("346410461", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            ((BottomNavigationMenuView) getMenuView()).setEnableSelectedTransition(z12);
        }
    }

    public void setItemHorizontalTranslationEnabled(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-619270415")) {
            iSurgeon.surgeon$dispatch("-619270415", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        BottomNavigationMenuView bottomNavigationMenuView = (BottomNavigationMenuView) getMenuView();
        if (bottomNavigationMenuView.isItemHorizontalTranslationEnabled() != z12) {
            bottomNavigationMenuView.setItemHorizontalTranslationEnabled(z12);
            getPresenter().updateMenuView(false);
        }
    }

    @Deprecated
    public void setOnNavigationItemReselectedListener(@Nullable a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-49199430")) {
            iSurgeon.surgeon$dispatch("-49199430", new Object[]{this, aVar});
        } else {
            setOnItemReselectedListener(aVar);
        }
    }

    @Deprecated
    public void setOnNavigationItemSelectedListener(@Nullable b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-812074534")) {
            iSurgeon.surgeon$dispatch("-812074534", new Object[]{this, bVar});
        } else {
            setOnItemSelectedListener(bVar);
        }
    }

    public BottomNavigationView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 2130968758);
    }

    public BottomNavigationView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i12) {
        this(context, attributeSet, i12, 2131952207);
    }

    public BottomNavigationView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i12, int i13) {
        super(context, attributeSet, i12, i13);
        Context context2 = getContext();
        TintTypedArray tintTypedArrayE = g.e(context2, attributeSet, d.f25069p1, i12, i13, new int[0]);
        setItemHorizontalTranslationEnabled(tintTypedArrayE.getBoolean(1, true));
        if (tintTypedArrayE.hasValue(0)) {
            setMinimumHeight(tintTypedArrayE.getDimensionPixelSize(0, 0));
        }
        tintTypedArrayE.recycle();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1657049261") ? ((Boolean) iSurgeon.surgeon$dispatch("-1657049261", new Object[]{this})).booleanValue() : false) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-624168355")) {
                iSurgeon2.surgeon$dispatch("-624168355", new Object[]{this, context2});
                return;
            }
            View view = new View(context2);
            view.setBackgroundColor(ContextCompat.b(context2, 2131100236));
            view.setLayoutParams(new FrameLayout.LayoutParams(-1, getResources().getDimensionPixelSize(2131165828)));
            addView(view);
        }
    }
}
