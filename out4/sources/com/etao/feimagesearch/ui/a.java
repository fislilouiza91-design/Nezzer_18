package com.etao.feimagesearch.ui;

import android.app.Activity;
import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements Runnable {
    public final /* synthetic */ View a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ b d;

    public a(b bVar, View view, int i, int i2) {
        this.d = bVar;
        this.a = view;
        this.b = i;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Activity activity;
        View view;
        b bVar = this.d;
        WeakReference<Activity> weakReference = bVar.a;
        if (weakReference == null || (activity = weakReference.get()) == null || activity.isFinishing() || (view = this.a) == null || !view.isAttachedToWindow()) {
            return;
        }
        bVar.b.showAsDropDown(view, this.b, this.c);
    }
}
