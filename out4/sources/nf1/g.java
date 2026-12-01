package nf1;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.Glide;
import java.util.ArrayList;
import uf1.l;
import uf1.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g {
    public final com.bumptech.glide.gifdecoder.a a;
    public final Handler b;
    public final ArrayList c;
    public final com.bumptech.glide.j d;
    public final com.bumptech.glide.load.engine.bitmap_recycle.d e;
    public boolean f;
    public boolean g;
    public com.bumptech.glide.i<Bitmap> h;
    public a i;
    public boolean j;
    public a k;
    public Bitmap l;
    public ef1.i<Bitmap> m;
    public a n;
    public int o;
    public int p;
    public int q;

    @VisibleForTesting
    public static class a extends rf1.d<Bitmap> {
        public final Handler d;
        public final int e;
        public final long f;
        public Bitmap g;

        public a(Handler handler, int i, long j) {
            super(0);
            this.d = handler;
            this.e = i;
            this.f = j;
        }

        @Override // rf1.j
        public final void d(@NonNull Object obj, @Nullable sf1.f fVar) {
            this.g = (Bitmap) obj;
            Handler handler = this.d;
            handler.sendMessageAtTime(handler.obtainMessage(1, this), this.f);
        }

        @Override // rf1.j
        public final void h(@Nullable Drawable drawable) {
            this.g = null;
        }
    }

    public interface b {
        void a();
    }

    public class c implements Handler.Callback {
        public c() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i = message.what;
            g gVar = g.this;
            if (i == 1) {
                gVar.b((a) message.obj);
                return true;
            }
            if (i != 2) {
                return false;
            }
            gVar.d.m((a) message.obj);
            return false;
        }
    }

    public g(Glide glide, com.bumptech.glide.gifdecoder.a aVar, int i, int i2, jf1.j jVar, Bitmap bitmap) {
        com.bumptech.glide.load.engine.bitmap_recycle.d bitmapPool = glide.getBitmapPool();
        com.bumptech.glide.j jVarWith = Glide.with(glide.getContext());
        com.bumptech.glide.i<Bitmap> iVarP = Glide.with(glide.getContext()).b().a(((com.bumptech.glide.request.g) new com.bumptech.glide.request.g().f(com.bumptech.glide.load.engine.i.a).N()).H(true).w(i, i2));
        this.c = new ArrayList();
        this.d = jVarWith;
        Handler handler = new Handler(Looper.getMainLooper(), new c());
        this.e = bitmapPool;
        this.b = handler;
        this.h = iVarP;
        this.a = aVar;
        c(jVar, bitmap);
    }

    public final void a() {
        int i;
        int i2;
        if (!this.f || this.g) {
            return;
        }
        a aVar = this.n;
        if (aVar != null) {
            this.n = null;
            b(aVar);
            return;
        }
        this.g = true;
        com.bumptech.glide.gifdecoder.a aVar2 = this.a;
        df1.b bVar = aVar2.l;
        int i3 = bVar.c;
        if (i3 <= 0 || (i2 = aVar2.k) < 0) {
            i = 0;
        } else {
            i = (i2 < 0 || i2 >= i3) ? -1 : ((df1.a) bVar.e.get(i2)).i;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) i);
        aVar2.b();
        this.k = new a(this.b, aVar2.k, jUptimeMillis);
        com.bumptech.glide.i<Bitmap> iVarZ = this.h.a(new com.bumptech.glide.request.g().G(new tf1.d(Double.valueOf(Math.random())))).Z(aVar2);
        iVarZ.V(this.k, null, iVarZ, uf1.e.a);
    }

    @VisibleForTesting
    public final void b(a aVar) {
        this.g = false;
        boolean z = this.j;
        Handler handler = this.b;
        if (z) {
            handler.obtainMessage(2, aVar).sendToTarget();
            return;
        }
        if (!this.f) {
            this.n = aVar;
            return;
        }
        if (aVar.g != null) {
            Bitmap bitmap = this.l;
            if (bitmap != null) {
                this.e.c(bitmap);
                this.l = null;
            }
            a aVar2 = this.i;
            this.i = aVar;
            ArrayList arrayList = this.c;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((b) arrayList.get(size)).a();
            }
            if (aVar2 != null) {
                handler.obtainMessage(2, aVar2).sendToTarget();
            }
        }
        a();
    }

    public final void c(ef1.i<Bitmap> iVar, Bitmap bitmap) {
        l.c(iVar, "Argument must not be null");
        this.m = iVar;
        l.c(bitmap, "Argument must not be null");
        this.l = bitmap;
        this.h = this.h.a(new com.bumptech.glide.request.g().L(iVar, true));
        this.o = m.c(bitmap);
        this.p = bitmap.getWidth();
        this.q = bitmap.getHeight();
    }
}
