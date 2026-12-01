package com.aliexpress.sky.user.widgets;

import android.view.View;
import com.alibaba.aliexpresshd.push.ui.NotificationEditTextForPhone;
import com.aliexpress.sky.user.ui.fragments.SkyDetainUserDialogFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class k implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                SkyEditTextForPhone.f((SkyEditTextForPhone) this.b, view);
                break;
            case 1:
                SkyDetainUserDialogFragment.E2((SkyDetainUserDialogFragment) this.b, view);
                break;
            default:
                NotificationEditTextForPhone.b((NotificationEditTextForPhone) this.b, view);
                break;
        }
    }
}
