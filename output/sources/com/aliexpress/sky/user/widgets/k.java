package com.aliexpress.sky.user.widgets;

import android.view.View;
import com.alibaba.aliexpresshd.push.ui.NotificationEditTextForPhone;
import com.aliexpress.sky.user.ui.fragments.SkyDetainUserDialogFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class k implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f40333b;

    public /* synthetic */ k(Object obj, int i12) {
        this.f40332a = i12;
        this.f40333b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f40332a) {
            case 0:
                SkyEditTextForPhone.f((SkyEditTextForPhone) this.f40333b, view);
                break;
            case 1:
                SkyDetainUserDialogFragment.E2((SkyDetainUserDialogFragment) this.f40333b, view);
                break;
            default:
                NotificationEditTextForPhone.b((NotificationEditTextForPhone) this.f40333b, view);
                break;
        }
    }
}
