package com.squareup.picasso;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import okio.ByteString;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class s {
    public final j a;
    public final a b;
    public long c;
    public long d;
    public long e;
    public long f;
    public long g;
    public long h;
    public long i;
    public long j;
    public int k;
    public int l;
    public int m;

    public static class a extends Handler {
        public final s a;

        /* JADX INFO: renamed from: com.squareup.picasso.s$a$a, reason: collision with other inner class name */
        public class RunnableC0054a implements Runnable {
            public final /* synthetic */ Message a;

            public RunnableC0054a(Message message) {
                this.a = message;
            }

            @Override // java.lang.Runnable
            public final void run() {
                throw new AssertionError("Unhandled stats message." + this.a.what);
            }
        }

        public a(Looper looper, s sVar) {
            super(looper);
            this.a = sVar;
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i = message.what;
            s sVar = this.a;
            if (i == 0) {
                sVar.c++;
                return;
            }
            if (i == 1) {
                sVar.d++;
                return;
            }
            if (i == 2) {
                long j = message.arg1;
                int i2 = sVar.l + 1;
                sVar.l = i2;
                long j2 = sVar.f + j;
                sVar.f = j2;
                sVar.i = j2 / ((long) i2);
                return;
            }
            if (i == 3) {
                long j3 = message.arg1;
                sVar.m++;
                long j4 = sVar.g + j3;
                sVar.g = j4;
                sVar.j = j4 / ((long) sVar.l);
                return;
            }
            if (i != 4) {
                Picasso.h.post(new RunnableC0054a(message));
                return;
            }
            Long l = (Long) message.obj;
            sVar.k++;
            long jLongValue = l.longValue() + sVar.e;
            sVar.e = jLongValue;
            sVar.h = jLongValue / ((long) sVar.k);
        }
    }

    public s(j jVar) {
        this.a = jVar;
        HandlerThread handlerThread = new HandlerThread("Picasso-Stats", 10);
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        ByteString byteString = w.a;
        v vVar = new v(looper);
        vVar.sendMessageDelayed(vVar.obtainMessage(), 1000L);
        this.b = new a(handlerThread.getLooper(), this);
    }

    public final t a() {
        i iVar = this.a.a;
        return new t(iVar.maxSize(), iVar.size(), this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, System.currentTimeMillis());
    }
}
