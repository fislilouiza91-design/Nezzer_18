package com.google.android.play.core.appupdate;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import com.soundcloud.android.crop.CropImageActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f implements tj1.c {
    public Object a;

    public static f b(Uri uri, Uri uri2) {
        f fVar = new f();
        Intent intent = new Intent();
        fVar.a = intent;
        intent.setData(uri);
        intent.putExtra("output", uri2);
        return fVar;
    }

    public void a() {
        Intent intent = (Intent) this.a;
        intent.putExtra("aspect_x", 1);
        intent.putExtra("aspect_y", 1);
    }

    public void c(Activity activity) {
        Intent intent = (Intent) this.a;
        intent.setClass(activity, CropImageActivity.class);
        activity.startActivityForResult(intent, 6709);
    }

    @Override // tj1.c
    public Object zza() {
        return new e(new tj1.i("AppUpdateListenerRegistry"), new IntentFilter("com.google.android.play.core.install.ACTION_INSTALL_STATUS"), ((j) this.a).a.a);
    }
}
