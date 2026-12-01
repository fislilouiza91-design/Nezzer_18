package com.alibaba.aliexpresshd.home.ui;

import android.app.Application;
import com.aliexpress.app.init.tasks.InitDownloadFontTask;
import com.google.firebase.messaging.FirebaseMessaging;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10617b;

    public /* synthetic */ g(Object obj, int i12) {
        this.f10616a = i12;
        this.f10617b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10616a) {
            case 0:
                MainActivity.E((MainActivity) this.f10617b);
                break;
            case 1:
                InitDownloadFontTask.onExcute$lambda$0((Application) this.f10617b);
                break;
            case 2:
                ((FirebaseMessaging) this.f10617b).lambda$new$1();
                break;
            default:
                h40.b.a((Ref$ObjectRef) this.f10617b);
                break;
        }
    }
}
