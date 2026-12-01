package org.android.netutil;

import androidx.annotation.Keep;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Keep
public class PingTask {
    private static int PING_DEFAULT_TIME = 5;
    private int interval;
    private int maxtime;
    private int payload;
    private String pingIPStr;
    private int ttl;

    @Keep
    public class PingFuture extends AsyncTask implements Future<b> {
        private b _inner_response;
        private long native_ptr;

        /* JADX INFO: Access modifiers changed from: private */
        public PingFuture start(String str, int i, int i2, int i3, int i4, c cVar) {
            b bVar = new b();
            bVar.a = null;
            bVar.b = null;
            bVar.c = 0;
            bVar.d = 0;
            bVar.e = null;
            bVar.e = new org.android.netutil.a[i2];
            for (int i5 = 0; i5 < i2; i5++) {
                org.android.netutil.a[] aVarArr = bVar.e;
                org.android.netutil.a aVar = new org.android.netutil.a();
                aVar.b = 0;
                aVar.c = 0;
                aVar.a = -2.0d;
                aVarArr[i5] = aVar;
            }
            this._inner_response = bVar;
            this.native_ptr = PingTask.createPingTask(this, str, i, i2, i3, i4);
            return this;
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z) {
            return false;
        }

        public void finalize() throws Throwable {
            super.finalize();
            long j = this.native_ptr;
            if (j != 0) {
                PingTask.releasePingTask(j);
            }
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return false;
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.done;
        }

        public void onPingEntry(int i, int i2, double d) {
            b bVar = this._inner_response;
            org.android.netutil.a aVar = bVar.e[i];
            aVar.b = i;
            aVar.c = i2;
            aVar.a = d;
            if (d >= 0.0d) {
                bVar.d++;
            }
        }

        public void onTaskFinish(String str, int i) {
            b bVar = this._inner_response;
            bVar.a = str;
            bVar.c = i;
        }

        public void onTimxceed(String str) {
            this._inner_response.b = str;
        }

        private PingFuture() {
            this.native_ptr = 0L;
            this._inner_response = null;
        }

        @Override // java.util.concurrent.Future
        public b get() throws ExecutionException, InterruptedException {
            try {
                return get(0L, TimeUnit.SECONDS);
            } catch (TimeoutException e) {
                e.printStackTrace();
                return null;
            }
        }

        @Override // java.util.concurrent.Future
        public b get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            synchronized (this) {
                try {
                    if (!this.done) {
                        long j2 = this.native_ptr;
                        if (j2 == 0) {
                            return null;
                        }
                        if (PingTask.waitPingTask(j2, timeUnit.toSeconds(j))) {
                            PingTask.releasePingTask(this.native_ptr);
                            this.native_ptr = 0L;
                        } else {
                            throw new TimeoutException();
                        }
                    }
                    return this._inner_response;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public PingTask(String str, int i, int i2, int i3, int i4) {
        this.pingIPStr = str;
        this.interval = i;
        this.maxtime = i2 == 0 ? PING_DEFAULT_TIME : i2;
        this.payload = i3;
        this.ttl = i4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native long createPingTask(PingFuture pingFuture, String str, int i, int i2, int i3, int i4);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void releasePingTask(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static native boolean waitPingTask(long j, long j2);

    public Future<b> launch() {
        return launchWith(null);
    }

    public Future<b> launchWith(c cVar) {
        return new PingFuture().start(this.pingIPStr, this.interval, this.maxtime, this.payload, this.ttl, cVar);
    }

    public PingTask(String str) {
        this(str, 0, 0, 0, 0);
    }
}
