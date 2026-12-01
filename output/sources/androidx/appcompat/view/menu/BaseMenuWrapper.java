package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.collection.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
abstract class BaseMenuWrapper {
    final Context mContext;
    private h<q1.b, MenuItem> mMenuItems;
    private h<q1.c, SubMenu> mSubMenus;

    public BaseMenuWrapper(Context context) {
        this.mContext = context;
    }

    public final MenuItem getMenuItemWrapper(MenuItem menuItem) {
        if (!(menuItem instanceof q1.b)) {
            return menuItem;
        }
        q1.b bVar = (q1.b) menuItem;
        if (this.mMenuItems == null) {
            this.mMenuItems = new h<>();
        }
        MenuItem menuItem2 = this.mMenuItems.get(bVar);
        if (menuItem2 != null) {
            return menuItem2;
        }
        MenuItemWrapperICS menuItemWrapperICS = new MenuItemWrapperICS(this.mContext, bVar);
        this.mMenuItems.put(bVar, menuItemWrapperICS);
        return menuItemWrapperICS;
    }

    public final SubMenu getSubMenuWrapper(SubMenu subMenu) {
        if (!(subMenu instanceof q1.c)) {
            return subMenu;
        }
        q1.c cVar = (q1.c) subMenu;
        if (this.mSubMenus == null) {
            this.mSubMenus = new h<>();
        }
        SubMenu subMenu2 = this.mSubMenus.get(cVar);
        if (subMenu2 != null) {
            return subMenu2;
        }
        SubMenuWrapperICS subMenuWrapperICS = new SubMenuWrapperICS(this.mContext, cVar);
        this.mSubMenus.put(cVar, subMenuWrapperICS);
        return subMenuWrapperICS;
    }

    public final void internalClear() {
        h<q1.b, MenuItem> hVar = this.mMenuItems;
        if (hVar != null) {
            hVar.clear();
        }
        h<q1.c, SubMenu> hVar2 = this.mSubMenus;
        if (hVar2 != null) {
            hVar2.clear();
        }
    }

    public final void internalRemoveGroup(int i12) {
        if (this.mMenuItems == null) {
            return;
        }
        int i13 = 0;
        while (i13 < this.mMenuItems.size()) {
            if (this.mMenuItems.keyAt(i13).getGroupId() == i12) {
                this.mMenuItems.removeAt(i13);
                i13--;
            }
            i13++;
        }
    }

    public final void internalRemoveItem(int i12) {
        if (this.mMenuItems == null) {
            return;
        }
        for (int i13 = 0; i13 < this.mMenuItems.size(); i13++) {
            if (this.mMenuItems.keyAt(i13).getItemId() == i12) {
                this.mMenuItems.removeAt(i13);
                return;
            }
        }
    }
}
