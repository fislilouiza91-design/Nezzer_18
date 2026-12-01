package com.aliexpress.sky.user.util;

import android.app.Activity;
import android.widget.AutoCompleteTextView;
import android.widget.CheckBox;
import com.alibaba.felin.optional.dialog.MaterialDialog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.widgets.SkyPasswordEditTextWithEye;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m extends MaterialDialog.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AutoCompleteTextView a;
    public final /* synthetic */ SkyPasswordEditTextWithEye b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ CheckBox d;
    public final /* synthetic */ p61.a e;

    public m(AutoCompleteTextView autoCompleteTextView, SkyPasswordEditTextWithEye skyPasswordEditTextWithEye, Activity activity, CheckBox checkBox, p61.a aVar) {
        this.a = autoCompleteTextView;
        this.b = skyPasswordEditTextWithEye;
        this.c = activity;
        this.d = checkBox;
        this.e = aVar;
    }

    public final void a(MaterialDialog materialDialog) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1534020876")) {
            iSurgeon.surgeon$dispatch("-1534020876", new Object[]{this, materialDialog});
        } else {
            this.e.a();
            materialDialog.dismiss();
        }
    }

    public final void c(MaterialDialog materialDialog) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2054146128")) {
            iSurgeon.surgeon$dispatch("-2054146128", new Object[]{this, materialDialog});
            return;
        }
        String strTrim = this.a.getText().toString().trim();
        String strTrim2 = this.b.getText().toString().trim();
        boolean zC = com.aliexpress.service.utils.x.c(strTrim);
        Activity activity = this.c;
        if (zC) {
            SkyToastUtil.b(activity, 2131891006, SkyToastUtil.ToastType.INFO);
            return;
        }
        if (!com.aliexpress.service.utils.x.d(strTrim)) {
            SkyToastUtil.b(activity, 2131891002, SkyToastUtil.ToastType.INFO);
            return;
        }
        if (com.aliexpress.service.utils.x.c(strTrim2)) {
            SkyToastUtil.b(activity, 2131891009, SkyToastUtil.ToastType.INFO);
            return;
        }
        if (!p.a.matcher(strTrim2).matches()) {
            SkyToastUtil.b(activity, 2131891005, SkyToastUtil.ToastType.INFO);
        } else if (this.d.isChecked()) {
            this.e.b(strTrim, strTrim2);
            materialDialog.dismiss();
        }
    }
}
