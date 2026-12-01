package com.alibaba.aliexpress.android.search.core.ahe.holder;

import android.widget.FrameLayout;
import com.aliexpress.android.aeaicart.ui.CartPageFragment;
import com.aliexpress.android.aeflash.reach.TRTriggerController;
import com.taobao.tao.log.task.StartUpRequestTask;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8954b;

    public /* synthetic */ b(Object obj, int i12) {
        this.f8953a = i12;
        this.f8954b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8953a) {
            case 0:
                e.b((FrameLayout) this.f8954b);
                break;
            case 1:
                CartPageFragment.L2((CartPageFragment) this.f8954b);
                break;
            case 2:
                TRTriggerController.AnonymousClass1.m30invoke$lambda1$lambda0((Ref$ObjectRef) this.f8954b);
                break;
            case 3:
                StartUpRequestTask.lambda$execute$0((Long) this.f8954b);
                break;
            default:
                op.a.a((op.a) this.f8954b);
                break;
        }
    }
}
