package com.alibaba.aliexpress.android.search.core.ahe.holder;

import android.app.Application;
import android.view.ViewGroup;
import com.alibaba.aliexpresshd.home.splash.a0;
import com.alibaba.global.payment.sdk.viewmodel.base.page.BasePageViewModel$Companion$excuteCollect$1;
import com.alibaba.global.payment.ui.viewmodel.s0;
import com.aliexpress.android.aehome.modules.floorList.ui.ItemAHEDelegate;
import com.aliexpress.android.placeorder.ui.popup.remark.AEGProductRemarksEditDialogV2Fragment;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.module.home.homev3.dx.AELottieSliderLayout;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.aliexpress.module.launcher.biz.task.InitDownloadFontTask;
import com.aliexpress.module.share.ui.AEQRCodeActivity;
import com.facebook.internal.FetchedAppSettingsManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6914b;

    public /* synthetic */ o(Object obj, int i10) {
        this.f6913a = i10;
        this.f6914b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6913a) {
            case 0:
                p.a((ViewGroup) this.f6914b);
                break;
            case 1:
                a0.u((a0) this.f6914b);
                break;
            case 2:
                s0.X0((BasePageViewModel$Companion$excuteCollect$1) this.f6914b);
                break;
            case 3:
                AELottieSliderLayout.a((AELottieSliderLayout) this.f6914b);
                break;
            case 4:
                InitDownloadFontTask.a((Application) this.f6914b);
                break;
            case 5:
                ((FetchedAppSettingsManager.a) this.f6914b).getClass();
                break;
            case 6:
                da0.b.a((BaseInitApplication) this.f6914b);
                break;
            case 7:
                AEQRCodeActivity.a aVar = (AEQRCodeActivity.a) this.f6914b;
                ToastUtil.b(aVar.a, 1, com.aidc.immortal.a.f6247a.getResources().getString(2131890275));
                break;
            case 8:
                AEGProductRemarksEditDialogV2Fragment.R2((AEGProductRemarksEditDialogV2Fragment) this.f6914b);
                break;
            case 9:
                ItemAHEDelegate.s((ItemAHEDelegate.ItemAHEHolder) this.f6914b);
                break;
            default:
                zl0.c.a((zl0.e) this.f6914b);
                break;
        }
    }
}
