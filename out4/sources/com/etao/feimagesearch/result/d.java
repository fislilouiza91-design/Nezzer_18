package com.etao.feimagesearch.result;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import com.etao.feimagesearch.model.IrpParamModel;
import com.etao.feimagesearch.model.PhotoFrom;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d {
    public final IrpParamModel a;
    public final Activity b;
    public AlertDialog c;
    public final String d;
    public final String e;

    public d(Activity activity, IrpParamModel irpParamModel) {
        this.b = activity;
        this.a = irpParamModel;
        if (activity != null) {
            this.e = activity.getString(R.string.cancel);
            this.d = activity.getString(2131887919);
        } else {
            this.e = am1.d.b.a().getString(R.string.cancel);
            this.d = am1.d.b.a().getString(2131887919);
        }
    }

    public final void a(IrpPresenter.e eVar) {
        Activity activity = this.b;
        if (activity.isFinishing()) {
            return;
        }
        AlertDialog alertDialog = this.c;
        if (alertDialog != null && alertDialog.isShowing()) {
            this.c.dismiss();
        }
        AlertDialog alertDialogA = hg1.d.a(this.b, "", activity.getString(2131887933).concat("(30014)"), this.d, eVar, null, null);
        this.c = alertDialogA;
        alertDialogA.show();
    }

    public final void b(int i, String str, IrpPresenter.d dVar, IrpPresenter.c cVar, IrpPresenter.e eVar) {
        Activity activity = this.b;
        if (activity.isFinishing()) {
            return;
        }
        AlertDialog alertDialog = this.c;
        if (alertDialog != null && alertDialog.isShowing()) {
            this.c.dismiss();
        }
        int i2 = 2131887937;
        if (this.a.getPhotoFrom() != PhotoFrom.Values.SYSTEM_ALBUM) {
            if (i == -6) {
                c(activity.getResources().getString(2131887937).concat(str), cVar, eVar);
                return;
            } else if (i == -5) {
                c(activity.getResources().getString(2131887936).concat(str), cVar, eVar);
                return;
            } else {
                a(eVar);
                return;
            }
        }
        if (i == -2 || i == -3) {
            i2 = 2131887933;
        } else if (i == -5) {
            i2 = 2131887936;
        } else if (i != -6) {
            i2 = 2131887919;
        }
        AlertDialog alertDialogA = hg1.d.a(this.b, "", activity.getResources().getString(i2).concat(str), "去拍立淘试试", dVar, this.d, eVar);
        this.c = alertDialogA;
        alertDialogA.show();
    }

    public final void c(String str, IrpPresenter.c cVar, IrpPresenter.e eVar) {
        if (this.b.isFinishing()) {
            return;
        }
        eg1.a.a();
        AlertDialog alertDialog = this.c;
        if (alertDialog != null && alertDialog.isShowing()) {
            this.c.dismiss();
        }
        AlertDialog alertDialogA = hg1.d.a(this.b, "", str, this.d, cVar, this.e, eVar);
        this.c = alertDialogA;
        alertDialogA.show();
    }
}
