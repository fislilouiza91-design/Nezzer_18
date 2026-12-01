package x0;

import android.content.DialogInterface;
import android.taobao.windvane.runtimepermission.PermissionActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String[] f16839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PermissionActivity f16840b;

    public a(PermissionActivity permissionActivity, String[] strArr) {
        this.f16840b = permissionActivity;
        this.f16839a = strArr;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        androidx.core.app.b.e(this.f16840b, this.f16839a, 0);
        dialogInterface.dismiss();
    }
}
