package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import gz1.d0;
import gz1.y;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import okio.ByteString;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c implements Runnable {
    public static final Object r = new Object();
    public static final a s = new a();
    public static final AtomicInteger t = new AtomicInteger();
    public static final b u = new b();
    public final int a = t.incrementAndGet();
    public final Picasso b;
    public final g c;
    public final j d;
    public final s e;
    public final String f;
    public int g;
    public final q h;
    public com.squareup.picasso.a i;
    public ArrayList j;
    public Bitmap k;
    public Future<?> l;
    public Picasso.LoadedFrom m;
    public Exception n;
    public int o;
    public int p;
    public Picasso.Priority q;

    public static class a extends ThreadLocal<StringBuilder> {
        @Override // java.lang.ThreadLocal
        public final StringBuilder initialValue() {
            return new StringBuilder("Picasso-");
        }
    }

    public static class b extends q {
        @Override // com.squareup.picasso.q
        public final boolean b(o oVar) {
            return true;
        }

        @Override // com.squareup.picasso.q
        public final q.a e(o oVar, int i) throws IOException {
            throw new IllegalStateException("Unrecognized type of request: " + oVar);
        }
    }

    /* JADX INFO: renamed from: com.squareup.picasso.c$c, reason: collision with other inner class name */
    public static class RunnableC0052c implements Runnable {
        public final /* synthetic */ u a;
        public final /* synthetic */ RuntimeException b;

        public RunnableC0052c(u uVar, RuntimeException runtimeException) {
            this.a = uVar;
            this.b = runtimeException;
        }

        @Override // java.lang.Runnable
        public final void run() {
            throw new RuntimeException("Transformation " + this.a.key() + " crashed with exception.", this.b);
        }
    }

    public static class d implements Runnable {
        public final /* synthetic */ StringBuilder a;

        public d(StringBuilder sb) {
            this.a = sb;
        }

        @Override // java.lang.Runnable
        public final void run() {
            throw new NullPointerException(this.a.toString());
        }
    }

    public static class e implements Runnable {
        public final /* synthetic */ u a;

        public e(u uVar) {
            this.a = uVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            throw new IllegalStateException("Transformation " + this.a.key() + " returned input Bitmap but recycled it.");
        }
    }

    public static class f implements Runnable {
        public final /* synthetic */ u a;

        public f(u uVar) {
            this.a = uVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            throw new IllegalStateException("Transformation " + this.a.key() + " mutated input Bitmap but failed to recycle the original.");
        }
    }

    public c(Picasso picasso, g gVar, j jVar, s sVar, com.squareup.picasso.a aVar, q qVar) {
        this.b = picasso;
        this.c = gVar;
        this.d = jVar;
        this.e = sVar;
        this.i = aVar;
        aVar.getClass();
        this.f = null;
        this.q = null;
        this.g = 0;
        this.h = qVar;
        this.p = qVar.d();
    }

    public static Bitmap a(List<u> list, Bitmap bitmap) {
        int size = list.size();
        int i = 0;
        while (i < size) {
            u uVar = list.get(i);
            try {
                Bitmap bitmapA = uVar.a();
                if (bitmapA == null) {
                    StringBuilder sbA = m0.b.a("Transformation ");
                    sbA.append(uVar.key());
                    sbA.append(" returned null after ");
                    sbA.append(i);
                    sbA.append(" previous transformation(s).\n\nTransformation list:\n");
                    Iterator<u> it = list.iterator();
                    while (it.hasNext()) {
                        sbA.append(it.next().key());
                        sbA.append('\n');
                    }
                    Picasso.h.post(new d(sbA));
                    return null;
                }
                if (bitmapA == bitmap && bitmap.isRecycled()) {
                    Picasso.h.post(new e(uVar));
                    return null;
                }
                if (bitmapA != bitmap && !bitmap.isRecycled()) {
                    Picasso.h.post(new f(uVar));
                    return null;
                }
                i++;
                bitmap = bitmapA;
            } catch (RuntimeException e2) {
                Picasso.h.post(new RunnableC0052c(uVar, e2));
                return null;
            }
        }
        return bitmap;
    }

    public static Bitmap c(d0 d0Var, o oVar) throws IOException {
        y yVarB = gz1.s.b(d0Var);
        boolean z = yVarB.k(0L, w.a) && yVarB.k(8L, w.b);
        oVar.getClass();
        BitmapFactory.Options optionsC = q.c(oVar);
        boolean z2 = optionsC != null && optionsC.inJustDecodeBounds;
        if (z) {
            byte[] bArrO = yVarB.O();
            if (z2) {
                BitmapFactory.decodeByteArray(bArrO, 0, bArrO.length, optionsC);
                q.a(0, 0, optionsC.outWidth, optionsC.outHeight, optionsC, oVar);
            }
            return BitmapFactory.decodeByteArray(bArrO, 0, bArrO.length, optionsC);
        }
        k aVar = new y.a(yVarB);
        if (z2) {
            k kVar = new k(aVar);
            kVar.f = false;
            long j = kVar.b + ((long) 1024);
            if (kVar.d < j) {
                kVar.h(j);
            }
            long j2 = kVar.b;
            BitmapFactory.decodeStream(kVar, null, optionsC);
            q.a(0, 0, optionsC.outWidth, optionsC.outHeight, optionsC, oVar);
            kVar.f(j2);
            kVar.f = true;
            aVar = kVar;
        }
        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(aVar, null, optionsC);
        if (bitmapDecodeStream != null) {
            return bitmapDecodeStream;
        }
        throw new IOException("Failed to decode stream.");
    }

    public static void e(o oVar) {
        oVar.getClass();
        String hexString = Integer.toHexString(0);
        StringBuilder sb = s.get();
        sb.ensureCapacity(hexString.length() + 8);
        sb.replace(8, sb.length(), hexString);
        Thread.currentThread().setName(sb.toString());
    }

    public final boolean b() {
        ArrayList arrayList;
        Future<?> future;
        return this.i == null && ((arrayList = this.j) == null || arrayList.isEmpty()) && (future = this.l) != null && future.cancel(false);
    }

    public final Bitmap d() throws IOException {
        Bitmap bitmap;
        Picasso picasso = this.b;
        s sVar = this.e;
        if (MemoryPolicy.shouldReadFromMemoryCache(0)) {
            j.a aVar = this.d.a.get(this.f);
            bitmap = aVar != null ? aVar.a : null;
            if (bitmap != null) {
                sVar.b.sendEmptyMessage(0);
                this.m = Picasso.LoadedFrom.MEMORY;
                picasso.getClass();
                return bitmap;
            }
        } else {
            bitmap = null;
        }
        int i = this.p == 0 ? NetworkPolicy.OFFLINE.index : this.g;
        this.g = i;
        q.a aVarE = this.h.e(null, i);
        if (aVarE != null) {
            this.m = aVarE.a;
            this.o = aVarE.d;
            bitmap = aVarE.b;
            if (bitmap == null) {
                d0 d0Var = aVarE.c;
                try {
                    Bitmap bitmapC = c(d0Var, null);
                    try {
                        d0Var.close();
                    } catch (IOException unused) {
                    }
                    bitmap = bitmapC;
                } catch (Throwable th) {
                    try {
                        d0Var.close();
                    } catch (IOException unused2) {
                    }
                    throw th;
                }
            }
        }
        if (bitmap == null) {
            return bitmap;
        }
        picasso.getClass();
        sVar.getClass();
        ByteString byteString = w.a;
        int allocationByteCount = bitmap.getAllocationByteCount();
        if (allocationByteCount >= 0) {
            s.a aVar2 = sVar.b;
            aVar2.sendMessage(aVar2.obtainMessage(2, allocationByteCount, 0));
            throw null;
        }
        throw new IllegalStateException("Negative size: " + bitmap);
    }

    @Override // java.lang.Runnable
    public final void run() {
        g gVar = this.c;
        try {
            try {
                try {
                    try {
                        e(null);
                        throw null;
                    } catch (OutOfMemoryError e2) {
                        StringWriter stringWriter = new StringWriter();
                        this.e.a().a(new PrintWriter(stringWriter));
                        this.n = new RuntimeException(stringWriter.toString(), e2);
                        g.a aVar = gVar.h;
                        aVar.sendMessage(aVar.obtainMessage(6, this));
                        Thread.currentThread().setName("Picasso-Idle");
                    }
                } catch (IOException e3) {
                    this.n = e3;
                    g.a aVar2 = gVar.h;
                    aVar2.sendMessageDelayed(aVar2.obtainMessage(5, this), 500L);
                    Thread.currentThread().setName("Picasso-Idle");
                }
            } catch (NetworkRequestHandler.ResponseException e4) {
                if (!NetworkPolicy.isOfflineOnly(e4.networkPolicy) || e4.code != 504) {
                    this.n = e4;
                }
                g.a aVar3 = gVar.h;
                aVar3.sendMessage(aVar3.obtainMessage(6, this));
                Thread.currentThread().setName("Picasso-Idle");
            } catch (Exception e5) {
                this.n = e5;
                g.a aVar4 = gVar.h;
                aVar4.sendMessage(aVar4.obtainMessage(6, this));
                Thread.currentThread().setName("Picasso-Idle");
            }
        } catch (Throwable th) {
            Thread.currentThread().setName("Picasso-Idle");
            throw th;
        }
    }
}
