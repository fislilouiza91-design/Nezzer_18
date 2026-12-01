package com.alibaba.aliexpresshd.home.manager;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.global.arch.material.enhanced.bottomnavigation.BottomNavigationView;
import com.aliexpress.global.arch.material.enhanced.navigation.NavigationBarMenuView;
import com.aliexpress.global.arch.material.enhanced.navigation.NavigationBarPresenter;
import com.google.android.material.shape.MaterialShapeDrawable;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SuppressLint({"RestrictedApi"})
public class AEBottomNavigationView extends BottomNavigationView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f8155h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f8156i = false;

    public AEBottomNavigationView(@NonNull Context context) {
        super(context);
    }

    public MaterialShapeDrawable buildMaterialShapeDrawableBackground(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1586179930")) {
            return (MaterialShapeDrawable) iSurgeon.surgeon$dispatch("1586179930", new Object[]{this, context});
        }
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
        Drawable background = getBackground();
        if (background instanceof ColorDrawable) {
            materialShapeDrawable.setFillColor(ColorStateList.valueOf(((ColorDrawable) background).getColor()));
        }
        materialShapeDrawable.h(context);
        return materialShapeDrawable;
    }

    public void createMenuView(ig.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1361149042")) {
            iSurgeon.surgeon$dispatch("1361149042", new Object[]{this, bVar});
            return;
        }
        NavigationBarPresenter presenter = getPresenter();
        presenter.c(true);
        bVar.a(getMenu());
        presenter.c(false);
        presenter.updateMenuView(true);
    }

    @NonNull
    public NavigationBarMenuView createNavigationBarMenuView(@NonNull Context context) {
        boolean zBooleanValue;
        boolean z10 = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-221555890")) {
            return (NavigationBarMenuView) iSurgeon.surgeon$dispatch("-221555890", new Object[]{this, context});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1406271301")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1406271301", new Object[]{this})).booleanValue();
        } else {
            if (!f8156i) {
                f8156i = true;
                if (!x40.c.a.i("optBottomBar", true) && !Log.isLoggable("optBottomBar", 2)) {
                    z10 = false;
                }
                f8155h = z10;
            }
            zBooleanValue = f8155h;
        }
        if (!zBooleanValue) {
            return super.createNavigationBarMenuView(context);
        }
        x40.e.a.I0();
        return new AEBottomNavigationMenuView(context);
    }

    public void setMaterialBgDrawable() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1914949777")) {
            iSurgeon.surgeon$dispatch("1914949777", new Object[]{this});
        } else if (getBackground() == null || (getBackground() instanceof ColorDrawable)) {
            MaterialShapeDrawable materialShapeDrawableBuildMaterialShapeDrawableBackground = buildMaterialShapeDrawableBackground(getContext());
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
            ViewCompat.d.q(this, materialShapeDrawableBuildMaterialShapeDrawableBackground);
        }
    }

    public AEBottomNavigationView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AEBottomNavigationView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    public AEBottomNavigationView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
    }
}
