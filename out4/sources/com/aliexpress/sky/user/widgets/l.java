package com.aliexpress.sky.user.widgets;

import android.view.View;
import com.alibaba.aliexpresshd.push.ui.NotificationEditTextForPhone;
import com.aliexpress.module.onboard.ui.push.PushPermissionFragment;
import com.aliexpress.sky.user.ui.fragments.SkyDetainUserDialogFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class l implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                SkyEditTextForPhone.d((SkyEditTextForPhone) this.b, view);
                break;
            case 1:
                hm0.h.k((hm0.h) this.b, view);
                break;
            case 2:
                SkyDetainUserDialogFragment.F2((SkyDetainUserDialogFragment) this.b, view);
                break;
            case 3:
                PushPermissionFragment pushPermissionFragment = (PushPermissionFragment) this.b;
                pushPermissionFragment.G2("1");
                aj1.j.c(pushPermissionFragment.getPage(), "enable_all_button_click", pushPermissionFragment.getKvMap());
                com.alibaba.aliexpresshd.push.permission.b bVar = com.alibaba.aliexpresshd.push.permission.b.a;
                if (!bVar.b(pushPermissionFragment.requireActivity())) {
                    pushPermissionFragment.F2();
                } else {
                    bVar.d(pushPermissionFragment.requireActivity());
                }
                break;
            default:
                NotificationEditTextForPhone.d((NotificationEditTextForPhone) this.b, view);
                break;
        }
    }
}
