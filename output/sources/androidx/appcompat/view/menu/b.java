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
    public static final int[] f1237y = {1, 4, 5, 3, 2, 0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f1238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Resources f1239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1240c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f1241d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f1242e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList<MenuItemImpl> f1243f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList<MenuItemImpl> f1244g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1245h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList<MenuItemImpl> f1246i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList<MenuItemImpl> f1247j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1248k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CharSequence f1250m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Drawable f1251n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View f1252o;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public MenuItemImpl f1259v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f1261x;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1249l = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1253p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1254q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f1255r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f1256s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ArrayList<MenuItemImpl> f1257t = new ArrayList<>();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final CopyOnWriteArrayList<WeakReference<MenuPresenter>> f1258u = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f1260w = false;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public interface a {
        boolean onMenuItemSelected(@NonNull b bVar, @NonNull MenuItem menuItem);

        void onMenuModeChange(@NonNull b bVar);
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.b$b, reason: collision with other inner class name */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public interface InterfaceC0018b {
        boolean invokeItem(MenuItemImpl menuItemImpl);
    }

    public b(Context context) {
        boolean zB;
        boolean z12 = false;
        this.f1238a = context;
        Resources resources = context.getResources();
        this.f1239b = resources;
        this.f1243f = new ArrayList<>();
        this.f1244g = new ArrayList<>();
        this.f1245h = true;
        this.f1246i = new ArrayList<>();
        this.f1247j = new ArrayList<>();
        this.f1248k = true;
        if (resources.getConfiguration().keyboard != 1) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            Method method = t0.f2505a;
            if (Build.VERSION.SDK_INT >= 28) {
                zB = t0.b.b(viewConfiguration);
            } else {
                Resources resources2 = context.getResources();
                int identifier = resources2.getIdentifier("config_showMenuShortcutsWhenKeyboardPresent", "bool", "android");
                zB = identifier != 0 && resources2.getBoolean(identifier);
            }
            if (zB) {
                z12 = true;
            }
        }
        this.f1241d = z12;
    }

    public final void A() {
        if (this.f1253p) {
            return;
        }
        this.f1253p = true;
        this.f1254q = false;
        this.f1255r = false;
    }

    public MenuItem a(int i12, int i13, int i14, CharSequence charSequence) {
        int i15;
        int i16 = ((-65536) & i14) >> 16;
        if (i16 < 0 || i16 >= 6) {
            throw new IllegalArgumentException("order does not contain a valid category.");
        }
        int i17 = (f1237y[i16] << 16) | (65535 & i14);
        MenuItemImpl menuItemImpl = new MenuItemImpl(this, i12, i13, i14, i17, charSequence, this.f1249l);
        ArrayList<MenuItemImpl> arrayList = this.f1243f;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size).getOrdering() <= i17) {
                i15 = size + 1;
                arrayList.add(i15, menuItemImpl);
                q(true);
                return menuItemImpl;
            }
        }
        i15 = 0;
        arrayList.add(i15, menuItemImpl);
        q(true);
        return menuItemImpl;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i12, int i13, int i14, ComponentName componentName, Intent[] intentArr, Intent intent, int i15, MenuItem[] menuItemArr) {
        int i16;
        PackageManager packageManager = this.f1238a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i15 & 1) == 0) {
            removeGroup(i12);
        }
        for (int i17 = 0; i17 < size; i17++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i17);
            int i18 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i18 < 0 ? intent : intentArr[i18]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            MenuItem intent3 = a(i12, i13, i14, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent2);
            if (menuItemArr != null && (i16 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i16] = intent3;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public final void b(MenuPresenter menuPresenter) {
        c(menuPresenter, this.f1238a);
    }

    public final void c(MenuPresenter menuPresenter, Context context) {
        this.f1258u.add(new WeakReference<>(menuPresenter));
        menuPresenter.initForMenu(context, this);
        this.f1248k = true;
    }

    @Override // android.view.Menu
    public final void clear() {
        MenuItemImpl menuItemImpl = this.f1259v;
        if (menuItemImpl != null) {
            e(menuItemImpl);
        }
        this.f1243f.clear();
        q(true);
    }

    public final void clearHeader() {
        this.f1251n = null;
        this.f1250m = null;
        this.f1252o = null;
        q(false);
    }

    @Override // android.view.Menu
    public final void close() {
        d(true);
    }

    public final void d(boolean z12) {
        if (this.f1256s) {
            return;
        }
        this.f1256s = true;
        CopyOnWriteArrayList<WeakReference<MenuPresenter>> copyOnWriteArrayList = this.f1258u;
        for (WeakReference<MenuPresenter> weakReference : copyOnWriteArrayList) {
            MenuPresenter menuPresenter = weakReference.get();
            if (menuPresenter == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                menuPresenter.onCloseMenu(this, z12);
            }
        }
        this.f1256s = false;
    }

    public boolean e(MenuItemImpl menuItemImpl) {
        CopyOnWriteArrayList<WeakReference<MenuPresenter>> copyOnWriteArrayList = this.f1258u;
        boolean zCollapseItemActionView = false;
        if (!copyOnWriteArrayList.isEmpty() && this.f1259v == menuItemImpl) {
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
                this.f1259v = null;
            }
        }
        return zCollapseItemActionView;
    }

    public boolean f(@NonNull b bVar, @NonNull MenuItemImpl menuItemImpl) {
        a aVar = this.f1242e;
        return aVar != null && aVar.onMenuItemSelected(bVar, menuItemImpl);
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i12) {
        MenuItem menuItemFindItem;
        ArrayList<MenuItemImpl> arrayList = this.f1243f;
        int size = arrayList.size();
        for (int i13 = 0; i13 < size; i13++) {
            MenuItemImpl menuItemImpl = arrayList.get(i13);
            if (menuItemImpl.getItemId() == i12) {
                return menuItemImpl;
            }
            if (menuItemImpl.hasSubMenu() && (menuItemFindItem = menuItemImpl.getSubMenu().findItem(i12)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    public boolean g(MenuItemImpl menuItemImpl) {
        CopyOnWriteArrayList<WeakReference<MenuPresenter>> copyOnWriteArrayList = this.f1258u;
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
            this.f1259v = menuItemImpl;
        }
        return zExpandItemActionView;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i12) {
        return this.f1243f.get(i12);
    }

    public final MenuItemImpl h(int i12, KeyEvent keyEvent) {
        ArrayList<MenuItemImpl> arrayList = this.f1257t;
        arrayList.clear();
        i(arrayList, i12, keyEvent);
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
        for (int i13 = 0; i13 < size; i13++) {
            MenuItemImpl menuItemImpl = arrayList.get(i13);
            char alphabeticShortcut = zO ? menuItemImpl.getAlphabeticShortcut() : menuItemImpl.getNumericShortcut();
            char[] cArr = keyData.meta;
            if ((alphabeticShortcut == cArr[0] && (metaState & 2) == 0) || ((alphabeticShortcut == cArr[2] && (metaState & 2) != 0) || (zO && alphabeticShortcut == '\b' && i12 == 67))) {
                return menuItemImpl;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        if (this.f1261x) {
            return true;
        }
        ArrayList<MenuItemImpl> arrayList = this.f1243f;
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            if (arrayList.get(i12).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public final void i(ArrayList arrayList, int i12, KeyEvent keyEvent) {
        boolean zO = o();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i12 == 67) {
            ArrayList<MenuItemImpl> arrayList2 = this.f1243f;
            int size = arrayList2.size();
            for (int i13 = 0; i13 < size; i13++) {
                MenuItemImpl menuItemImpl = arrayList2.get(i13);
                if (menuItemImpl.hasSubMenu()) {
                    ((b) menuItemImpl.getSubMenu()).i(arrayList, i12, keyEvent);
                }
                char alphabeticShortcut = zO ? menuItemImpl.getAlphabeticShortcut() : menuItemImpl.getNumericShortcut();
                if ((modifiers & 69647) == ((zO ? menuItemImpl.getAlphabeticModifiers() : menuItemImpl.getNumericModifiers()) & 69647) && alphabeticShortcut != 0) {
                    char[] cArr = keyData.meta;
                    if ((alphabeticShortcut == cArr[0] || alphabeticShortcut == cArr[2] || (zO && alphabeticShortcut == '\b' && i12 == 67)) && menuItemImpl.isEnabled()) {
                        arrayList.add(menuItemImpl);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i12, KeyEvent keyEvent) {
        return h(i12, keyEvent) != null;
    }

    public final void j() {
        ArrayList<MenuItemImpl> arrayListM = m();
        if (this.f1248k) {
            CopyOnWriteArrayList<WeakReference<MenuPresenter>> copyOnWriteArrayList = this.f1258u;
            boolean zFlagActionItems = false;
            for (WeakReference<MenuPresenter> weakReference : copyOnWriteArrayList) {
                MenuPresenter menuPresenter = weakReference.get();
                if (menuPresenter == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    zFlagActionItems |= menuPresenter.flagActionItems();
                }
            }
            ArrayList<MenuItemImpl> arrayList = this.f1246i;
            ArrayList<MenuItemImpl> arrayList2 = this.f1247j;
            if (zFlagActionItems) {
                arrayList.clear();
                arrayList2.clear();
                int size = arrayListM.size();
                for (int i12 = 0; i12 < size; i12++) {
                    MenuItemImpl menuItemImpl = arrayListM.get(i12);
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
            this.f1248k = false;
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
        boolean z12 = this.f1245h;
        ArrayList<MenuItemImpl> arrayList = this.f1244g;
        if (!z12) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList<MenuItemImpl> arrayList2 = this.f1243f;
        int size = arrayList2.size();
        for (int i12 = 0; i12 < size; i12++) {
            MenuItemImpl menuItemImpl = arrayList2.get(i12);
            if (menuItemImpl.isVisible()) {
                arrayList.add(menuItemImpl);
            }
        }
        this.f1245h = false;
        this.f1248k = true;
        return arrayList;
    }

    public boolean n() {
        return this.f1260w;
    }

    public boolean o() {
        return this.f1240c;
    }

    public boolean p() {
        return this.f1241d;
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i12, int i13) {
        return r(findItem(i12), null, i13);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i12, KeyEvent keyEvent, int i13) {
        MenuItemImpl menuItemImplH = h(i12, keyEvent);
        boolean zR = menuItemImplH != null ? r(menuItemImplH, null, i13) : false;
        if ((i13 & 2) != 0) {
            d(true);
        }
        return zR;
    }

    public void q(boolean z12) {
        if (this.f1253p) {
            this.f1254q = true;
            if (z12) {
                this.f1255r = true;
                return;
            }
            return;
        }
        if (z12) {
            this.f1245h = true;
            this.f1248k = true;
        }
        CopyOnWriteArrayList<WeakReference<MenuPresenter>> copyOnWriteArrayList = this.f1258u;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        A();
        for (WeakReference<MenuPresenter> weakReference : copyOnWriteArrayList) {
            MenuPresenter menuPresenter = weakReference.get();
            if (menuPresenter == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                menuPresenter.updateMenuView(z12);
            }
        }
        z();
    }

    public final boolean r(MenuItem menuItem, MenuPresenter menuPresenter, int i12) {
        MenuItemImpl menuItemImpl = (MenuItemImpl) menuItem;
        boolean zOnSubMenuSelected = false;
        if (menuItemImpl == null || !menuItemImpl.isEnabled()) {
            return false;
        }
        boolean zInvoke = menuItemImpl.invoke();
        androidx.core.view.b supportActionProvider = menuItemImpl.getSupportActionProvider();
        boolean z12 = supportActionProvider != null && supportActionProvider.hasSubMenu();
        if (menuItemImpl.hasCollapsibleActionView()) {
            boolean zExpandActionView = menuItemImpl.expandActionView() | zInvoke;
            if (zExpandActionView) {
                d(true);
            }
            return zExpandActionView;
        }
        if (!menuItemImpl.hasSubMenu() && !z12) {
            if ((i12 & 1) == 0) {
                d(true);
            }
            return zInvoke;
        }
        if ((i12 & 4) == 0) {
            d(false);
        }
        if (!menuItemImpl.hasSubMenu()) {
            menuItemImpl.setSubMenu(new d(this.f1238a, this, menuItemImpl));
        }
        d dVar = (d) menuItemImpl.getSubMenu();
        if (z12) {
            supportActionProvider.onPrepareSubMenu(dVar);
        }
        CopyOnWriteArrayList<WeakReference<MenuPresenter>> copyOnWriteArrayList = this.f1258u;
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
        boolean z13 = zInvoke | zOnSubMenuSelected;
        if (!z13) {
            d(true);
        }
        return z13;
    }

    @Override // android.view.Menu
    public final void removeGroup(int i12) {
        ArrayList<MenuItemImpl> arrayList = this.f1243f;
        int size = arrayList.size();
        int i13 = 0;
        int i14 = 0;
        while (true) {
            if (i14 >= size) {
                i14 = -1;
                break;
            } else if (arrayList.get(i14).getGroupId() == i12) {
                break;
            } else {
                i14++;
            }
        }
        if (i14 >= 0) {
            int size2 = arrayList.size() - i14;
            while (true) {
                int i15 = i13 + 1;
                if (i13 >= size2 || arrayList.get(i14).getGroupId() != i12) {
                    break;
                }
                if (i14 >= 0) {
                    ArrayList<MenuItemImpl> arrayList2 = this.f1243f;
                    if (i14 < arrayList2.size()) {
                        arrayList2.remove(i14);
                    }
                }
                i13 = i15;
            }
            q(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i12) {
        ArrayList<MenuItemImpl> arrayList = this.f1243f;
        int size = arrayList.size();
        int i13 = 0;
        while (true) {
            if (i13 >= size) {
                i13 = -1;
                break;
            } else if (arrayList.get(i13).getItemId() == i12) {
                break;
            } else {
                i13++;
            }
        }
        if (i13 >= 0) {
            ArrayList<MenuItemImpl> arrayList2 = this.f1243f;
            if (i13 >= arrayList2.size()) {
                return;
            }
            arrayList2.remove(i13);
            q(true);
        }
    }

    public final void s(MenuPresenter menuPresenter) {
        CopyOnWriteArrayList<WeakReference<MenuPresenter>> copyOnWriteArrayList = this.f1258u;
        for (WeakReference<MenuPresenter> weakReference : copyOnWriteArrayList) {
            MenuPresenter menuPresenter2 = weakReference.get();
            if (menuPresenter2 == null || menuPresenter2 == menuPresenter) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i12, boolean z12, boolean z13) {
        ArrayList<MenuItemImpl> arrayList = this.f1243f;
        int size = arrayList.size();
        for (int i13 = 0; i13 < size; i13++) {
            MenuItemImpl menuItemImpl = arrayList.get(i13);
            if (menuItemImpl.getGroupId() == i12) {
                menuItemImpl.setExclusiveCheckable(z13);
                menuItemImpl.setCheckable(z12);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z12) {
        this.f1260w = z12;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i12, boolean z12) {
        ArrayList<MenuItemImpl> arrayList = this.f1243f;
        int size = arrayList.size();
        for (int i13 = 0; i13 < size; i13++) {
            MenuItemImpl menuItemImpl = arrayList.get(i13);
            if (menuItemImpl.getGroupId() == i12) {
                menuItemImpl.setEnabled(z12);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i12, boolean z12) {
        ArrayList<MenuItemImpl> arrayList = this.f1243f;
        int size = arrayList.size();
        boolean z13 = false;
        for (int i13 = 0; i13 < size; i13++) {
            MenuItemImpl menuItemImpl = arrayList.get(i13);
            if (menuItemImpl.getGroupId() == i12 && menuItemImpl.setVisibleInt(z12)) {
                z13 = true;
            }
        }
        if (z13) {
            q(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z12) {
        this.f1240c = z12;
        q(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f1243f.size();
    }

    public final void t(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(k());
        int size = this.f1243f.size();
        for (int i12 = 0; i12 < size; i12++) {
            MenuItem item = getItem(i12);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((d) item.getSubMenu()).t(bundle);
            }
        }
        int i13 = bundle.getInt("android:menu:expandedactionview");
        if (i13 <= 0 || (menuItemFindItem = findItem(i13)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    public final void u(Bundle bundle) {
        Parcelable parcelable;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray != null) {
            CopyOnWriteArrayList<WeakReference<MenuPresenter>> copyOnWriteArrayList = this.f1258u;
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
        int size = this.f1243f.size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i12 = 0; i12 < size; i12++) {
            MenuItem item = getItem(i12);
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
        CopyOnWriteArrayList<WeakReference<MenuPresenter>> copyOnWriteArrayList = this.f1258u;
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
        this.f1242e = aVar;
    }

    public final void y(int i12, CharSequence charSequence, int i13, Drawable drawable, View view) {
        if (view != null) {
            this.f1252o = view;
            this.f1250m = null;
            this.f1251n = null;
        } else {
            if (i12 > 0) {
                this.f1250m = this.f1239b.getText(i12);
            } else if (charSequence != null) {
                this.f1250m = charSequence;
            }
            if (i13 > 0) {
                this.f1251n = ContextCompat.c.b(this.f1238a, i13);
            } else if (drawable != null) {
                this.f1251n = drawable;
            }
            this.f1252o = null;
        }
        q(false);
    }

    public final void z() {
        this.f1253p = false;
        if (this.f1254q) {
            this.f1254q = false;
            q(this.f1255r);
        }
    }

    @Override // android.view.Menu
    public final MenuItem add(int i12) {
        return a(0, 0, 0, this.f1239b.getString(i12));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i12) {
        return addSubMenu(0, 0, 0, this.f1239b.getString(i12));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i12, int i13, int i14, CharSequence charSequence) {
        return a(i12, i13, i14, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i12, int i13, int i14, CharSequence charSequence) {
        MenuItemImpl menuItemImpl = (MenuItemImpl) a(i12, i13, i14, charSequence);
        d dVar = new d(this.f1238a, this, menuItemImpl);
        menuItemImpl.setSubMenu(dVar);
        return dVar;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i12, int i13, int i14, int i15) {
        return a(i12, i13, i14, this.f1239b.getString(i15));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i12, int i13, int i14, int i15) {
        return addSubMenu(i12, i13, i14, this.f1239b.getString(i15));
    }
}
