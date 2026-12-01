package com.aliexpress.component.photopicker.crop;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Intent f26605a;

    public static a a(Uri uri, Uri uri2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "866153753")) {
            return (a) iSurgeon.surgeon$dispatch("866153753", new Object[]{uri, uri2});
        }
        a aVar = new a();
        Intent intent = new Intent();
        aVar.f26605a = intent;
        intent.setData(uri);
        intent.putExtra("output", uri2);
        return aVar;
    }

    public final void b(Activity activity) {
        Intent intent;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2021645174")) {
            iSurgeon.surgeon$dispatch("2021645174", new Object[]{this, activity});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-519414849")) {
            intent = (Intent) iSurgeon2.surgeon$dispatch("-519414849", new Object[]{this, activity});
        } else {
            intent = this.f26605a;
            intent.setClass(activity, CropActivity.class);
        }
        activity.startActivity(intent);
    }
}
