package com.huawei.hms.common.internal;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.os.Bundle;
import android.util.SparseArray;
import com.huawei.hms.api.HuaweiApiClient;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AutoLifecycleFragment extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseArray<a> f46955a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f46956b;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HuaweiApiClient f46957a;

        public a(int i12, HuaweiApiClient huaweiApiClient) {
            this.f46957a = huaweiApiClient;
        }

        public void a() {
            this.f46957a.disconnect();
        }
    }

    public static AutoLifecycleFragment getInstance(Activity activity) {
        Preconditions.checkMainThread("Must be called on the main thread");
        try {
            AutoLifecycleFragment autoLifecycleFragment = (AutoLifecycleFragment) activity.getFragmentManager().findFragmentByTag("HmsAutoLifecycleFrag");
            FragmentManager fragmentManager = activity.getFragmentManager();
            if (autoLifecycleFragment != null) {
                return autoLifecycleFragment;
            }
            AutoLifecycleFragment autoLifecycleFragment2 = new AutoLifecycleFragment();
            fragmentManager.beginTransaction().add(autoLifecycleFragment2, "HmsAutoLifecycleFrag").commitAllowingStateLoss();
            fragmentManager.executePendingTransactions();
            return autoLifecycleFragment2;
        } catch (ClassCastException e12) {
            throw new IllegalStateException("Fragment with tag HmsAutoLifecycleFrag is not a AutoLifecycleFragment", e12);
        }
    }

    @Override // android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        this.f46956b = true;
        for (int i12 = 0; i12 < this.f46955a.size(); i12++) {
            this.f46955a.valueAt(i12).f46957a.connect((Activity) null);
        }
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        this.f46956b = false;
        for (int i12 = 0; i12 < this.f46955a.size(); i12++) {
            this.f46955a.valueAt(i12).f46957a.disconnect();
        }
    }

    public void startAutoMange(int i12, HuaweiApiClient huaweiApiClient) {
        Preconditions.checkNotNull(huaweiApiClient, "HuaweiApiClient instance cannot be null");
        Preconditions.checkState(this.f46955a.indexOfKey(i12) < 0, "Already managing a HuaweiApiClient with this clientId: " + i12);
        this.f46955a.put(i12, new a(i12, huaweiApiClient));
        if (this.f46956b) {
            huaweiApiClient.connect((Activity) null);
        }
    }

    public void stopAutoManage(int i12) {
        a aVar = this.f46955a.get(i12);
        this.f46955a.remove(i12);
        if (aVar != null) {
            aVar.a();
        }
    }
}
