package com.alibaba.aliexpress.android.search.image.presenter;

import android.app.Application;
import com.alibaba.aliexpresshd.home.ui.MainActivity;
import com.aliexpress.android.aehome.page.NewHomeFragment;
import com.aliexpress.android.aesearch.srp.module.feedback.FeedbackButtonView;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment;
import com.aliexpress.module.launcher.biz.task.InitWindVaneCompleteWithUCAsync;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9360b;

    public /* synthetic */ g(Object obj, int i12) {
        this.f9359a = i12;
        this.f9360b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9359a) {
            case 0:
                h.a((ImageSearchV3Presenter) this.f9360b);
                break;
            case 1:
                MainActivity.y((MainActivity) this.f9360b);
                break;
            case 2:
                NewHomeFragment.L2((NewHomeFragment) this.f9360b);
                break;
            case 3:
                FeedbackButtonView.c((FeedbackButtonView) this.f9360b);
                break;
            case 4:
                AIProductDetailFragment.Q2((AIProductDetailFragment) this.f9360b);
                break;
            case 5:
                InitWindVaneCompleteWithUCAsync.m115onExcute$lambda2$lambda1((Application) this.f9360b);
                break;
            default:
                try {
                    super/*android.app.Dialog*/.dismiss();
                } catch (Exception e12) {
                    HashMap map = new HashMap();
                    map.put("errorMsg", e12.getMessage());
                    ke.i.u("Gdpr2025Dialog_animateDown", map);
                }
                break;
        }
    }
}
