package wf1;

import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.core.util.Pair;
import com.alibaba.fastjson.JSONObject;
import com.google.android.gms.measurement.internal.a5;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d {
    public static final Handler e = new Handler(Looper.getMainLooper());
    public static d f;
    public final HashMap a = new HashMap();
    public final ExecutorService b = Executors.newCachedThreadPool();
    public final xf1.c c;
    public final Application d;

    public class a implements xf1.c.a {
        public final /* synthetic */ b a;

        public a(b bVar) {
            this.a = bVar;
        }

        @Override // xf1.c.a
        public final void a(String str) {
            Pair pair = new Pair(str, "request exception");
            b bVar = this.a;
            d.this.getClass();
            a5 a5Var = new a5(bVar, pair);
            if (Looper.myLooper() == Looper.getMainLooper()) {
                a5Var.run();
            } else {
                d.e.post(a5Var);
            }
        }

        @Override // xf1.c.a
        public final void b(JSONObject jSONObject, int i, float f, float f2) {
            b bVar = this.a;
            d.this.getClass();
            e eVar = new e(bVar, jSONObject);
            if (Looper.myLooper() == Looper.getMainLooper()) {
                eVar.run();
            } else {
                d.e.post(eVar);
            }
            bVar.f = i;
            bVar.g = f;
            bVar.h = f2;
        }
    }

    public d() {
        xf1.b.a.a();
        br0.a aVar = xf1.b.b;
        this.c = aVar == null ? null : aVar.a();
        this.d = am1.d.b.a();
    }

    public static d a() {
        if (f == null) {
            synchronized (d.class) {
                try {
                    if (f == null) {
                        f = new d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f;
    }

    public static Bitmap b(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (Math.max(width, height) <= 480 || Math.min(width, height) <= 320) {
            return bitmap;
        }
        float fMax = 480.0f / Math.max(width, height);
        if (Math.min(width, height) * fMax < 320.0f) {
            fMax = 320.0f / Math.min(width, height);
        }
        Matrix matrix = new Matrix();
        matrix.setScale(fMax, fMax);
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }

    public final long c(int i, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        b bVar = new b();
        this.a.put(Long.valueOf(jCurrentTimeMillis), bVar);
        bVar.e = true;
        this.b.execute(new c(this, str, i, bVar));
        return jCurrentTimeMillis;
    }

    public final void d(Bitmap bitmap, @NonNull b bVar) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = bVar.a;
        iArr[0] = width;
        iArr[1] = height;
        zf1.a aVar = xf1.b.c;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (aVar.a) {
            bitmap.compress(Bitmap.CompressFormat.WEBP, aVar.b, byteArrayOutputStream);
        } else {
            bitmap.compress(Bitmap.CompressFormat.JPEG, aVar.b, byteArrayOutputStream);
        }
        String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
        bVar.d = strEncodeToString.length();
        this.c.a(strEncodeToString, new a(bVar));
    }
}
