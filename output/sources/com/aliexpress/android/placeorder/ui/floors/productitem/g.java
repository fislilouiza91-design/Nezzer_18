package com.aliexpress.android.placeorder.ui.floors.productitem;

import android.view.View;
import com.alibaba.aliexpresshd.push.ui.NotificationEditTextForPhone;
import com.aliexpress.module.qrcode.album.ImageSearchAlbumFragment;
import com.aliexpress.sky.user.ui.fragments.SkyDetainUserDialogFragment;
import com.aliexpress.w.library.page.setting.fragment.WalletSettingFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class g implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f24404b;

    public /* synthetic */ g(Object obj, int i12) {
        this.f24403a = i12;
        this.f24404b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f24403a) {
            case 0:
                ProductListDialogFragment.ProductListAdapter.ItemViewHolder.S(view, (String) this.f24404b);
                break;
            case 1:
                WalletSettingFragment.J2((WalletSettingFragment) this.f24404b, view);
                break;
            case 2:
                ((ImageSearchAlbumFragment) this.f24404b).doBack();
                break;
            case 3:
                SkyDetainUserDialogFragment.G2((SkyDetainUserDialogFragment) this.f24404b, view);
                break;
            default:
                NotificationEditTextForPhone.a((NotificationEditTextForPhone) this.f24404b, view);
                break;
        }
    }
}
