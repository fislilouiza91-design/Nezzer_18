package androidx.appcompat.view.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class MenuWrapperICS extends BaseMenuWrapper implements Menu {
    private final q1.a mWrappedObject;

    public MenuWrapperICS(Context context, q1.a aVar) {
        super(context);
        if (aVar == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.mWrappedObject = aVar;
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return getMenuItemWrapper(this.mWrappedObject.add(charSequence));
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i12, int i13, int i14, ComponentName componentName, Intent[] intentArr, Intent intent, int i15, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr != null ? new MenuItem[menuItemArr.length] : null;
        int iAddIntentOptions = this.mWrappedObject.addIntentOptions(i12, i13, i14, componentName, intentArr, intent, i15, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i16 = 0; i16 < length; i16++) {
                menuItemArr[i16] = getMenuItemWrapper(menuItemArr2[i16]);
            }
        }
        return iAddIntentOptions;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return getSubMenuWrapper(this.mWrappedObject.addSubMenu(charSequence));
    }

    @Override // android.view.Menu
    public void clear() {
        internalClear();
        this.mWrappedObject.clear();
    }

    @Override // android.view.Menu
    public void close() {
        this.mWrappedObject.close();
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i12) {
        return getMenuItemWrapper(this.mWrappedObject.findItem(i12));
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i12) {
        return getMenuItemWrapper(this.mWrappedObject.getItem(i12));
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        return this.mWrappedObject.hasVisibleItems();
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i12, KeyEvent keyEvent) {
        return this.mWrappedObject.isShortcutKey(i12, keyEvent);
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i12, int i13) {
        return this.mWrappedObject.performIdentifierAction(i12, i13);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i12, KeyEvent keyEvent, int i13) {
        return this.mWrappedObject.performShortcut(i12, keyEvent, i13);
    }

    @Override // android.view.Menu
    public void removeGroup(int i12) {
        internalRemoveGroup(i12);
        this.mWrappedObject.removeGroup(i12);
    }

    @Override // android.view.Menu
    public void removeItem(int i12) {
        internalRemoveItem(i12);
        this.mWrappedObject.removeItem(i12);
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i12, boolean z12, boolean z13) {
        this.mWrappedObject.setGroupCheckable(i12, z12, z13);
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i12, boolean z12) {
        this.mWrappedObject.setGroupEnabled(i12, z12);
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i12, boolean z12) {
        this.mWrappedObject.setGroupVisible(i12, z12);
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z12) {
        this.mWrappedObject.setQwertyMode(z12);
    }

    @Override // android.view.Menu
    public int size() {
        return this.mWrappedObject.size();
    }

    @Override // android.view.Menu
    public MenuItem add(int i12) {
        return getMenuItemWrapper(this.mWrappedObject.add(i12));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i12) {
        return getSubMenuWrapper(this.mWrappedObject.addSubMenu(i12));
    }

    @Override // android.view.Menu
    public MenuItem add(int i12, int i13, int i14, CharSequence charSequence) {
        return getMenuItemWrapper(this.mWrappedObject.add(i12, i13, i14, charSequence));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i12, int i13, int i14, CharSequence charSequence) {
        return getSubMenuWrapper(this.mWrappedObject.addSubMenu(i12, i13, i14, charSequence));
    }

    @Override // android.view.Menu
    public MenuItem add(int i12, int i13, int i14, int i15) {
        return getMenuItemWrapper(this.mWrappedObject.add(i12, i13, i14, i15));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i12, int i13, int i14, int i15) {
        return getSubMenuWrapper(this.mWrappedObject.addSubMenu(i12, i13, i14, i15));
    }
}
