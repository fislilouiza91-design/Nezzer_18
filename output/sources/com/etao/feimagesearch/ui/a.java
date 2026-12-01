package com.etao.feimagesearch.ui;

import android.app.Activity;
import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f42171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f42172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f42173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f42174d;

    public a(b bVar, View view, int i12, int i13) {
        this.f42174d = bVar;
        this.f42171a = view;
        this.f42172b = i12;
        this.f42173c = i13;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Activity activity;
        View view;
        b bVar = this.f42174d;
        WeakReference<Activity> weakReference = bVar.f42247a;
        if (weakReference == null || (activity = weakReference.get()) == null || activity.isFinishing() || (view = this.f42171a) == null || !view.isAttachedToWindow()) {
            return;
        }
        bVar.f42248b.showAsDropDown(view, this.f42172b, this.f42173c);
    }
}
