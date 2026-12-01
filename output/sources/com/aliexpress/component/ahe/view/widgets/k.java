package com.aliexpress.component.ahe.view.widgets;

import android.app.Activity;
import android.content.DialogInterface;
import android.view.KeyEvent;
import android.widget.EditText;
import com.aliexpress.module.home.debug.v;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class k implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ KeyEvent.Callback f25742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f25743c;

    public /* synthetic */ k(KeyEvent.Callback callback, Object obj, int i12) {
        this.f25741a = i12;
        this.f25742b = callback;
        this.f25743c = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i12) {
        switch (this.f25741a) {
            case 0:
                ShopCounterView.e((EditText) this.f25742b, (ShopCounterView) this.f25743c, dialogInterface, i12);
                break;
            default:
                v.q(i12, (Activity) this.f25742b, dialogInterface, (String) this.f25743c);
                break;
        }
    }
}
