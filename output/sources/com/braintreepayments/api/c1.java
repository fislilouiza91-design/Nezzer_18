package com.braintreepayments.api;

import android.content.Context;
import com.aliexpress.module.feedback.service.R;
import com.google.android.material.textfield.TextInputLayout;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41105a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f41106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f41107c;

    public c1(com.google.android.material.datepicker.d dVar, String str) {
        this.f41107c = dVar;
        this.f41106b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f41106b;
        Object obj2 = this.f41107c;
        switch (this.f41105a) {
            case 0:
                ((f1) obj).b(null, (Exception) obj2);
                break;
            default:
                com.google.android.material.datepicker.d dVar = (com.google.android.material.datepicker.d) obj2;
                TextInputLayout textInputLayout = dVar.f45213a;
                SimpleDateFormat simpleDateFormat = dVar.f45214b;
                Context context = textInputLayout.getContext();
                textInputLayout.setError(context.getString(R.string.mtrl_picker_invalid_format) + "\n" + String.format(context.getString(R.string.mtrl_picker_invalid_format_use), (String) obj) + "\n" + String.format(context.getString(R.string.mtrl_picker_invalid_format_example), simpleDateFormat.format(new Date(com.google.android.material.datepicker.b0.g().getTimeInMillis()))));
                dVar.a();
                break;
        }
    }

    public c1(f1 f1Var, Exception exc) {
        this.f41106b = f1Var;
        this.f41107c = exc;
    }
}
