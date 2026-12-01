package com.alibaba.aliexpresshd.push;

import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.aliexpress.module.cart.anc.biz.ANCCartFragment;
import com.aliexpress.module.launcher.biz.util.OPainterConfigManager;
import com.aliexpress.module.settings.safefilter.SafetyFilterForBrCpfActivity;
import com.google.android.material.tabs.TabLayout;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class p implements d61.f.a, SwipeRefreshLayout.g, TabLayout.f, com.aliexpress.module.settings.safefilter.d.a, zg0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8793b;

    public /* synthetic */ p(Object obj, int i10) {
        this.f8792a = i10;
        this.f8793b = obj;
    }

    public void a(String str) {
        SafetyFilterForBrCpfActivity safetyFilterForBrCpfActivity = (SafetyFilterForBrCpfActivity) this.f8793b;
        safetyFilterForBrCpfActivity.i = str;
        safetyFilterForBrCpfActivity.A(safetyFilterForBrCpfActivity.b, safetyFilterForBrCpfActivity.t);
        if (safetyFilterForBrCpfActivity.b.hasFocus()) {
            safetyFilterForBrCpfActivity.v();
        }
    }

    public void onConfigUpdate(String str, Map map) {
        OPainterConfigManager.Companion.a((sh0.a) this.f8793b, str, map);
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.g
    public void onRefresh() {
        ANCCartFragment.L2((ANCCartFragment) this.f8793b);
    }

    public Object run(d61.f.b bVar) {
        switch (this.f8792a) {
            case 0:
                NotificationSettingsFragment.E2((NotificationSettingsFragment) this.f8793b);
                return CodeInputView.EMPTY_TEXT;
            default:
                return wt.i.c((wt.i) this.f8793b, (d61.f.e) bVar);
        }
    }
}
