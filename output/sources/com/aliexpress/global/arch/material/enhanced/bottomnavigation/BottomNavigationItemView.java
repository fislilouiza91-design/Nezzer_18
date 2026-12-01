package com.aliexpress.global.arch.material.enhanced.bottomnavigation;

import android.content.Context;
import androidx.annotation.DimenRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.global.arch.material.enhanced.navigation.NavigationBarItemView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class BottomNavigationItemView extends NavigationBarItemView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public BottomNavigationItemView(@NonNull Context context) {
        super(context);
    }

    @Override // com.aliexpress.global.arch.material.enhanced.navigation.NavigationBarItemView
    @DimenRes
    public int getItemDefaultMarginResId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1761649661")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1761649661", new Object[]{this})).intValue();
        }
        return 2131165827;
    }

    @Override // com.aliexpress.global.arch.material.enhanced.navigation.NavigationBarItemView
    @LayoutRes
    public int getItemLayoutResId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1211009994")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1211009994", new Object[]{this})).intValue();
        }
        return 2131559422;
    }
}
