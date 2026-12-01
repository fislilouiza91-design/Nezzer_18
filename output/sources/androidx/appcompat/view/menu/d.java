package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class d extends b implements SubMenu {
    public final MenuItemImpl A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final b f1263z;

    public d(Context context, b bVar, MenuItemImpl menuItemImpl) {
        super(context);
        this.f1263z = bVar;
        this.A = menuItemImpl;
    }

    @Override // androidx.appcompat.view.menu.b
    public final boolean e(MenuItemImpl menuItemImpl) {
        return this.f1263z.e(menuItemImpl);
    }

    @Override // androidx.appcompat.view.menu.b
    public final boolean f(@NonNull b bVar, @NonNull MenuItemImpl menuItemImpl) {
        return super.f(bVar, menuItemImpl) || this.f1263z.f(bVar, menuItemImpl);
    }

    @Override // androidx.appcompat.view.menu.b
    public final boolean g(MenuItemImpl menuItemImpl) {
        return this.f1263z.g(menuItemImpl);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.A;
    }

    @Override // androidx.appcompat.view.menu.b
    public final String k() {
        MenuItemImpl menuItemImpl = this.A;
        int itemId = menuItemImpl != null ? menuItemImpl.getItemId() : 0;
        if (itemId == 0) {
            return null;
        }
        return c.a(itemId, "android:menu:actionviewstates:");
    }

    @Override // androidx.appcompat.view.menu.b
    public final b l() {
        return this.f1263z.l();
    }

    @Override // androidx.appcompat.view.menu.b
    public final boolean n() {
        return this.f1263z.n();
    }

    @Override // androidx.appcompat.view.menu.b
    public final boolean o() {
        return this.f1263z.o();
    }

    @Override // androidx.appcompat.view.menu.b
    public final boolean p() {
        return this.f1263z.p();
    }

    @Override // androidx.appcompat.view.menu.b, android.view.Menu
    public final void setGroupDividerEnabled(boolean z12) {
        this.f1263z.setGroupDividerEnabled(z12);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        y(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        y(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        y(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.A.setIcon(drawable);
        return this;
    }

    @Override // androidx.appcompat.view.menu.b, android.view.Menu
    public final void setQwertyMode(boolean z12) {
        this.f1263z.setQwertyMode(z12);
    }

    @Override // androidx.appcompat.view.menu.b
    public final void x(b.a aVar) {
        this.f1263z.x(aVar);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i12) {
        y(0, null, i12, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i12) {
        y(i12, null, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i12) {
        this.A.setIcon(i12);
        return this;
    }
}
