package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@KeepForSdk
public class LifecycleCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    @KeepForSdk
    public final Object f43250a;

    @KeepForSdk
    public LifecycleCallback(@NonNull i iVar) {
        this.f43250a = iVar;
    }

    @NonNull
    @KeepForSdk
    public static i b(@NonNull Activity activity) {
        f1 f1Var;
        h1 h1Var;
        com.google.android.gms.common.internal.g.j(activity, "Activity must not be null");
        if (!(activity instanceof FragmentActivity)) {
            WeakHashMap weakHashMap = f1.f43293d;
            WeakReference weakReference = (WeakReference) weakHashMap.get(activity);
            if (weakReference != null && (f1Var = (f1) weakReference.get()) != null) {
                return f1Var;
            }
            try {
                f1 f1Var2 = (f1) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
                if (f1Var2 == null || f1Var2.isRemoving()) {
                    f1Var2 = new f1();
                    activity.getFragmentManager().beginTransaction().add(f1Var2, "LifecycleFragmentImpl").commitAllowingStateLoss();
                }
                weakHashMap.put(activity, new WeakReference(f1Var2));
                return f1Var2;
            } catch (ClassCastException e12) {
                throw new IllegalStateException("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e12);
            }
        }
        FragmentActivity fragmentActivity = (FragmentActivity) activity;
        WeakHashMap weakHashMap2 = h1.f43326d;
        WeakReference weakReference2 = (WeakReference) weakHashMap2.get(fragmentActivity);
        if (weakReference2 != null && (h1Var = (h1) weakReference2.get()) != null) {
            return h1Var;
        }
        try {
            h1 h1Var2 = (h1) fragmentActivity.getSupportFragmentManager().B("SupportLifecycleFragmentImpl");
            if (h1Var2 == null || h1Var2.isRemoving()) {
                h1Var2 = new h1();
                FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                androidx.fragment.app.b bVarA = androidx.appcompat.app.t.a(supportFragmentManager, supportFragmentManager);
                bVarA.g(0, h1Var2, "SupportLifecycleFragmentImpl", 1);
                bVarA.o(true);
            }
            weakHashMap2.put(fragmentActivity, new WeakReference(h1Var2));
            return h1Var2;
        } catch (ClassCastException e13) {
            throw new IllegalStateException("Fragment with tag SupportLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e13);
        }
    }

    @Keep
    private static i getChimeraLifecycleFragmentImpl(h hVar) {
        throw new IllegalStateException("Method not available in SDK.");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.common.api.internal.i, java.lang.Object] */
    @NonNull
    @KeepForSdk
    public final Activity a() {
        Activity activityM1 = this.f43250a.M1();
        com.google.android.gms.common.internal.g.i(activityM1);
        return activityM1;
    }

    @KeepForSdk
    @MainThread
    public void c(int i12, int i13, @NonNull Intent intent) {
    }

    @KeepForSdk
    @MainThread
    public void d(@Nullable Bundle bundle) {
    }

    @KeepForSdk
    @MainThread
    public void e() {
    }

    @KeepForSdk
    @MainThread
    public void f(@NonNull Bundle bundle) {
    }

    @KeepForSdk
    @MainThread
    public void g() {
    }

    @KeepForSdk
    @MainThread
    public void h() {
    }
}
