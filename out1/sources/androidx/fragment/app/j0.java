package androidx.fragment.app;

import androidx.annotation.NonNull;
import androidx.p002lifecycle.e1;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j0 extends androidx.p002lifecycle.v0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f2605g = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f2609d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap<String, Fragment> f2606a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap<String, j0> f2607b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap<String, e1> f2608c = new HashMap<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2610e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2611f = false;

    public class a implements androidx.lifecycle.z0.b {
        @Override // androidx.lifecycle.z0.b
        public final /* synthetic */ androidx.p002lifecycle.v0 a(Class cls, i2.c cVar) {
            return androidx.p002lifecycle.a1.a(this, cls, cVar);
        }

        @Override // androidx.lifecycle.z0.b
        @NonNull
        public final <T extends androidx.p002lifecycle.v0> T b(@NonNull Class<T> cls) {
            return new j0(true);
        }
    }

    public j0(boolean z10) {
        this.f2609d = z10;
    }

    public final void N0(@NonNull Fragment fragment) {
        if (this.f2611f) {
            return;
        }
        HashMap<String, Fragment> map = this.f2606a;
        if (map.containsKey(fragment.mWho)) {
            return;
        }
        map.put(fragment.mWho, fragment);
        if (FragmentManager.I(2)) {
            fragment.toString();
        }
    }

    public final void O0(@NonNull String str) {
        HashMap<String, j0> map = this.f2607b;
        j0 j0Var = map.get(str);
        if (j0Var != null) {
            j0Var.onCleared();
            map.remove(str);
        }
        HashMap<String, e1> map2 = this.f2608c;
        e1 e1Var = map2.get(str);
        if (e1Var != null) {
            e1Var.a();
            map2.remove(str);
        }
    }

    public final void P0(@NonNull Fragment fragment) {
        if (this.f2611f || this.f2606a.remove(fragment.mWho) == null || !FragmentManager.I(2)) {
            return;
        }
        fragment.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && j0.class == obj.getClass()) {
            j0 j0Var = (j0) obj;
            if (this.f2606a.equals(j0Var.f2606a) && this.f2607b.equals(j0Var.f2607b) && this.f2608c.equals(j0Var.f2608c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f2608c.hashCode() + ((this.f2607b.hashCode() + (this.f2606a.hashCode() * 31)) * 31);
    }

    @Override // androidx.p002lifecycle.v0
    public final void onCleared() {
        if (FragmentManager.I(3)) {
            toString();
        }
        this.f2610e = true;
    }

    @NonNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FragmentManagerViewModel{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("} Fragments (");
        Iterator<Fragment> it = this.f2606a.values().iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") Child Non Config (");
        Iterator<String> it2 = this.f2607b.keySet().iterator();
        while (it2.hasNext()) {
            sb2.append(it2.next());
            if (it2.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") ViewModelStores (");
        Iterator<String> it3 = this.f2608c.keySet().iterator();
        while (it3.hasNext()) {
            sb2.append(it3.next());
            if (it3.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(')');
        return sb2.toString();
    }
}
