package x0;

import android.content.DialogInterface;
import android.taobao.windvane.runtimepermission.PermissionActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String[] f72615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PermissionActivity f72616b;

    public a(PermissionActivity permissionActivity, String[] strArr) {
        this.f72616b = permissionActivity;
        this.f72615a = strArr;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i12) {
        androidx.core.app.b.e(this.f72616b, this.f72615a, 0);
        dialogInterface.dismiss();
    }
}
