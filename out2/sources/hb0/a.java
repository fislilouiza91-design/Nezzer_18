package hb0;

import android.os.SystemClock;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final b b;
    public final AtomicInteger c;
    public final String d;
    public final int e;
    public final HashMap<String, C0131a> a = new HashMap<>();
    public final ReentrantLock f = new ReentrantLock();

    /* JADX INFO: renamed from: hb0.a$a, reason: collision with other inner class name */
    public static class C0131a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public long a = -1;
        public long b = -1;

        public final long a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "109026866") ? ((Long) iSurgeon.surgeon$dispatch("109026866", new Object[]{this})).longValue() : this.b - this.a;
        }
    }

    public interface b {
        void m0(String str, HashMap map);
    }

    public a(String str, int i, b bVar) {
        this.d = str;
        if (i <= 0) {
            throw new IllegalArgumentException();
        }
        this.e = i;
        this.c = new AtomicInteger(i);
        this.b = bVar;
    }

    public final void a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1858070552")) {
            iSurgeon.surgeon$dispatch("-1858070552", new Object[]{this, str});
            return;
        }
        AtomicInteger atomicInteger = this.c;
        if (atomicInteger.get() > 0) {
            ReentrantLock reentrantLock = this.f;
            reentrantLock.lock();
            try {
                C0131a c0131a = new C0131a();
                c0131a.a = SystemClock.elapsedRealtime();
                C0131a c0131aPut = this.a.put(str, c0131a);
                if (c0131aPut != null && c0131aPut.b != -1) {
                    atomicInteger.incrementAndGet();
                }
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-609382538")) {
            iSurgeon.surgeon$dispatch("-609382538", new Object[]{this, str});
            return;
        }
        AtomicInteger atomicInteger = this.c;
        if (atomicInteger.get() > 0) {
            ReentrantLock reentrantLock = this.f;
            reentrantLock.lock();
            HashMap<String, C0131a> map = this.a;
            try {
                C0131a c0131a = map.get(str);
                if (c0131a != null) {
                    if (c0131a.b == -1) {
                        atomicInteger.decrementAndGet();
                    }
                    c0131a.b = SystemClock.elapsedRealtime();
                    if (atomicInteger.get() == 0) {
                        this.b.m0(this.d, map);
                    }
                }
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "374221624")) {
            iSurgeon.surgeon$dispatch("374221624", new Object[]{this});
            return;
        }
        ReentrantLock reentrantLock = this.f;
        reentrantLock.lock();
        try {
            this.c.set(this.e);
            this.a.clear();
        } finally {
            reentrantLock.unlock();
        }
    }
}
