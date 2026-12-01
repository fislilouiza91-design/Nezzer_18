package com.alibaba.aliexpresshd.home.manager;

import com.aliexpress.android.home.base.lawfulpermission.ru.DataModel;
import com.aliexpress.module.account.MyAccountSettingsFragment;
import com.aliexpress.module.wish.QuickWishListGroupListActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class v implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10422b;

    public /* synthetic */ v(Object obj, int i12) {
        this.f10421a = i12;
        this.f10422b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f10422b;
        switch (this.f10421a) {
            case 0:
                DefaultBottomBarDecorator.k((t0) obj);
                break;
            case 1:
                DataModel.b.a((DataModel) obj);
                break;
            case 2:
                ht0.b.b((ht0.b) obj);
                break;
            case 3:
                String str = QuickWishListGroupListActivity.EXTRA_WISH_LIST_GROUP_LIST_RESULT;
                ((QuickWishListGroupListActivity) obj).finish();
                break;
            default:
                ((MyAccountSettingsFragment) obj).N2();
                break;
        }
    }
}
