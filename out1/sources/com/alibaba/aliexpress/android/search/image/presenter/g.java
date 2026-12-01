package com.alibaba.aliexpress.android.search.image.presenter;

import android.app.Application;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.aliexpresshd.home.ui.MainActivity;
import com.aliexpress.android.aehome.page.NewHomeFragment;
import com.aliexpress.android.aesearch.srp.module.feedback.FeedbackButtonView;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment;
import com.aliexpress.module.launcher.biz.task.InitWindVaneCompleteWithUCAsync;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7255b;

    public /* synthetic */ g(Object obj, int i10) {
        this.f7254a = i10;
        this.f7255b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7254a) {
            case 0:
                h.a((ImageSearchV3Presenter) this.f7255b);
                break;
            case 1:
                MainActivity.y((MainActivity) this.f7255b);
                break;
            case 2:
                NewHomeFragment.L2((NewHomeFragment) this.f7255b);
                break;
            case 3:
                FeedbackButtonView.c((FeedbackButtonView) this.f7255b);
                break;
            case 4:
                AIProductDetailFragment.Q2((AIProductDetailFragment) this.f7255b);
                break;
            case 5:
                InitWindVaneCompleteWithUCAsync.a((Application) this.f7255b);
                break;
            default:
                try {
                    xg0.a.a(((xg0.b) this.f7255b).a);
                } catch (Exception e10) {
                    HashMap map = new HashMap();
                    map.put(AHESnapshotModel.KEY_ERROR_MSG, e10.getMessage());
                    ke.i.u("Gdpr2025Dialog_animateDown", map);
                }
                break;
        }
    }
}
