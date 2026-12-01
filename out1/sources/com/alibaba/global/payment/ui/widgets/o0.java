package com.alibaba.global.payment.ui.widgets;

import com.alibaba.aliexpresshd.util.sensitivity.UserSensitivityManager;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment;
import com.aliexpress.component.countrypickerv3.SelectCountryFragmentV2;
import com.aliexpress.component.countrypickerv3.weight.RegionListView;
import com.aliexpress.module.share.service.IShareIconCallback;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class o0 implements BirthdayTextInputLayout.c, IShareIconCallback, d61.f.a, RegionListView.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f12414a;

    public /* synthetic */ o0(Object obj) {
        this.f12414a = obj;
    }

    public void a(RegionListView.c cVar, HashMap map) {
        ((SelectCountryFragmentV2) this.f12414a).m.o(cVar, map);
    }

    public void onGetShareIcon(int i10) {
        AIProductDetailFragment.e3((AIProductDetailFragment) this.f12414a, i10);
    }

    public Object run(d61.f.b bVar) {
        return UserSensitivityManager.a((UserSensitivityManager) this.f12414a, (d61.f.e) bVar);
    }
}
