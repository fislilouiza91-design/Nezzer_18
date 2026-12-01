package com.google.android.material.internal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate;
import java.util.ArrayList;
import java.util.WeakHashMap;
import v1.w;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class e implements MenuPresenter {
    public NavigationMenuView a;
    public LinearLayout b;
    public MenuPresenter.Callback c;
    public androidx.appcompat.view.menu.b d;
    public int e;
    public c f;
    public LayoutInflater g;
    public int h;
    public boolean i;
    public ColorStateList j;
    public ColorStateList k;
    public Drawable l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public int r;
    public int s;
    public int t;
    public boolean q = true;
    public int u = -1;
    public final a v = new a();

    public class a implements View.OnClickListener {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) view;
            e eVar = e.this;
            c cVar = eVar.f;
            boolean z = true;
            if (cVar != null) {
                cVar.c = true;
            }
            MenuItemImpl itemData = navigationMenuItemView.getItemData();
            boolean zR = eVar.d.r(itemData, eVar, 0);
            if (itemData != null && itemData.isCheckable() && zR) {
                eVar.f.q(itemData);
            } else {
                z = false;
            }
            c cVar2 = eVar.f;
            if (cVar2 != null) {
                cVar2.c = false;
            }
            if (z) {
                eVar.updateMenuView(false);
            }
        }
    }

    public static class b extends l {
    }

    public class c extends RecyclerView.Adapter<l> {
        public final ArrayList<InterfaceC0031e> a = new ArrayList<>();
        public MenuItemImpl b;
        public boolean c;

        public c() {
            p();
        }

        public final int getItemCount() {
            return this.a.size();
        }

        public final long getItemId(int i) {
            return i;
        }

        public final int getItemViewType(int i) {
            InterfaceC0031e interfaceC0031e = this.a.get(i);
            if (interfaceC0031e instanceof f) {
                return 2;
            }
            if (interfaceC0031e instanceof d) {
                return 3;
            }
            if (interfaceC0031e instanceof g) {
                return ((g) interfaceC0031e).a.hasSubMenu() ? 1 : 0;
            }
            throw new RuntimeException("Unknown item type.");
        }

        /* JADX WARN: Type inference failed for: r6v3, types: [android.view.View, com.google.android.material.internal.NavigationMenuItemView] */
        public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
            l lVar = (l) viewHolder;
            int itemViewType = getItemViewType(i);
            ArrayList<InterfaceC0031e> arrayList = this.a;
            if (itemViewType != 0) {
                if (itemViewType == 1) {
                    ((TextView) ((RecyclerView.ViewHolder) lVar).itemView).setText(((g) arrayList.get(i)).a.getTitle());
                    return;
                } else {
                    if (itemViewType != 2) {
                        return;
                    }
                    f fVar = (f) arrayList.get(i);
                    ((RecyclerView.ViewHolder) lVar).itemView.setPadding(0, fVar.a, 0, fVar.b);
                    return;
                }
            }
            ?? r6 = (NavigationMenuItemView) ((RecyclerView.ViewHolder) lVar).itemView;
            e eVar = e.this;
            r6.setIconTintList(eVar.k);
            if (eVar.i) {
                r6.setTextAppearance(eVar.h);
            }
            ColorStateList colorStateList = eVar.j;
            if (colorStateList != null) {
                r6.setTextColor(colorStateList);
            }
            Drawable drawable = eVar.l;
            Drawable drawableNewDrawable = drawable != null ? drawable.getConstantState().newDrawable() : null;
            WeakHashMap weakHashMap = ViewCompat.a;
            ViewCompat.d.q((View) r6, drawableNewDrawable);
            g gVar = (g) arrayList.get(i);
            r6.setNeedsEmptyIcon(gVar.b);
            r6.setHorizontalPadding(eVar.m);
            r6.setIconPadding(eVar.n);
            if (eVar.p) {
                r6.setIconSize(eVar.o);
            }
            r6.setMaxLines(eVar.r);
            r6.initialize(gVar.a, 0);
        }

        @Nullable
        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            e eVar = e.this;
            if (i == 0) {
                LayoutInflater layoutInflater = eVar.g;
                a aVar = eVar.v;
                i iVar = new i(layoutInflater.inflate(2131559063, viewGroup, false));
                ((RecyclerView.ViewHolder) iVar).itemView.setOnClickListener(aVar);
                return iVar;
            }
            if (i == 1) {
                return new k(eVar.g.inflate(2131559066, viewGroup, false));
            }
            if (i == 2) {
                return new j(eVar.g.inflate(2131559065, viewGroup, false));
            }
            if (i != 3) {
                return null;
            }
            return new b(eVar.b);
        }

        public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
            l lVar = (l) viewHolder;
            if (lVar instanceof i) {
                ((NavigationMenuItemView) ((RecyclerView.ViewHolder) lVar).itemView).recycle();
            }
        }

        public final void p() {
            if (this.c) {
                return;
            }
            this.c = true;
            ArrayList<InterfaceC0031e> arrayList = this.a;
            arrayList.clear();
            arrayList.add(new d());
            e eVar = e.this;
            int size = eVar.d.m().size();
            boolean z = false;
            int i = -1;
            int i2 = 0;
            boolean z2 = false;
            int size2 = 0;
            while (i2 < size) {
                MenuItemImpl menuItemImpl = (MenuItemImpl) eVar.d.m().get(i2);
                if (menuItemImpl.isChecked()) {
                    q(menuItemImpl);
                }
                if (menuItemImpl.isCheckable()) {
                    menuItemImpl.setExclusiveCheckable(z);
                }
                if (menuItemImpl.hasSubMenu()) {
                    SubMenu subMenu = menuItemImpl.getSubMenu();
                    if (subMenu.hasVisibleItems()) {
                        if (i2 != 0) {
                            arrayList.add(new f(eVar.t, z ? 1 : 0));
                        }
                        arrayList.add(new g(menuItemImpl));
                        int size3 = subMenu.size();
                        int i3 = 0;
                        boolean z3 = false;
                        while (i3 < size3) {
                            MenuItemImpl item = subMenu.getItem(i3);
                            if (item.isVisible()) {
                                if (!z3 && item.getIcon() != null) {
                                    z3 = true;
                                }
                                if (item.isCheckable()) {
                                    item.setExclusiveCheckable(z);
                                }
                                if (menuItemImpl.isChecked()) {
                                    q(menuItemImpl);
                                }
                                arrayList.add(new g(item));
                            }
                            i3++;
                            z = false;
                        }
                        if (z3) {
                            int size4 = arrayList.size();
                            for (int size5 = arrayList.size(); size5 < size4; size5++) {
                                ((g) arrayList.get(size5)).b = true;
                            }
                        }
                    }
                } else {
                    int groupId = menuItemImpl.getGroupId();
                    if (groupId != i) {
                        size2 = arrayList.size();
                        z2 = menuItemImpl.getIcon() != null;
                        if (i2 != 0) {
                            size2++;
                            int i4 = eVar.t;
                            arrayList.add(new f(i4, i4));
                        }
                    } else {
                        if (!z2 && menuItemImpl.getIcon() != null) {
                            int size6 = arrayList.size();
                            for (int i5 = size2; i5 < size6; i5++) {
                                ((g) arrayList.get(i5)).b = true;
                            }
                            z2 = true;
                        }
                        g gVar = new g(menuItemImpl);
                        gVar.b = z2;
                        arrayList.add(gVar);
                        i = groupId;
                    }
                    g gVar2 = new g(menuItemImpl);
                    gVar2.b = z2;
                    arrayList.add(gVar2);
                    i = groupId;
                }
                i2++;
                z = false;
            }
            this.c = false;
        }

        public final void q(@NonNull MenuItemImpl menuItemImpl) {
            if (this.b == menuItemImpl || !menuItemImpl.isCheckable()) {
                return;
            }
            MenuItemImpl menuItemImpl2 = this.b;
            if (menuItemImpl2 != null) {
                menuItemImpl2.setChecked(false);
            }
            this.b = menuItemImpl;
            menuItemImpl.setChecked(true);
        }
    }

    public static class d implements InterfaceC0031e {
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.e$e, reason: collision with other inner class name */
    public interface InterfaceC0031e {
    }

    public static class f implements InterfaceC0031e {
        public final int a;
        public final int b;

        public f(int i, int i2) {
            this.a = i;
            this.b = i2;
        }
    }

    public static class g implements InterfaceC0031e {
        public final MenuItemImpl a;
        public boolean b;

        public g(MenuItemImpl menuItemImpl) {
            this.a = menuItemImpl;
        }
    }

    public class h extends RecyclerViewAccessibilityDelegate {
        public h(RecyclerView recyclerView) {
            super(recyclerView);
        }

        public final void onInitializeAccessibilityNodeInfo(View view, @NonNull w wVar) {
            super.onInitializeAccessibilityNodeInfo(view, wVar);
            e eVar = e.this;
            int i = eVar.b.getChildCount() == 0 ? 0 : 1;
            for (int i2 = 0; i2 < eVar.f.a.size(); i2++) {
                if (eVar.f.getItemViewType(i2) == 0) {
                    i++;
                }
            }
            AccessibilityNodeInfo.CollectionInfo collectionInfoObtain = AccessibilityNodeInfo.CollectionInfo.obtain(i, 0, false);
            wVar.getClass();
            wVar.a.setCollectionInfo(collectionInfoObtain);
        }
    }

    public static class i extends l {
    }

    public static class j extends l {
    }

    public static class k extends l {
    }

    public static abstract class l extends RecyclerView.ViewHolder {
    }

    public final boolean collapseItemActionView(androidx.appcompat.view.menu.b bVar, MenuItemImpl menuItemImpl) {
        return false;
    }

    public final boolean expandItemActionView(androidx.appcompat.view.menu.b bVar, MenuItemImpl menuItemImpl) {
        return false;
    }

    public final boolean flagActionItems() {
        return false;
    }

    public final int getId() {
        return this.e;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final MenuView getMenuView(ViewGroup viewGroup) {
        if (this.a == null) {
            NavigationMenuView navigationMenuView = (NavigationMenuView) this.g.inflate(2131559067, viewGroup, false);
            this.a = navigationMenuView;
            navigationMenuView.setAccessibilityDelegateCompat(new h(this.a));
            if (this.f == null) {
                this.f = new c();
            }
            int i2 = this.u;
            if (i2 != -1) {
                this.a.setOverScrollMode(i2);
            }
            this.b = (LinearLayout) this.g.inflate(2131559064, (ViewGroup) this.a, false);
            this.a.setAdapter(this.f);
        }
        return this.a;
    }

    public final void initForMenu(@NonNull Context context, @NonNull androidx.appcompat.view.menu.b bVar) {
        this.g = LayoutInflater.from(context);
        this.d = bVar;
        this.t = context.getResources().getDimensionPixelOffset(2131165561);
    }

    public final void onCloseMenu(androidx.appcompat.view.menu.b bVar, boolean z) {
        MenuPresenter.Callback callback = this.c;
        if (callback != null) {
            callback.onCloseMenu(bVar, z);
        }
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        MenuItemImpl menuItemImpl;
        View actionView;
        ParcelableSparseArray parcelableSparseArray;
        MenuItemImpl menuItemImpl2;
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
            if (sparseParcelableArray != null) {
                this.a.restoreHierarchyState(sparseParcelableArray);
            }
            Bundle bundle2 = bundle.getBundle("android:menu:adapter");
            if (bundle2 != null) {
                c cVar = this.f;
                cVar.getClass();
                int i2 = bundle2.getInt("android:menu:checked", 0);
                ArrayList<InterfaceC0031e> arrayList = cVar.a;
                if (i2 != 0) {
                    cVar.c = true;
                    int size = arrayList.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        InterfaceC0031e interfaceC0031e = arrayList.get(i3);
                        if ((interfaceC0031e instanceof g) && (menuItemImpl2 = ((g) interfaceC0031e).a) != null && menuItemImpl2.getItemId() == i2) {
                            cVar.q(menuItemImpl2);
                            break;
                        }
                    }
                    cVar.c = false;
                    cVar.p();
                }
                SparseArray sparseParcelableArray2 = bundle2.getSparseParcelableArray("android:menu:action_views");
                if (sparseParcelableArray2 != null) {
                    int size2 = arrayList.size();
                    for (int i4 = 0; i4 < size2; i4++) {
                        InterfaceC0031e interfaceC0031e2 = arrayList.get(i4);
                        if ((interfaceC0031e2 instanceof g) && (menuItemImpl = ((g) interfaceC0031e2).a) != null && (actionView = menuItemImpl.getActionView()) != null && (parcelableSparseArray = (ParcelableSparseArray) sparseParcelableArray2.get(menuItemImpl.getItemId())) != null) {
                            actionView.restoreHierarchyState(parcelableSparseArray);
                        }
                    }
                }
            }
            SparseArray<Parcelable> sparseParcelableArray3 = bundle.getSparseParcelableArray("android:menu:header");
            if (sparseParcelableArray3 != null) {
                this.b.restoreHierarchyState(sparseParcelableArray3);
            }
        }
    }

    @NonNull
    public final Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        if (this.a != null) {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.a.saveHierarchyState(sparseArray);
            bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        }
        c cVar = this.f;
        if (cVar != null) {
            cVar.getClass();
            Bundle bundle2 = new Bundle();
            MenuItemImpl menuItemImpl = cVar.b;
            if (menuItemImpl != null) {
                bundle2.putInt("android:menu:checked", menuItemImpl.getItemId());
            }
            SparseArray<? extends Parcelable> sparseArray2 = new SparseArray<>();
            ArrayList<InterfaceC0031e> arrayList = cVar.a;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                InterfaceC0031e interfaceC0031e = arrayList.get(i2);
                if (interfaceC0031e instanceof g) {
                    MenuItemImpl menuItemImpl2 = ((g) interfaceC0031e).a;
                    View actionView = menuItemImpl2 != null ? menuItemImpl2.getActionView() : null;
                    if (actionView != null) {
                        ParcelableSparseArray parcelableSparseArray = new ParcelableSparseArray();
                        actionView.saveHierarchyState(parcelableSparseArray);
                        sparseArray2.put(menuItemImpl2.getItemId(), parcelableSparseArray);
                    }
                }
            }
            bundle2.putSparseParcelableArray("android:menu:action_views", sparseArray2);
            bundle.putBundle("android:menu:adapter", bundle2);
        }
        if (this.b != null) {
            SparseArray<Parcelable> sparseArray3 = new SparseArray<>();
            this.b.saveHierarchyState(sparseArray3);
            bundle.putSparseParcelableArray("android:menu:header", sparseArray3);
        }
        return bundle;
    }

    public final boolean onSubMenuSelected(androidx.appcompat.view.menu.d dVar) {
        return false;
    }

    public final void setCallback(MenuPresenter.Callback callback) {
        this.c = callback;
    }

    public final void updateMenuView(boolean z) {
        c cVar = this.f;
        if (cVar != null) {
            cVar.p();
            cVar.notifyDataSetChanged();
        }
    }
}
