package com.aliexpress.android.home.base.lawfulpermission.ru;

import androidx.p004lifecycle.d0;
import androidx.p004lifecycle.f0;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d0 f20830b;

    public /* synthetic */ b(d0 d0Var, int i12) {
        this.f20829a = i12;
        this.f20830b = d0Var;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f20829a) {
            case 0:
                c.a(this.f20830b, (Boolean) obj);
                break;
            default:
                AISkuPanelViewModel.a1(this.f20830b, (List) obj);
                break;
        }
    }
}
