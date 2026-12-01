package com.braintreepayments.api;

import android.content.Context;
import com.google.android.material.textfield.TextInputLayout;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c1 implements Runnable {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public c1(com.google.android.material.datepicker.d dVar, String str) {
        this.c = dVar;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.b;
        Object obj2 = this.c;
        switch (this.a) {
            case 0:
                ((f1) obj).b(null, (Exception) obj2);
                break;
            default:
                com.google.android.material.datepicker.d dVar = (com.google.android.material.datepicker.d) obj2;
                TextInputLayout textInputLayout = dVar.a;
                SimpleDateFormat simpleDateFormat = dVar.b;
                Context context = textInputLayout.getContext();
                textInputLayout.setError(context.getString(2131889696) + "\n" + String.format(context.getString(2131889698), (String) obj) + "\n" + String.format(context.getString(2131889697), simpleDateFormat.format(new Date(com.google.android.material.datepicker.b0.g().getTimeInMillis()))));
                dVar.a();
                break;
        }
    }

    public c1(f1 f1Var, Exception exc) {
        this.b = f1Var;
        this.c = exc;
    }
}
