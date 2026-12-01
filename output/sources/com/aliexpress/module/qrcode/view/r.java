package com.aliexpress.module.qrcode.view;

import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.provider.MediaStore;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.etao.feimagesearch.model.ModelConstant;
import java.util.List;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class r {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f34984d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public Context f34985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public XSLayoutV2 f34986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Cursor f34987c;

    public interface a {
        void onImageQueried(List<b> list, boolean z12);
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f34988a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f34989b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f34990c;

        public b(int i12, long j12, String str) {
            this.f34988a = str;
            this.f34989b = j12;
            this.f34990c = i12;
        }
    }

    public static Cursor a(r rVar) {
        rVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2130295478")) {
            return (Cursor) iSurgeon.surgeon$dispatch("2130295478", new Object[]{rVar});
        }
        Cursor cursorQuery = null;
        try {
            cursorQuery = MediaStore.Images.Media.query(rVar.f34985a.getContentResolver(), MediaStore.Images.Media.EXTERNAL_CONTENT_URI, new String[]{"_id", "_data", "date_modified", "_display_name", ModelConstant.KEY_ORIENTATION}, null, null, String.format("%1$s DESC,%2$s DESC,%3$s DESC", "date_modified", "_display_name", "_id"));
            cursorQuery.moveToFirst();
            return cursorQuery;
        } catch (Exception unused) {
            return cursorQuery;
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1950300722")) {
            iSurgeon.surgeon$dispatch("-1950300722", new Object[]{this, 36});
            return;
        }
        int i12 = Build.VERSION.SDK_INT;
        Context context = this.f34985a;
        if (i12 >= 34) {
            if (!f61.b.c(context, "android.permission.READ_MEDIA_IMAGES") && !f61.b.c(context, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED")) {
                return;
            }
        } else if (i12 >= 33) {
            if (!f61.b.c(context, "android.permission.READ_MEDIA_IMAGES")) {
                return;
            }
        } else if (!f61.b.c(context, "android.permission.READ_EXTERNAL_STORAGE") && !f61.b.c(context, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            return;
        }
        new p(this).executeOnExecutor(Executors.newCachedThreadPool(), new Void[0]);
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-362945853")) {
            iSurgeon.surgeon$dispatch("-362945853", new Object[]{this, 36});
            return;
        }
        int i12 = Build.VERSION.SDK_INT;
        Context context = this.f34985a;
        if (i12 >= 34) {
            if (!f61.b.c(context, "android.permission.READ_MEDIA_IMAGES") && !f61.b.c(context, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED")) {
                return;
            }
        } else if (i12 >= 33) {
            if (!f61.b.c(context, "android.permission.READ_MEDIA_IMAGES")) {
                return;
            }
        } else if (!f61.b.c(context, "android.permission.READ_EXTERNAL_STORAGE") && !f61.b.c(context, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            return;
        }
        new q(this).executeOnExecutor(Executors.newCachedThreadPool(), new Void[0]);
    }
}
