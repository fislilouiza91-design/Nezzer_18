package dg1;

import android.content.DialogInterface;
import com.etao.feimagesearch.permission.PermissionActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements DialogInterface.OnClickListener {
    public final /* synthetic */ String[] a;
    public final /* synthetic */ PermissionActivity b;

    public a(PermissionActivity permissionActivity, String[] strArr) {
        this.b = permissionActivity;
        this.a = strArr;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        androidx.core.app.b.e(this.b, this.a, 0);
        dialogInterface.dismiss();
    }
}
