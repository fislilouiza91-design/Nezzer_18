package yf1;

import android.app.Activity;
import android.content.DialogInterface;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f74228a;

    public a(Activity activity) {
        this.f74228a = activity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i12) {
        Activity activity = this.f74228a;
        if (activity != null) {
            activity.finish();
        }
    }
}
