package com.alibaba.aliexpresshd.home.ui;

import com.aliexpress.anc.core.container.source.DataSourceCallbackManager;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10652b;

    public /* synthetic */ q(Object obj, int i12) {
        this.f10651a = i12;
        this.f10652b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10651a) {
            case 0:
                MainActivity.u((MainActivity) this.f10652b);
                break;
            case 1:
                DataSourceCallbackManager.c((DataSourceCallbackManager) this.f10652b);
                break;
            default:
                y30.b.b((Ref$ObjectRef) this.f10652b);
                break;
        }
    }
}
