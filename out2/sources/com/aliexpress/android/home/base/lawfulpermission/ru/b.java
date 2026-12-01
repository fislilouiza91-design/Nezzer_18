package com.aliexpress.android.home.base.lawfulpermission.ru;

import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b implements f0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ d0 b;

    public /* synthetic */ b(d0 d0Var, int i) {
        this.a = i;
        this.b = d0Var;
    }

    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                c.a(this.b, (Boolean) obj);
                break;
            default:
                AISkuPanelViewModel.a1(this.b, (List) obj);
                break;
        }
    }
}
