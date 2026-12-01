package androidx.viewpager2.adapter;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresOptIn;
import androidx.appcompat.app.t;
import androidx.collection.g;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.p002lifecycle.Lifecycle;
import androidx.p002lifecycle.v;
import androidx.p002lifecycle.x;
import androidx.p004work.WorkRequest;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class FragmentStateAdapter extends RecyclerView.Adapter<e> implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lifecycle f3602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FragmentManager f3603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.collection.e<Fragment> f3604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.collection.e<Fragment.SavedState> f3605d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.collection.e<Integer> f3606e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f3607f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f3608g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3609h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3610i;

    @RequiresOptIn(level = RequiresOptIn.Level.WARNING)
    public @interface ExperimentalFragmentStateAdapterApi {
    }

    public static abstract class a extends RecyclerView.AdapterDataObserver {
        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public abstract void onChanged();

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeChanged(int i10, int i11) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeInserted(int i10, int i11) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeMoved(int i10, int i11, int i12) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeRemoved(int i10, int i11) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeChanged(int i10, int i11, @Nullable Object obj) {
            onChanged();
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public CopyOnWriteArrayList f3616a;

        public static void b(List list) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((d.b) it.next()).getClass();
            }
        }

        public final ArrayList a() {
            ArrayList arrayList = new ArrayList();
            Iterator it = this.f3616a.iterator();
            while (it.hasNext()) {
                ((d) it.next()).getClass();
                arrayList.add(d.f3623a);
            }
            return arrayList;
        }
    }

    public class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public androidx.viewpager2.adapter.c f3617a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public androidx.viewpager2.adapter.d f3618b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public v f3619c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public ViewPager2 f3620d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f3621e = -1;

        public c() {
        }

        @NonNull
        public static ViewPager2 a(@NonNull RecyclerView recyclerView) {
            ViewParent parent = recyclerView.getParent();
            if (parent instanceof ViewPager2) {
                return (ViewPager2) parent;
            }
            throw new IllegalStateException("Expected ViewPager2 instance. Got: " + parent);
        }

        public final void b(boolean z10) {
            int currentItem;
            Fragment fragment;
            FragmentStateAdapter fragmentStateAdapter = FragmentStateAdapter.this;
            FragmentManager fragmentManager = fragmentStateAdapter.f3603b;
            if (!fragmentManager.M() && this.f3620d.getScrollState() == 0) {
                androidx.collection.e<Fragment> eVar = fragmentStateAdapter.f3604c;
                if (eVar.isEmpty() || fragmentStateAdapter.getItemCount() == 0 || (currentItem = this.f3620d.getCurrentItem()) >= fragmentStateAdapter.getItemCount()) {
                    return;
                }
                long itemId = fragmentStateAdapter.getItemId(currentItem);
                if ((itemId != this.f3621e || z10) && (fragment = eVar.get(itemId)) != null && fragment.isAdded()) {
                    this.f3621e = itemId;
                    androidx.fragment.app.b bVarA = t.a(fragmentManager, fragmentManager);
                    ArrayList<List> arrayList = new ArrayList();
                    Fragment fragment2 = null;
                    for (int i10 = 0; i10 < eVar.size(); i10++) {
                        long jKeyAt = eVar.keyAt(i10);
                        Fragment fragmentValueAt = eVar.valueAt(i10);
                        if (fragmentValueAt.isAdded()) {
                            if (jKeyAt != this.f3621e) {
                                bVarA.l(fragmentValueAt, Lifecycle.State.STARTED);
                                arrayList.add(fragmentStateAdapter.f3608g.a());
                            } else {
                                fragment2 = fragmentValueAt;
                            }
                            fragmentValueAt.setMenuVisibility(jKeyAt == this.f3621e);
                        }
                    }
                    if (fragment2 != null) {
                        bVarA.l(fragment2, Lifecycle.State.RESUMED);
                        arrayList.add(fragmentStateAdapter.f3608g.a());
                    }
                    if (bVarA.f2654a.isEmpty()) {
                        return;
                    }
                    bVarA.p();
                    Collections.reverse(arrayList);
                    for (List list : arrayList) {
                        fragmentStateAdapter.f3608g.getClass();
                        b.b(list);
                    }
                }
            }
        }
    }

    public static abstract class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public static final a f3623a = new a();

        public class a implements b {
        }

        public interface b {
        }
    }

    public FragmentStateAdapter(@NonNull FragmentActivity fragmentActivity) {
        this(fragmentActivity.getSupportFragmentManager(), fragmentActivity.getLifecycle());
    }

    public static void p(@NonNull View view, @NonNull FrameLayout frameLayout) {
        if (frameLayout.getChildCount() > 1) {
            throw new IllegalStateException("Design assumption violated.");
        }
        if (view.getParent() == frameLayout) {
            return;
        }
        if (frameLayout.getChildCount() > 0) {
            frameLayout.removeAllViews();
        }
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        frameLayout.addView(view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i10) {
        return i10;
    }

    @Override // androidx.viewpager2.adapter.f
    public final void h(@NonNull Parcelable parcelable) {
        androidx.collection.e<Fragment.SavedState> eVar = this.f3605d;
        if (eVar.isEmpty()) {
            androidx.collection.e<Fragment> eVar2 = this.f3604c;
            if (eVar2.isEmpty()) {
                Bundle bundle = (Bundle) parcelable;
                if (bundle.getClassLoader() == null) {
                    bundle.setClassLoader(getClass().getClassLoader());
                }
                Iterator<String> it = bundle.keySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        if (eVar2.isEmpty()) {
                            return;
                        }
                        this.f3610i = true;
                        this.f3609h = true;
                        t();
                        final Handler handler = new Handler(Looper.getMainLooper());
                        final androidx.viewpager2.adapter.b bVar = new androidx.viewpager2.adapter.b(this);
                        this.f3602a.a(new v() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.4
                            @Override // androidx.p002lifecycle.v
                            public final void r(@NonNull x xVar, @NonNull Lifecycle.Event event) {
                                if (event == Lifecycle.Event.ON_DESTROY) {
                                    handler.removeCallbacks(bVar);
                                    xVar.getLifecycle().c(this);
                                }
                            }
                        });
                        handler.postDelayed(bVar, WorkRequest.MIN_BACKOFF_MILLIS);
                        return;
                    }
                    String next = it.next();
                    if (next.startsWith("f#") && next.length() > 2) {
                        eVar2.put(Long.parseLong(next.substring(2)), this.f3603b.E(bundle, next));
                    } else {
                        if (!next.startsWith("s#") || next.length() <= 2) {
                            throw new IllegalArgumentException("Unexpected key in savedState: ".concat(next));
                        }
                        long j10 = Long.parseLong(next.substring(2));
                        Fragment.SavedState savedState = (Fragment.SavedState) bundle.getParcelable(next);
                        if (q(j10)) {
                            eVar.put(j10, savedState);
                        }
                    }
                }
            }
        }
        throw new IllegalStateException("Expected the adapter to be 'fresh' while restoring state.");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @CallSuper
    public final void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
        if (this.f3607f != null) {
            throw new IllegalArgumentException();
        }
        final c cVar = new c();
        this.f3607f = cVar;
        cVar.f3620d = c.a(recyclerView);
        androidx.viewpager2.adapter.c cVar2 = new androidx.viewpager2.adapter.c(cVar);
        cVar.f3617a = cVar2;
        cVar.f3620d.registerOnPageChangeCallback(cVar2);
        androidx.viewpager2.adapter.d dVar = new androidx.viewpager2.adapter.d(cVar);
        cVar.f3618b = dVar;
        registerAdapterDataObserver(dVar);
        v vVar = new v() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer$3
            @Override // androidx.p002lifecycle.v
            public final void r(@NonNull x xVar, @NonNull Lifecycle.Event event) {
                cVar.b(false);
            }
        };
        cVar.f3619c = vVar;
        this.f3602a.a(vVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i10) {
        e eVar = (e) viewHolder;
        long itemId = eVar.getItemId();
        int id = ((FrameLayout) eVar.itemView).getId();
        Long lU = u(id);
        androidx.collection.e<Integer> eVar2 = this.f3606e;
        if (lU != null && lU.longValue() != itemId) {
            w(lU.longValue());
            eVar2.remove(lU.longValue());
        }
        eVar2.put(itemId, Integer.valueOf(id));
        long itemId2 = getItemId(i10);
        androidx.collection.e<Fragment> eVar3 = this.f3604c;
        if (!eVar3.containsKey(itemId2)) {
            Fragment fragmentS = s(i10);
            fragmentS.setInitialSavedState(this.f3605d.get(itemId2));
            eVar3.put(itemId2, fragmentS);
        }
        FrameLayout frameLayout = (FrameLayout) eVar.itemView;
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        if (ViewCompat.g.b(frameLayout)) {
            v(eVar);
        }
        t();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        int i11 = e.f3630a;
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        frameLayout.setId(ViewCompat.e.a());
        frameLayout.setSaveEnabled(false);
        return new e(frameLayout);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @CallSuper
    public final void onDetachedFromRecyclerView(@NonNull RecyclerView recyclerView) {
        c cVar = this.f3607f;
        cVar.getClass();
        c.a(recyclerView).unregisterOnPageChangeCallback(cVar.f3617a);
        androidx.viewpager2.adapter.d dVar = cVar.f3618b;
        FragmentStateAdapter fragmentStateAdapter = FragmentStateAdapter.this;
        fragmentStateAdapter.unregisterAdapterDataObserver(dVar);
        fragmentStateAdapter.f3602a.c(cVar.f3619c);
        cVar.f3620d = null;
        this.f3607f = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ boolean onFailedToRecycleView(@NonNull RecyclerView.ViewHolder viewHolder) {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(@NonNull RecyclerView.ViewHolder viewHolder) {
        v((e) viewHolder);
        t();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(@NonNull RecyclerView.ViewHolder viewHolder) {
        Long lU = u(((FrameLayout) ((e) viewHolder).itemView).getId());
        if (lU != null) {
            w(lU.longValue());
            this.f3606e.remove(lU.longValue());
        }
    }

    public boolean q(long j10) {
        return j10 >= 0 && j10 < ((long) getItemCount());
    }

    @NonNull
    public abstract Fragment s(int i10);

    @Override // androidx.viewpager2.adapter.f
    @NonNull
    public final Parcelable saveState() {
        androidx.collection.e<Fragment> eVar = this.f3604c;
        int size = eVar.size();
        androidx.collection.e<Fragment.SavedState> eVar2 = this.f3605d;
        Bundle bundle = new Bundle(eVar2.size() + size);
        for (int i10 = 0; i10 < eVar.size(); i10++) {
            long jKeyAt = eVar.keyAt(i10);
            Fragment fragment = eVar.get(jKeyAt);
            if (fragment != null && fragment.isAdded()) {
                this.f3603b.T(bundle, androidx.credentials.e.b(jKeyAt, "f#"), fragment);
            }
        }
        for (int i11 = 0; i11 < eVar2.size(); i11++) {
            long jKeyAt2 = eVar2.keyAt(i11);
            if (q(jKeyAt2)) {
                bundle.putParcelable(androidx.credentials.e.b(jKeyAt2, "s#"), eVar2.get(jKeyAt2));
            }
        }
        return bundle;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void setHasStableIds(boolean z10) {
        throw new UnsupportedOperationException("Stable Ids are required for the adapter to function properly, and the adapter takes care of setting the flag.");
    }

    public final void t() {
        androidx.collection.e<Fragment> eVar;
        androidx.collection.e<Integer> eVar2;
        Fragment fragment;
        View view;
        if (!this.f3610i || this.f3603b.M()) {
            return;
        }
        androidx.collection.c cVar = new androidx.collection.c();
        int i10 = 0;
        while (true) {
            eVar = this.f3604c;
            int size = eVar.size();
            eVar2 = this.f3606e;
            if (i10 >= size) {
                break;
            }
            long jKeyAt = eVar.keyAt(i10);
            if (!q(jKeyAt)) {
                cVar.add(Long.valueOf(jKeyAt));
                eVar2.remove(jKeyAt);
            }
            i10++;
        }
        if (!this.f3609h) {
            this.f3610i = false;
            for (int i11 = 0; i11 < eVar.size(); i11++) {
                long jKeyAt2 = eVar.keyAt(i11);
                if (!eVar2.containsKey(jKeyAt2) && ((fragment = eVar.get(jKeyAt2)) == null || (view = fragment.getView()) == null || view.getParent() == null)) {
                    cVar.add(Long.valueOf(jKeyAt2));
                }
            }
        }
        Iterator it = cVar.iterator();
        while (true) {
            g.a aVar = (g.a) it;
            if (!aVar.hasNext()) {
                return;
            } else {
                w(((Long) aVar.next()).longValue());
            }
        }
    }

    public final Long u(int i10) {
        Long lValueOf = null;
        int i11 = 0;
        while (true) {
            androidx.collection.e<Integer> eVar = this.f3606e;
            if (i11 >= eVar.size()) {
                return lValueOf;
            }
            if (eVar.valueAt(i11).intValue() == i10) {
                if (lValueOf != null) {
                    throw new IllegalStateException("Design assumption violated: a ViewHolder can only be bound to one item at a time.");
                }
                lValueOf = Long.valueOf(eVar.keyAt(i11));
            }
            i11++;
        }
    }

    public final void v(@NonNull final e eVar) {
        Fragment fragment = this.f3604c.get(eVar.getItemId());
        if (fragment == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        FrameLayout frameLayout = (FrameLayout) eVar.itemView;
        View view = fragment.getView();
        if (!fragment.isAdded() && view != null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        boolean zIsAdded = fragment.isAdded();
        FragmentManager fragmentManager = this.f3603b;
        if (zIsAdded && view == null) {
            fragmentManager.U(new androidx.viewpager2.adapter.a(this, fragment, frameLayout), false);
            return;
        }
        if (fragment.isAdded() && view.getParent() != null) {
            if (view.getParent() != frameLayout) {
                p(view, frameLayout);
                return;
            }
            return;
        }
        if (fragment.isAdded()) {
            p(view, frameLayout);
            return;
        }
        if (fragmentManager.M()) {
            if (fragmentManager.I) {
                return;
            }
            this.f3602a.a(new v() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.1
                @Override // androidx.p002lifecycle.v
                public final void r(@NonNull x xVar, @NonNull Lifecycle.Event event) {
                    FragmentStateAdapter fragmentStateAdapter = FragmentStateAdapter.this;
                    if (fragmentStateAdapter.f3603b.M()) {
                        return;
                    }
                    xVar.getLifecycle().c(this);
                    e eVar2 = eVar;
                    FrameLayout frameLayout2 = (FrameLayout) eVar2.itemView;
                    WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
                    if (ViewCompat.g.b(frameLayout2)) {
                        fragmentStateAdapter.v(eVar2);
                    }
                }
            });
            return;
        }
        fragmentManager.U(new androidx.viewpager2.adapter.a(this, fragment, frameLayout), false);
        b bVar = this.f3608g;
        bVar.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = bVar.f3616a.iterator();
        while (it.hasNext()) {
            ((d) it.next()).getClass();
            arrayList.add(d.f3623a);
        }
        try {
            fragment.setMenuVisibility(false);
            androidx.fragment.app.b bVar2 = new androidx.fragment.app.b(fragmentManager);
            bVar2.g(0, fragment, "f" + eVar.getItemId(), 1);
            bVar2.l(fragment, Lifecycle.State.STARTED);
            bVar2.p();
            this.f3607f.b(false);
        } finally {
            b.b(arrayList);
        }
    }

    public final void w(long j10) {
        ViewParent parent;
        androidx.collection.e<Fragment> eVar = this.f3604c;
        Fragment fragment = eVar.get(j10);
        if (fragment == null) {
            return;
        }
        if (fragment.getView() != null && (parent = fragment.getView().getParent()) != null) {
            ((FrameLayout) parent).removeAllViews();
        }
        boolean zQ = q(j10);
        androidx.collection.e<Fragment.SavedState> eVar2 = this.f3605d;
        if (!zQ) {
            eVar2.remove(j10);
        }
        if (!fragment.isAdded()) {
            eVar.remove(j10);
            return;
        }
        FragmentManager fragmentManager = this.f3603b;
        if (fragmentManager.M()) {
            this.f3610i = true;
            return;
        }
        boolean zIsAdded = fragment.isAdded();
        d.a aVar = d.f3623a;
        b bVar = this.f3608g;
        if (zIsAdded && q(j10)) {
            bVar.getClass();
            ArrayList arrayList = new ArrayList();
            Iterator it = bVar.f3616a.iterator();
            while (it.hasNext()) {
                ((d) it.next()).getClass();
                arrayList.add(aVar);
            }
            Fragment.SavedState savedStateZ = fragmentManager.Z(fragment);
            b.b(arrayList);
            eVar2.put(j10, savedStateZ);
        }
        bVar.getClass();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = bVar.f3616a.iterator();
        while (it2.hasNext()) {
            ((d) it2.next()).getClass();
            arrayList2.add(aVar);
        }
        try {
            androidx.fragment.app.b bVar2 = new androidx.fragment.app.b(fragmentManager);
            bVar2.i(fragment);
            bVar2.p();
            eVar.remove(j10);
        } finally {
            b.b(arrayList2);
        }
    }

    public FragmentStateAdapter(@NonNull Fragment fragment) {
        this(fragment.getChildFragmentManager(), fragment.getLifecycle());
    }

    public FragmentStateAdapter(@NonNull FragmentManager fragmentManager, @NonNull Lifecycle lifecycle) {
        this.f3604c = new androidx.collection.e<>();
        this.f3605d = new androidx.collection.e<>();
        this.f3606e = new androidx.collection.e<>();
        b bVar = new b();
        bVar.f3616a = new CopyOnWriteArrayList();
        this.f3608g = bVar;
        this.f3609h = false;
        this.f3610i = false;
        this.f3603b = fragmentManager;
        this.f3602a = lifecycle;
        super.setHasStableIds(true);
    }
}
