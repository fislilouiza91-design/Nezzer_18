package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.NetworkInfo;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import gz1.d0;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class q {
    public static void a(int i12, int i13, int i14, int i15, BitmapFactory.Options options, o oVar) {
        int iMin;
        double dFloor;
        if (i15 > i13 || i14 > i12) {
            if (i13 == 0) {
                dFloor = Math.floor(i14 / i12);
            } else if (i12 == 0) {
                dFloor = Math.floor(i15 / i13);
            } else {
                int iFloor = (int) Math.floor(i15 / i13);
                int iFloor2 = (int) Math.floor(i14 / i12);
                oVar.getClass();
                iMin = Math.min(iFloor, iFloor2);
            }
            iMin = (int) dFloor;
        } else {
            iMin = 1;
        }
        options.inSampleSize = iMin;
        options.inJustDecodeBounds = false;
    }

    public static BitmapFactory.Options c(o oVar) {
        boolean zA = oVar.a();
        if (!zA) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = zA;
        options.inInputShareable = false;
        options.inPurgeable = false;
        return options;
    }

    public abstract boolean b(o oVar);

    public int d() {
        return 0;
    }

    @Nullable
    public abstract a e(o oVar, int i12) throws IOException;

    public boolean f(NetworkInfo networkInfo) {
        return false;
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Picasso.LoadedFrom f48795a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Bitmap f48796b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final d0 f48797c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f48798d;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(@NonNull d0 d0Var, @NonNull Picasso.LoadedFrom loadedFrom) {
            this(null, d0Var, loadedFrom, 0);
            ByteString byteString = w.f48829a;
            if (d0Var == null) {
                throw new NullPointerException("source == null");
            }
        }

        public a(@Nullable Bitmap bitmap, @Nullable d0 d0Var, @NonNull Picasso.LoadedFrom loadedFrom, int i12) {
            if ((bitmap != null) != (d0Var != null)) {
                this.f48796b = bitmap;
                this.f48797c = d0Var;
                ByteString byteString = w.f48829a;
                if (loadedFrom != null) {
                    this.f48795a = loadedFrom;
                    this.f48798d = i12;
                    return;
                }
                throw new NullPointerException("loadedFrom == null");
            }
            throw new AssertionError();
        }
    }
}
