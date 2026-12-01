package androidx.viewpager2.adapter;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.a0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends FragmentManager.FragmentLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Fragment f3624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f3625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FragmentStateAdapter f3626c;

    public a(FragmentStateAdapter fragmentStateAdapter, Fragment fragment, FrameLayout frameLayout) {
        this.f3626c = fragmentStateAdapter;
        this.f3624a = fragment;
        this.f3625b = frameLayout;
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public final void onFragmentViewCreated(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @NonNull View view, @Nullable Bundle bundle) {
        if (fragment == this.f3624a) {
            a0 a0Var = fragmentManager.f2485n;
            synchronized (a0Var.f2563a) {
                try {
                    int size = a0Var.f2563a.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        if (a0Var.f2563a.get(i10).f2565a == this) {
                            a0Var.f2563a.remove(i10);
                            break;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            FragmentStateAdapter fragmentStateAdapter = this.f3626c;
            FrameLayout frameLayout = this.f3625b;
            fragmentStateAdapter.getClass();
            FragmentStateAdapter.p(view, frameLayout);
        }
    }
}
