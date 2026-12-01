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
    public static void a(int i, int i2, int i3, int i4, BitmapFactory.Options options, o oVar) {
        int iMin;
        double dFloor;
        if (i4 > i2 || i3 > i) {
            if (i2 == 0) {
                dFloor = Math.floor(i3 / i);
            } else if (i == 0) {
                dFloor = Math.floor(i4 / i2);
            } else {
                int iFloor = (int) Math.floor(i4 / i2);
                int iFloor2 = (int) Math.floor(i3 / i);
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
    public abstract a e(o oVar, int i) throws IOException;

    public boolean f(NetworkInfo networkInfo) {
        return false;
    }

    public static final class a {
        public final Picasso.LoadedFrom a;
        public final Bitmap b;
        public final d0 c;
        public final int d;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(@NonNull d0 d0Var, @NonNull Picasso.LoadedFrom loadedFrom) {
            this(null, d0Var, loadedFrom, 0);
            ByteString byteString = w.a;
            if (d0Var == null) {
                throw new NullPointerException("source == null");
            }
        }

        public a(@Nullable Bitmap bitmap, @Nullable d0 d0Var, @NonNull Picasso.LoadedFrom loadedFrom, int i) {
            if ((bitmap != null) != (d0Var != null)) {
                this.b = bitmap;
                this.c = d0Var;
                ByteString byteString = w.a;
                if (loadedFrom != null) {
                    this.a = loadedFrom;
                    this.d = i;
                    return;
                }
                throw new NullPointerException("loadedFrom == null");
            }
            throw new AssertionError();
        }
    }
}
