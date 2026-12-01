package com.aliexpress.sky.user.widgets;

import android.view.View;
import com.aliexpress.module.onboard.ui.push.PushPermissionFragment;
import com.aliexpress.sky.user.ui.fragments.SkyDetainUserDialogFragmentV2;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class m implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                SkyEditTextForPhone.e((SkyEditTextForPhone) this.b, view);
                break;
            case 1:
                hm0.h.i((hm0.h) this.b, view);
                break;
            case 2:
                SkyDetainUserDialogFragmentV2.G2((SkyDetainUserDialogFragmentV2) this.b, view);
                break;
            default:
                PushPermissionFragment pushPermissionFragment = (PushPermissionFragment) this.b;
                pushPermissionFragment.G2("2");
                aj1.j.c(pushPermissionFragment.getPage(), "get_order_button_click", pushPermissionFragment.getKvMap());
                com.alibaba.aliexpresshd.push.permission.b bVar = com.alibaba.aliexpresshd.push.permission.b.a;
                if (!bVar.b(pushPermissionFragment.requireActivity())) {
                    pushPermissionFragment.F2();
                } else {
                    bVar.d(pushPermissionFragment.requireActivity());
                }
                break;
        }
    }
}
