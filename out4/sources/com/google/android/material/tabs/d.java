package com.google.android.material.tabs;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d {

    @NonNull
    public final TabLayout a;

    @NonNull
    public final ViewPager2 b;
    public final boolean c;
    public final b d;

    @Nullable
    public RecyclerView.Adapter<?> e;
    public boolean f;

    @Nullable
    public c g;

    @Nullable
    public C0034d h;

    @Nullable
    public a i;

    public class a extends RecyclerView.AdapterDataObserver {
        public a() {
        }

        public final void onChanged() {
            d.this.b();
        }

        public final void onItemRangeChanged(int i, int i2) {
            d.this.b();
        }

        public final void onItemRangeInserted(int i, int i2) {
            d.this.b();
        }

        public final void onItemRangeMoved(int i, int i2, int i3) {
            d.this.b();
        }

        public final void onItemRangeRemoved(int i, int i2) {
            d.this.b();
        }

        public final void onItemRangeChanged(int i, int i2, @Nullable Object obj) {
            d.this.b();
        }
    }

    public interface b {
        void l(@NonNull TabLayout.h hVar, int i);
    }

    public static class c extends ViewPager2.i {

        @NonNull
        public final WeakReference<TabLayout> a;
        public int c = 0;
        public int b = 0;

        public c(TabLayout tabLayout) {
            this.a = new WeakReference<>(tabLayout);
        }

        public final void a(int i) {
            this.b = this.c;
            this.c = i;
        }

        public final void b(int i, float f, int i2) {
            TabLayout tabLayout = this.a.get();
            if (tabLayout != null) {
                int i3 = this.c;
                tabLayout.setScrollPosition(i, f, i3 != 2 || this.b == 1, (i3 == 2 && this.b == 0) ? false : true);
            }
        }

        public final void c(int i) {
            TabLayout tabLayout = this.a.get();
            if (tabLayout == null || tabLayout.getSelectedTabPosition() == i || i >= tabLayout.getTabCount()) {
                return;
            }
            int i2 = this.c;
            tabLayout.selectTab(tabLayout.getTabAt(i), i2 == 0 || (i2 == 2 && this.b == 0));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.tabs.d$d, reason: collision with other inner class name */
    public static class C0034d implements TabLayout.d {
        public final ViewPager2 a;
        public final boolean b;

        public C0034d(ViewPager2 viewPager2, boolean z) {
            this.a = viewPager2;
            this.b = z;
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public final void onTabReselected(TabLayout.h hVar) {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public final void onTabSelected(@NonNull TabLayout.h hVar) {
            this.a.setCurrentItem(hVar.e, this.b);
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public final void onTabUnselected(TabLayout.h hVar) {
        }
    }

    public d(@NonNull TabLayout tabLayout, @NonNull ViewPager2 viewPager2, boolean z, @NonNull b bVar) {
        this.a = tabLayout;
        this.b = viewPager2;
        this.c = z;
        this.d = bVar;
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
    public final void a() {
        if (this.f) {
            throw new IllegalStateException("TabLayoutMediator is already attached");
        }
        ViewPager2 viewPager2 = this.b;
        RecyclerView.Adapter<?> adapter = viewPager2.getAdapter();
        this.e = adapter;
        if (adapter == null) {
            throw new IllegalStateException("TabLayoutMediator attached before ViewPager2 has an adapter");
        }
        this.f = true;
        TabLayout tabLayout = this.a;
        c cVar = new c(tabLayout);
        this.g = cVar;
        viewPager2.registerOnPageChangeCallback(cVar);
        C0034d c0034d = new C0034d(viewPager2, this.c);
        this.h = c0034d;
        tabLayout.addOnTabSelectedListener((TabLayout.d) c0034d);
        a aVar = new a();
        this.i = aVar;
        this.e.registerAdapterDataObserver(aVar);
        b();
        tabLayout.setScrollPosition(viewPager2.getCurrentItem(), BitmapDescriptorFactory.HUE_RED, true);
    }

    public final void b() {
        TabLayout tabLayout = this.a;
        tabLayout.removeAllTabs();
        RecyclerView.Adapter<?> adapter = this.e;
        if (adapter != null) {
            int itemCount = adapter.getItemCount();
            for (int i = 0; i < itemCount; i++) {
                TabLayout.h hVarNewTab = tabLayout.newTab();
                this.d.l(hVarNewTab, i);
                tabLayout.addTab(hVarNewTab, false);
            }
            if (itemCount > 0) {
                int iMin = Math.min(this.b.getCurrentItem(), tabLayout.getTabCount() - 1);
                if (iMin != tabLayout.getSelectedTabPosition()) {
                    tabLayout.selectTab(tabLayout.getTabAt(iMin));
                }
            }
        }
    }
}
