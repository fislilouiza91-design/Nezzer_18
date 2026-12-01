package com.alibaba.aliexpresshd.home.manager;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.alibaba.aliexpresshd.home.ui.view.AENavigationBarItemView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.global.arch.material.enhanced.bottomnavigation.BottomNavigationMenuView;
import com.aliexpress.global.arch.material.enhanced.navigation.NavigationBarItemView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SuppressLint({"RestrictedApi"})
public class AEBottomNavigationMenuView extends BottomNavigationMenuView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public AEBottomNavigationMenuView(@NonNull Context context) {
        super(context);
        setEnableSelectedTransition(false);
    }

    public void buildMenuView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2040076650")) {
            iSurgeon.surgeon$dispatch("2040076650", new Object[]{this});
            return;
        }
        if (getItemTextColor() == null) {
            setItemTextColor(ContextCompat.c(getContext(), 2131100987));
        }
        if (getIconTintList() == null) {
            setIconTintList(ContextCompat.c(getContext(), 2131100987));
        }
        super/*com.aliexpress.global.arch.material.enhanced.navigation.NavigationBarMenuView*/.buildMenuView();
    }

    @Nullable
    public ColorStateList createDefaultColorStateList(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1156795268")) {
            return (ColorStateList) iSurgeon.surgeon$dispatch("-1156795268", new Object[]{this, Integer.valueOf(i10)});
        }
        return null;
    }

    @NonNull
    public NavigationBarItemView createNavigationBarItemView(@NonNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1200997103") ? (NavigationBarItemView) iSurgeon.surgeon$dispatch("1200997103", new Object[]{this, context}) : new AENavigationBarItemView(context);
    }
}
