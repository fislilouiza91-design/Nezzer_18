package com.google.android.material.navigation;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.MenuItemImpl;
import aq0.a0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class a extends androidx.appcompat.view.menu.b {
    public final int A;

    @NonNull
    public final Class<?> z;

    public a(@NonNull Context context, @NonNull Class<?> cls, int i) {
        super(context);
        this.z = cls;
        this.A = i;
    }

    @NonNull
    public final MenuItem a(int i, int i2, int i3, @NonNull CharSequence charSequence) {
        int size = ((androidx.appcompat.view.menu.b) this).f.size() + 1;
        int i4 = this.A;
        if (size > i4) {
            String simpleName = this.z.getSimpleName();
            throw new IllegalArgumentException(a0.b(com.aliexpress.framework.pojo.b.d(i4, "Maximum number of items supported by ", simpleName, " is ", ". Limit can be checked with "), simpleName, "#getMaxItemCount()"));
        }
        A();
        MenuItemImpl menuItemImplA = super.a(i, i2, i3, charSequence);
        menuItemImplA.setExclusiveCheckable(true);
        z();
        return menuItemImplA;
    }

    @NonNull
    public final SubMenu addSubMenu(int i, int i2, int i3, @NonNull CharSequence charSequence) {
        throw new UnsupportedOperationException(this.z.getSimpleName().concat(" does not support submenus"));
    }
}
