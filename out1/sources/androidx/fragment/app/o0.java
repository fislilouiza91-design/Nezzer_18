package androidx.fragment.app;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<Fragment> f2650a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap<String, m0> f2651b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap<String, Bundle> f2652c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j0 f2653d;

    public final void a(@NonNull Fragment fragment) {
        if (this.f2650a.contains(fragment)) {
            throw new IllegalStateException("Fragment already added: " + fragment);
        }
        synchronized (this.f2650a) {
            this.f2650a.add(fragment);
        }
        fragment.mAdded = true;
    }

    @Nullable
    public final Fragment b(@NonNull String str) {
        m0 m0Var = this.f2651b.get(str);
        if (m0Var != null) {
            return m0Var.f2631c;
        }
        return null;
    }

    @Nullable
    public final Fragment c(@NonNull String str) {
        Fragment fragmentFindFragmentByWho;
        for (m0 m0Var : this.f2651b.values()) {
            if (m0Var != null && (fragmentFindFragmentByWho = m0Var.f2631c.findFragmentByWho(str)) != null) {
                return fragmentFindFragmentByWho;
            }
        }
        return null;
    }

    @NonNull
    public final ArrayList d() {
        ArrayList arrayList = new ArrayList();
        for (m0 m0Var : this.f2651b.values()) {
            if (m0Var != null) {
                arrayList.add(m0Var);
            }
        }
        return arrayList;
    }

    @NonNull
    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        for (m0 m0Var : this.f2651b.values()) {
            if (m0Var != null) {
                arrayList.add(m0Var.f2631c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    @NonNull
    public final List<Fragment> f() {
        ArrayList arrayList;
        if (this.f2650a.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (this.f2650a) {
            arrayList = new ArrayList(this.f2650a);
        }
        return arrayList;
    }

    public final void g(@NonNull m0 m0Var) {
        Fragment fragment = m0Var.f2631c;
        String str = fragment.mWho;
        HashMap<String, m0> map = this.f2651b;
        if (map.get(str) != null) {
            return;
        }
        map.put(fragment.mWho, m0Var);
        if (fragment.mRetainInstanceChangedWhileDetached) {
            if (fragment.mRetainInstance) {
                this.f2653d.N0(fragment);
            } else {
                this.f2653d.P0(fragment);
            }
            fragment.mRetainInstanceChangedWhileDetached = false;
        }
        if (FragmentManager.I(2)) {
            fragment.toString();
        }
    }

    public final void h(@NonNull m0 m0Var) {
        Fragment fragment = m0Var.f2631c;
        if (fragment.mRetainInstance) {
            this.f2653d.P0(fragment);
        }
        HashMap<String, m0> map = this.f2651b;
        if (map.get(fragment.mWho) == m0Var && map.put(fragment.mWho, null) != null && FragmentManager.I(2)) {
            fragment.toString();
        }
    }

    @Nullable
    public final Bundle i(@Nullable Bundle bundle, @NonNull String str) {
        HashMap<String, Bundle> map = this.f2652c;
        return bundle != null ? map.put(str, bundle) : map.remove(str);
    }
}
