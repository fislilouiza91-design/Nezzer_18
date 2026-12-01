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
        public PingFuture start(String str, int i12, int i13, int i14, int i15, c cVar) {
            b bVar = new b();
            bVar.f65005a = null;
            bVar.f65006b = null;
            bVar.f65007c = 0;
            bVar.f65008d = 0;
            bVar.f65009e = null;
            bVar.f65009e = new org.android.netutil.a[i13];
            for (int i16 = 0; i16 < i13; i16++) {
                org.android.netutil.a[] aVarArr = bVar.f65009e;
                org.android.netutil.a aVar = new org.android.netutil.a();
                aVar.f65003b = 0;
                aVar.f65004c = 0;
                aVar.f65002a = -2.0d;
                aVarArr[i16] = aVar;
            }
            this._inner_response = bVar;
            this.native_ptr = PingTask.createPingTask(this, str, i12, i13, i14, i15);
            return this;
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z12) {
            return false;
        }

        public void finalize() throws Throwable {
            super.finalize();
            long j12 = this.native_ptr;
            if (j12 != 0) {
                PingTask.releasePingTask(j12);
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

        public void onPingEntry(int i12, int i13, double d12) {
            b bVar = this._inner_response;
            org.android.netutil.a aVar = bVar.f65009e[i12];
            aVar.f65003b = i12;
            aVar.f65004c = i13;
            aVar.f65002a = d12;
            if (d12 >= 0.0d) {
                bVar.f65008d++;
            }
        }

        public void onTaskFinish(String str, int i12) {
            b bVar = this._inner_response;
            bVar.f65005a = str;
            bVar.f65007c = i12;
        }

        public void onTimxceed(String str) {
            this._inner_response.f65006b = str;
        }

        private PingFuture() {
            this.native_ptr = 0L;
            this._inner_response = null;
        }

        @Override // java.util.concurrent.Future
        public b get() throws ExecutionException, InterruptedException {
            try {
                return get(0L, TimeUnit.SECONDS);
            } catch (TimeoutException e12) {
                e12.printStackTrace();
                return null;
            }
        }

        @Override // java.util.concurrent.Future
        public b get(long j12, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            synchronized (this) {
                try {
                    if (!this.done) {
                        long j13 = this.native_ptr;
                        if (j13 == 0) {
                            return null;
                        }
                        if (PingTask.waitPingTask(j13, timeUnit.toSeconds(j12))) {
                            PingTask.releasePingTask(this.native_ptr);
                            this.native_ptr = 0L;
                        } else {
                            throw new TimeoutException();
                        }
                    }
                    return this._inner_response;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public PingTask(String str, int i12, int i13, int i14, int i15) {
        this.pingIPStr = str;
        this.interval = i12;
        this.maxtime = i13 == 0 ? PING_DEFAULT_TIME : i13;
        this.payload = i14;
        this.ttl = i15;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native long createPingTask(PingFuture pingFuture, String str, int i12, int i13, int i14, int i15);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void releasePingTask(long j12);

    /* JADX INFO: Access modifiers changed from: private */
    public static native boolean waitPingTask(long j12, long j13);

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
