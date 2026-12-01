package com.aliexpress.module.home.debug;

import android.app.Activity;
import android.view.KeyEvent;
import androidx.appcompat.app.AlertDialog;
import com.aliexpress.android.aeaicart.types.choicebar.ChoiceBarBean;
import com.aliexpress.android.aeaicart.ui.widget.choicebar.CartChoiceBarView;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31245a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ KeyEvent.Callback f31246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Serializable f31247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f31248d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f31249e;

    public /* synthetic */ j(AlertDialog alertDialog, String str, Activity activity, String str2) {
        this.f31246b = alertDialog;
        this.f31247c = str;
        this.f31249e = activity;
        this.f31248d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f31245a) {
            case 0:
                v.g((AlertDialog) this.f31246b, (String) this.f31247c, (Activity) this.f31249e, (String) this.f31248d);
                break;
            default:
                CartChoiceBarView.e((CartChoiceBarView) this.f31246b, (ChoiceBarBean) this.f31247c, (kv1.a) this.f31248d, (Boolean) this.f31249e);
                break;
        }
    }

    public /* synthetic */ j(CartChoiceBarView cartChoiceBarView, ChoiceBarBean choiceBarBean, kv1.a aVar, Boolean bool) {
        this.f31246b = cartChoiceBarView;
        this.f31247c = choiceBarBean;
        this.f31248d = aVar;
        this.f31249e = bool;
    }
}
