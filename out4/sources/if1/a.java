package if1;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.resource.bitmap.h;
import gf1.i;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.TimeUnit;
import uf1.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements Runnable {
    public static final C0088a i = new C0088a();
    public static final long j = TimeUnit.SECONDS.toMillis(1);
    public final com.bumptech.glide.load.engine.bitmap_recycle.d a;
    public final i b;
    public final c c;
    public final C0088a d;
    public final HashSet e;
    public final Handler f;
    public long g;
    public boolean h;

    /* JADX INFO: renamed from: if1.a$a, reason: collision with other inner class name */
    @VisibleForTesting
    public static class C0088a {
    }

    public static final class b implements ef1.c {
        @Override // ef1.c
        public final void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
            throw new UnsupportedOperationException();
        }
    }

    public a(com.bumptech.glide.load.engine.bitmap_recycle.d dVar, i iVar, c cVar) {
        C0088a c0088a = i;
        Handler handler = new Handler(Looper.getMainLooper());
        this.e = new HashSet();
        this.g = 40L;
        this.a = dVar;
        this.b = iVar;
        this.c = cVar;
        this.d = c0088a;
        this.f = handler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c cVar;
        Bitmap bitmapCreateBitmap;
        this.d.getClass();
        long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        while (true) {
            cVar = this.c;
            if (cVar.c == 0 || SystemClock.currentThreadTimeMillis() - jCurrentThreadTimeMillis >= 32) {
                break;
            }
            ArrayList arrayList = cVar.b;
            d dVar = (d) arrayList.get(cVar.d);
            HashMap map = cVar.a;
            Integer num = (Integer) map.get(dVar);
            if (num.intValue() == 1) {
                map.remove(dVar);
                arrayList.remove(cVar.d);
            } else {
                map.put(dVar, Integer.valueOf(num.intValue() - 1));
            }
            cVar.c--;
            cVar.d = arrayList.isEmpty() ? 0 : (cVar.d + 1) % arrayList.size();
            HashSet hashSet = this.e;
            boolean zContains = hashSet.contains(dVar);
            com.bumptech.glide.load.engine.bitmap_recycle.d dVar2 = this.a;
            if (zContains) {
                dVar.getClass();
                bitmapCreateBitmap = Bitmap.createBitmap(0, 0, null);
            } else {
                hashSet.add(dVar);
                dVar.getClass();
                bitmapCreateBitmap = dVar2.b(0, 0, null);
            }
            int iC = m.c(bitmapCreateBitmap);
            i iVar = this.b;
            if (iVar.getMaxSize() - iVar.getCurrentSize() >= iC) {
                iVar.d(new b(), h.a(bitmapCreateBitmap, dVar2));
            } else {
                dVar2.c(bitmapCreateBitmap);
            }
            if (Log.isLoggable("PreFillRunner", 3)) {
                dVar.getClass();
            }
        }
        if (this.h || cVar.c == 0) {
            return;
        }
        long j2 = this.g;
        this.g = Math.min(4 * j2, j);
        this.f.postDelayed(this, j2);
    }
}
