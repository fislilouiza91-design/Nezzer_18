package com.squareup.picasso;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.NonNull;
import okio.ByteString;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f48781a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Bitmap f48782a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f48783b;

        public a(Bitmap bitmap, int i12) {
            this.f48782a = bitmap;
            this.f48783b = i12;
        }
    }

    public j(@NonNull Context context) {
        ByteString byteString = w.f48829a;
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        this.f48781a = new i((int) ((((long) ((context.getApplicationInfo().flags & 1048576) != 0 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass())) * PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) / 7));
    }
}
