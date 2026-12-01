package androidx.appcompat.view.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.content.ContextCompat;
import androidx.core.view.t0;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class b implements q1.a {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f709y = {1, 4, 5, 3, 2, 0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Resources f711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f712c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f713d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f714e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList<MenuItemImpl> f715f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList<MenuItemImpl> f716g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f717h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList<MenuItemImpl> f718i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList<MenuItemImpl> f719j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f720k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CharSequence f722m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Drawable f723n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View f724o;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public MenuItemImpl f731v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f733x;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f721l = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f725p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f726q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f727r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f728s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ArrayList<MenuItemImpl> f729t = new ArrayList<>();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final CopyOnWriteArrayList<WeakReference<MenuPresenter>> f730u = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f732w = false;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public interface a {
        boolean onMenuItemSelected(@NonNull b bVar, @NonNull MenuItem menuItem);

        void onMenuModeChange(@NonNull b bVar);
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.b$b, reason: collision with other inner class name */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public interface InterfaceC0007b {
        boolean invokeItem(MenuItemImpl menuItemImpl);
    }

    public b(Context context) {
        boolean zB;
        boolean z10 = false;
        this.f710a = context;
        Resources resources = context.getResources();
        this.f711b = resources;
        this.f715f = new ArrayList<>();
        this.f716g = new ArrayList<>();
        this.f717h = true;
        this.f718i = new ArrayList<>();
        this.f719j = new ArrayList<>();
        this.f720k = true;
        if (resources.getConfiguration().keyboard != 1) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            Method method = t0.f1977a;
            if (Build.VERSION.SDK_INT >= 28) {
                zB = t0.b.b(viewConfiguration);
            } else {
                Resources resources2 = context.getResources();
                int identifier = resources2.getIdentifier("config_showMenuShortcutsWhenKeyboardPresent", "bool", "android");
                zB = identifier != 0 && resources2.getBoolean(identifier);
            }
            if (zB) {
                z10 = true;
            }
        }
        this.f713d = z10;
    }

    public final void A() {
        if (this.f725p) {
            return;
        }
        this.f725p = true;
        this.f726q = false;
        this.f727r = false;
    }

    public MenuItem a(int i10, int i11, int i12, CharSequence charSequence) {
        int i13;
        int i14 = ((-65536) & i12) >> 16;
        if (i14 < 0 || i14 >= 6) {
            throw new IllegalArgumentException("order does not contain a valid category.");
        }
        int i15 = (f709y[i14] << 16) | (65535 & i12);
        MenuItemImpl menuItemImpl = new MenuItemImpl(this, i10, i11, i12, i15, charSequence, this.f721l);
        ArrayList<MenuItemImpl> arrayList = this.f715f;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size).getOrdering() <= i15) {
                i13 = size + 1;
                arrayList.add(i13, menuItemImpl);
                q(true);
                return menuItemImpl;
            }
        }
        i13 = 0;
        arrayList.add(i13, menuItemImpl);
        q(true);
        return menuItemImpl;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i10, int i11, int i12, ComponentName componentName, Intent[] intentArr, Intent intent, int i13, MenuItem[] menuItemArr) {
        int i14;
        PackageManager packageManager = this.f710a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i13 & 1) == 0) {
            removeGroup(i10);
        }
        for (int i15 = 0; i15 < size; i15++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i15);
            int i16 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i16 < 0 ? intent : intentArr[i16]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            MenuItem intent3 = a(i10, i11, i12, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent2);
            if (menuItemArr != null && (i14 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i14] = intent3;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public final void b(MenuPresenter menuPresenter) {
        c(menuPresenter, this.f710a);
    }

    public final void c(MenuPresenter menuPresenter, Context context) {
        this.f730u.add(new WeakReference<>(menuPresenter));
        menuPresenter.initForMenu(context, this);
        this.f720k = true;
    }

    @Override // android.view.Menu
    public final void clear() {
        MenuItemImpl menuItemImpl = this.f731v;
        if (menuItemImpl != null) {
            e(menuItemImpl);
        }
        this.f715f.clear();
        q(true);
    }

    public final void clearHeader() {
        this.f723n = null;
        this.f722m = null;
        this.f724o = null;
        q(false);
    }

    @Override // android.view.Menu
    public final void close() {
        d(true);
    }

    public final void d(boolean z10) {
        if (this.f728s) {
            return;
        }
        this.f728s = true;
        CopyOnWriteArrayList<WeakReference<MenuPresenter>> copyOnWriteArrayList = this.f730u;
        for (WeakReference<MenuPresenter> weakReference : copyOnWriteArrayList) {
            MenuPresenter menuPresenter = weakReference.get();
            if (menuPresenter == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                menuPresenter.onCloseMenu(this, z10);
            }
        }
        this.f728s = false;
    }

    public boolean e(MenuItemImpl menuItemImpl) {
        CopyOnWriteArrayList<WeakReference<MenuPresenter>> copyOnWriteArrayList = this.f730u;
        boolean zCollapseItemActionView = false;
        if (!copyOnWriteArrayList.isEmpty() && this.f731v == menuItemImpl) {
            A();
            for (WeakReference<MenuPresenter> weakReference : copyOnWriteArrayList) {
                MenuPresenter menuPresenter = weakReference.get();
                if (menuPresenter != null) {
                    zCollapseItemActionView = menuPresenter.collapseItemActionView(this, menuItemImpl);
                    if (zCollapseItemActionView) {
                        break;
                    }
                } else {
                    copyOnWriteArrayList.remove(weakReference);
                }
            }
            z();
            if (zCollapseItemActionView) {
                this.f731v = null;
            }
        }
        return zCollapseItemActionView;
    }

    public boolean f(@NonNull b bVar, @NonNull MenuItemImpl menuItemImpl) {
        a aVar = this.f714e;
        return aVar != null && aVar.onMenuItemSelected(bVar, menuItemImpl);
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i10) {
        MenuItem menuItemFindItem;
        ArrayList<MenuItemImpl> arrayList = this.f715f;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            MenuItemImpl menuItemImpl = arrayList.get(i11);
            if (menuItemImpl.getItemId() == i10) {
                return menuItemImpl;
            }
            if (menuItemImpl.hasSubMenu() && (menuItemFindItem = menuItemImpl.getSubMenu().findItem(i10)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    public boolean g(MenuItemImpl menuItemImpl) {
        CopyOnWriteArrayList<WeakReference<MenuPresenter>> copyOnWriteArrayList = this.f730u;
        boolean zExpandItemActionView = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        A();
        for (WeakReference<MenuPresenter> weakReference : copyOnWriteArrayList) {
            MenuPresenter menuPresenter = weakReference.get();
            if (menuPresenter != null) {
                zExpandItemActionView = menuPresenter.expandItemActionView(this, menuItemImpl);
                if (zExpandItemActionView) {
                    break;
                }
            } else {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        z();
        if (zExpandItemActionView) {
            this.f731v = menuItemImpl;
        }
        return zExpandItemActionView;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i10) {
        return this.f715f.get(i10);
    }

    public final MenuItemImpl h(int i10, KeyEvent keyEvent) {
        ArrayList<MenuItemImpl> arrayList = this.f729t;
        arrayList.clear();
        i(arrayList, i10, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return arrayList.get(0);
        }
        boolean zO = o();
        for (int i11 = 0; i11 < size; i11++) {
            MenuItemImpl menuItemImpl = arrayList.get(i11);
            char alphabeticShortcut = zO ? menuItemImpl.getAlphabeticShortcut() : menuItemImpl.getNumericShortcut();
            char[] cArr = keyData.meta;
            if ((alphabeticShortcut == cArr[0] && (metaState & 2) == 0) || ((alphabeticShortcut == cArr[2] && (metaState & 2) != 0) || (zO && alphabeticShortcut == '\b' && i10 == 67))) {
                return menuItemImpl;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        if (this.f733x) {
            return true;
        }
        ArrayList<MenuItemImpl> arrayList = this.f715f;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (arrayList.get(i10).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public final void i(ArrayList arrayList, int i10, KeyEvent keyEvent) {
        boolean zO = o();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i10 == 67) {
            ArrayList<MenuItemImpl> arrayList2 = this.f715f;
            int size = arrayList2.size();
            for (int i11 = 0; i11 < size; i11++) {
                MenuItemImpl menuItemImpl = arrayList2.get(i11);
                if (menuItemImpl.hasSubMenu()) {
                    ((b) menuItemImpl.getSubMenu()).i(arrayList, i10, keyEvent);
                }
                char alphabeticShortcut = zO ? menuItemImpl.getAlphabeticShortcut() : menuItemImpl.getNumericShortcut();
                if ((modifiers & 69647) == ((zO ? menuItemImpl.getAlphabeticModifiers() : menuItemImpl.getNumericModifiers()) & 69647) && alphabeticShortcut != 0) {
                    char[] cArr = keyData.meta;
                    if ((alphabeticShortcut == cArr[0] || alphabeticShortcut == cArr[2] || (zO && alphabeticShortcut == '\b' && i10 == 67)) && menuItemImpl.isEnabled()) {
                        arrayList.add(menuItemImpl);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i10, KeyEvent keyEvent) {
        return h(i10, keyEvent) != null;
    }

    public final void j() {
        ArrayList<MenuItemImpl> arrayListM = m();
        if (this.f720k) {
            CopyOnWriteArrayList<WeakReference<MenuPresenter>> copyOnWriteArrayList = this.f730u;
            boolean zFlagActionItems = false;
            for (WeakReference<MenuPresenter> weakReference : copyOnWriteArrayList) {
                MenuPresenter menuPresenter = weakReference.get();
                if (menuPresenter == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    zFlagActionItems |= menuPresenter.flagActionItems();
                }
            }
            ArrayList<MenuItemImpl> arrayList = this.f718i;
            ArrayList<MenuItemImpl> arrayList2 = this.f719j;
            if (zFlagActionItems) {
                arrayList.clear();
                arrayList2.clear();
                int size = arrayListM.size();
                for (int i10 = 0; i10 < size; i10++) {
                    MenuItemImpl menuItemImpl = arrayListM.get(i10);
                    if (menuItemImpl.isActionButton()) {
                        arrayList.add(menuItemImpl);
                    } else {
                        arrayList2.add(menuItemImpl);
                    }
                }
            } else {
                arrayList.clear();
                arrayList2.clear();
                arrayList2.addAll(m());
            }
            this.f720k = false;
        }
    }

    public String k() {
        return "android:menu:actionviewstates";
    }

    public b l() {
        return this;
    }

    @NonNull
    public final ArrayList<MenuItemImpl> m() {
        boolean z10 = this.f717h;
        ArrayList<MenuItemImpl> arrayList = this.f716g;
        if (!z10) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList<MenuItemImpl> arrayList2 = this.f715f;
        int size = arrayList2.size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItemImpl menuItemImpl = arrayList2.get(i10);
            if (menuItemImpl.isVisible()) {
                arrayList.add(menuItemImpl);
            }
        }
        this.f717h = false;
        this.f720k = true;
        return arrayList;
    }

    public boolean n() {
        return this.f732w;
    }

    public boolean o() {
        return this.f712c;
    }

    public boolean p() {
        return this.f713d;
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i10, int i11) {
        return r(findItem(i10), null, i11);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i10, KeyEvent keyEvent, int i11) {
        MenuItemImpl menuItemImplH = h(i10, keyEvent);
        boolean zR = menuItemImplH != null ? r(menuItemImplH, null, i11) : false;
        if ((i11 & 2) != 0) {
            d(true);
        }
        return zR;
    }

    public void q(boolean z10) {
        if (this.f725p) {
            this.f726q = true;
            if (z10) {
                this.f727r = true;
                return;
            }
            return;
        }
        if (z10) {
            this.f717h = true;
            this.f720k = true;
        }
        CopyOnWriteArrayList<WeakReference<MenuPresenter>> copyOnWriteArrayList = this.f730u;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        A();
        for (WeakReference<MenuPresenter> weakReference : copyOnWriteArrayList) {
            MenuPresenter menuPresenter = weakReference.get();
            if (menuPresenter == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                menuPresenter.updateMenuView(z10);
            }
        }
        z();
    }

    public final boolean r(MenuItem menuItem, MenuPresenter menuPresenter, int i10) {
        MenuItemImpl menuItemImpl = (MenuItemImpl) menuItem;
        boolean zOnSubMenuSelected = false;
        if (menuItemImpl == null || !menuItemImpl.isEnabled()) {
            return false;
        }
        boolean zInvoke = menuItemImpl.invoke();
        androidx.core.view.b supportActionProvider = menuItemImpl.getSupportActionProvider();
        boolean z10 = supportActionProvider != null && supportActionProvider.hasSubMenu();
        if (menuItemImpl.hasCollapsibleActionView()) {
            boolean zExpandActionView = menuItemImpl.expandActionView() | zInvoke;
            if (zExpandActionView) {
                d(true);
            }
            return zExpandActionView;
        }
        if (!menuItemImpl.hasSubMenu() && !z10) {
            if ((i10 & 1) == 0) {
                d(true);
            }
            return zInvoke;
        }
        if ((i10 & 4) == 0) {
            d(false);
        }
        if (!menuItemImpl.hasSubMenu()) {
            menuItemImpl.setSubMenu(new d(this.f710a, this, menuItemImpl));
        }
        d dVar = (d) menuItemImpl.getSubMenu();
        if (z10) {
            supportActionProvider.onPrepareSubMenu(dVar);
        }
        CopyOnWriteArrayList<WeakReference<MenuPresenter>> copyOnWriteArrayList = this.f730u;
        if (!copyOnWriteArrayList.isEmpty()) {
            zOnSubMenuSelected = menuPresenter != null ? menuPresenter.onSubMenuSelected(dVar) : false;
            for (WeakReference<MenuPresenter> weakReference : copyOnWriteArrayList) {
                MenuPresenter menuPresenter2 = weakReference.get();
                if (menuPresenter2 == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else if (!zOnSubMenuSelected) {
                    zOnSubMenuSelected = menuPresenter2.onSubMenuSelected(dVar);
                }
            }
        }
        boolean z11 = zInvoke | zOnSubMenuSelected;
        if (!z11) {
            d(true);
        }
        return z11;
    }

    @Override // android.view.Menu
    public final void removeGroup(int i10) {
        ArrayList<MenuItemImpl> arrayList = this.f715f;
        int size = arrayList.size();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i12 >= size) {
                i12 = -1;
                break;
            } else if (arrayList.get(i12).getGroupId() == i10) {
                break;
            } else {
                i12++;
            }
        }
        if (i12 >= 0) {
            int size2 = arrayList.size() - i12;
            while (true) {
                int i13 = i11 + 1;
                if (i11 >= size2 || arrayList.get(i12).getGroupId() != i10) {
                    break;
                }
                if (i12 >= 0) {
                    ArrayList<MenuItemImpl> arrayList2 = this.f715f;
                    if (i12 < arrayList2.size()) {
                        arrayList2.remove(i12);
                    }
                }
                i11 = i13;
            }
            q(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i10) {
        ArrayList<MenuItemImpl> arrayList = this.f715f;
        int size = arrayList.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                i11 = -1;
                break;
            } else if (arrayList.get(i11).getItemId() == i10) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 >= 0) {
            ArrayList<MenuItemImpl> arrayList2 = this.f715f;
            if (i11 >= arrayList2.size()) {
                return;
            }
            arrayList2.remove(i11);
            q(true);
        }
    }

    public final void s(MenuPresenter menuPresenter) {
        CopyOnWriteArrayList<WeakReference<MenuPresenter>> copyOnWriteArrayList = this.f730u;
        for (WeakReference<MenuPresenter> weakReference : copyOnWriteArrayList) {
            MenuPresenter menuPresenter2 = weakReference.get();
            if (menuPresenter2 == null || menuPresenter2 == menuPresenter) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i10, boolean z10, boolean z11) {
        ArrayList<MenuItemImpl> arrayList = this.f715f;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            MenuItemImpl menuItemImpl = arrayList.get(i11);
            if (menuItemImpl.getGroupId() == i10) {
                menuItemImpl.setExclusiveCheckable(z11);
                menuItemImpl.setCheckable(z10);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z10) {
        this.f732w = z10;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i10, boolean z10) {
        ArrayList<MenuItemImpl> arrayList = this.f715f;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            MenuItemImpl menuItemImpl = arrayList.get(i11);
            if (menuItemImpl.getGroupId() == i10) {
                menuItemImpl.setEnabled(z10);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i10, boolean z10) {
        ArrayList<MenuItemImpl> arrayList = this.f715f;
        int size = arrayList.size();
        boolean z11 = false;
        for (int i11 = 0; i11 < size; i11++) {
            MenuItemImpl menuItemImpl = arrayList.get(i11);
            if (menuItemImpl.getGroupId() == i10 && menuItemImpl.setVisibleInt(z10)) {
                z11 = true;
            }
        }
        if (z11) {
            q(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z10) {
        this.f712c = z10;
        q(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f715f.size();
    }

    public final void t(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(k());
        int size = this.f715f.size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = getItem(i10);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((d) item.getSubMenu()).t(bundle);
            }
        }
        int i11 = bundle.getInt("android:menu:expandedactionview");
        if (i11 <= 0 || (menuItemFindItem = findItem(i11)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    public final void u(Bundle bundle) {
        Parcelable parcelable;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray != null) {
            CopyOnWriteArrayList<WeakReference<MenuPresenter>> copyOnWriteArrayList = this.f730u;
            if (copyOnWriteArrayList.isEmpty()) {
                return;
            }
            for (WeakReference<MenuPresenter> weakReference : copyOnWriteArrayList) {
                MenuPresenter menuPresenter = weakReference.get();
                if (menuPresenter == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    int id = menuPresenter.getId();
                    if (id > 0 && (parcelable = (Parcelable) sparseParcelableArray.get(id)) != null) {
                        menuPresenter.onRestoreInstanceState(parcelable);
                    }
                }
            }
        }
    }

    public final void v(Bundle bundle) {
        int size = this.f715f.size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = getItem(i10);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((d) item.getSubMenu()).v(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(k(), sparseArray);
        }
    }

    public final void w(Bundle bundle) {
        Parcelable parcelableOnSaveInstanceState;
        CopyOnWriteArrayList<WeakReference<MenuPresenter>> copyOnWriteArrayList = this.f730u;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
        for (WeakReference<MenuPresenter> weakReference : copyOnWriteArrayList) {
            MenuPresenter menuPresenter = weakReference.get();
            if (menuPresenter == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                int id = menuPresenter.getId();
                if (id > 0 && (parcelableOnSaveInstanceState = menuPresenter.onSaveInstanceState()) != null) {
                    sparseArray.put(id, parcelableOnSaveInstanceState);
                }
            }
        }
        bundle.putSparseParcelableArray("android:menu:presenters", sparseArray);
    }

    public void x(a aVar) {
        this.f714e = aVar;
    }

    public final void y(int i10, CharSequence charSequence, int i11, Drawable drawable, View view) {
        if (view != null) {
            this.f724o = view;
            this.f722m = null;
            this.f723n = null;
        } else {
            if (i10 > 0) {
                this.f722m = this.f711b.getText(i10);
            } else if (charSequence != null) {
                this.f722m = charSequence;
            }
            if (i11 > 0) {
                this.f723n = ContextCompat.c.b(this.f710a, i11);
            } else if (drawable != null) {
                this.f723n = drawable;
            }
            this.f724o = null;
        }
        q(false);
    }

    public final void z() {
        this.f725p = false;
        if (this.f726q) {
            this.f726q = false;
            q(this.f727r);
        }
    }

    @Override // android.view.Menu
    public final MenuItem add(int i10) {
        return a(0, 0, 0, this.f711b.getString(i10));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i10) {
        return addSubMenu(0, 0, 0, this.f711b.getString(i10));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i10, int i11, int i12, CharSequence charSequence) {
        return a(i10, i11, i12, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10, int i11, int i12, CharSequence charSequence) {
        MenuItemImpl menuItemImpl = (MenuItemImpl) a(i10, i11, i12, charSequence);
        d dVar = new d(this.f710a, this, menuItemImpl);
        menuItemImpl.setSubMenu(dVar);
        return dVar;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i10, int i11, int i12, int i13) {
        return a(i10, i11, i12, this.f711b.getString(i13));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i10, int i11, int i12, int i13) {
        return addSubMenu(i10, i11, i12, this.f711b.getString(i13));
    }
}
