package com.airbnb.lottie;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PathMeasure;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import androidx.annotation.WorkerThread;
import c7.t;
import com.airbnb.lottie.model.LottieCompositionCache;
import com.airbnb.lottie.parser.moshi.JsonReader;
import gz1.y;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f6473a = new HashMap();

    public static class a implements k<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f6474a;

        public a(String str) {
            this.f6474a = str;
        }

        @Override // com.airbnb.lottie.k
        public final void onResult(d dVar) {
            e.f6473a.remove(this.f6474a);
        }
    }

    public static class b implements k<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f6475a;

        public b(String str) {
            this.f6475a = str;
        }

        @Override // com.airbnb.lottie.k
        public final void onResult(Throwable th2) {
            e.f6473a.remove(this.f6475a);
        }
    }

    public static class c implements Callable<n<d>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f6476a;

        public c(d dVar) {
            this.f6476a = dVar;
        }

        @Override // java.util.concurrent.Callable
        public final n<d> call() throws Exception {
            return new n<>(this.f6476a);
        }
    }

    public static p<d> a(@Nullable String str, Callable<n<d>> callable) {
        d dVar = str == null ? null : LottieCompositionCache.getInstance().get(str);
        if (dVar != null) {
            return new p<>(new c(dVar));
        }
        HashMap map = f6473a;
        if (str != null && map.containsKey(str)) {
            return (p) map.get(str);
        }
        p<d> pVar = new p<>(callable);
        if (str != null) {
            pVar.c(new a(str));
            pVar.b(new b(str));
            map.put(str, pVar);
        }
        return pVar;
    }

    public static p<d> b(Context context, String str) {
        String strC = android.taobao.windvane.embed.a.c("asset_", str);
        return a(strC, new g(context.getApplicationContext(), str, strC));
    }

    @WorkerThread
    public static n<d> c(InputStream inputStream, @Nullable String str) {
        try {
            y yVarB = gz1.s.b(gz1.s.f(inputStream));
            String[] strArr = JsonReader.f6528e;
            return d(new com.airbnb.lottie.parser.moshi.a(yVarB), str, true);
        } finally {
            d7.i.b(inputStream);
        }
    }

    public static n d(com.airbnb.lottie.parser.moshi.a aVar, @Nullable String str, boolean z10) {
        try {
            d dVarA = t.a(aVar);
            if (str != null) {
                LottieCompositionCache.getInstance().put(str, dVarA);
            }
            return new n(dVarA);
        } catch (Exception e10) {
            return new n((Throwable) e10);
        } finally {
            if (z10) {
                d7.i.b(aVar);
            }
        }
    }

    public static p<d> e(Context context, String str) {
        String strC = android.taobao.windvane.embed.a.c("url_", str);
        return a(strC, new f(context, str, strC));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @WorkerThread
    public static n<d> f(ZipInputStream zipInputStream, @Nullable String str) {
        j jVar;
        HashMap map = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            d dVar = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (name.contains("__MACOSX")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().contains(".json")) {
                    y yVarB = gz1.s.b(gz1.s.f(zipInputStream));
                    String[] strArr = JsonReader.f6528e;
                    dVar = (d) d(new com.airbnb.lottie.parser.moshi.a(yVarB), null, false).f6518a;
                } else if (name.contains(".png") || name.contains(".webp")) {
                    String[] strArrSplit = name.split("/");
                    map.put(strArrSplit[strArrSplit.length - 1], BitmapFactory.decodeStream(zipInputStream));
                } else {
                    zipInputStream.closeEntry();
                }
                nextEntry = zipInputStream.getNextEntry();
            }
            if (dVar == null) {
                return new n<>((Throwable) new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : map.entrySet()) {
                String str2 = (String) entry.getKey();
                Iterator it = dVar.f6461d.values().iterator();
                do {
                    if (!it.hasNext()) {
                        jVar = null;
                        break;
                    }
                    jVar = (j) it.next();
                } while (!jVar.f6490c.equals(str2));
                if (jVar != null) {
                    Bitmap bitmap = (Bitmap) entry.getValue();
                    PathMeasure pathMeasure = d7.i.f12838a;
                    int width = bitmap.getWidth();
                    int i10 = jVar.f6488a;
                    int i11 = jVar.f6489b;
                    if (width != i10 || bitmap.getHeight() != i11) {
                        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i10, i11, true);
                        bitmap.recycle();
                        bitmap = bitmapCreateScaledBitmap;
                    }
                    jVar.f6491d = bitmap;
                }
            }
            for (Map.Entry entry2 : dVar.f6461d.entrySet()) {
                if (((j) entry2.getValue()).f6491d == null) {
                    return new n<>((Throwable) new IllegalStateException("There is no image for ".concat(((j) entry2.getValue()).f6490c)));
                }
            }
            if (str != null) {
                LottieCompositionCache.getInstance().put(str, dVar);
            }
            return new n<>(dVar);
        } catch (IOException e10) {
            return new n<>((Throwable) e10);
        }
    }

    public static String g(@RawRes int i10, Context context) {
        StringBuilder sb2 = new StringBuilder("rawRes");
        sb2.append((context.getResources().getConfiguration().uiMode & 48) == 32 ? "_night_" : "_day_");
        sb2.append(i10);
        return sb2.toString();
    }
}
