package dg1;

import android.content.DialogInterface;
import com.etao.feimagesearch.permission.PermissionActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String[] f51271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PermissionActivity f51272b;

    public a(PermissionActivity permissionActivity, String[] strArr) {
        this.f51272b = permissionActivity;
        this.f51271a = strArr;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i12) {
        androidx.core.app.b.e(this.f51272b, this.f51271a, 0);
        dialogInterface.dismiss();
    }
}
