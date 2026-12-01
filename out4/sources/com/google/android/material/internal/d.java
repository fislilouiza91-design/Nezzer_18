package com.google.android.material.internal;

import android.view.SubMenu;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.MenuItemImpl;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class d extends androidx.appcompat.view.menu.b {
    @NonNull
    public final SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        MenuItemImpl menuItemImplA = a(i, i2, i3, charSequence);
        androidx.appcompat.view.menu.d fVar = new f(((androidx.appcompat.view.menu.b) this).a, this, menuItemImplA);
        menuItemImplA.setSubMenu(fVar);
        return fVar;
    }
}
