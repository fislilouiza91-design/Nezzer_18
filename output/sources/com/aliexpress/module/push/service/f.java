package com.aliexpress.module.push.service;

import android.content.Context;
import android.content.DialogInterface;
import com.aliexpress.module.view.settings.NotificationSettingDetailActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class f implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f34753b;

    public /* synthetic */ f(Context context, int i12) {
        this.f34752a = i12;
        this.f34753b = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i12) {
        switch (this.f34752a) {
            case 0:
                PushServiceImpl.lambda$showPushPermissionRequestDialog$1(this.f34753b, dialogInterface, i12);
                break;
            default:
                NotificationSettingDetailActivity.u((NotificationSettingDetailActivity) this.f34753b, dialogInterface, i12);
                break;
        }
    }
}
