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

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f54520b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicInteger f54521c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f54522d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f54523e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap<String, C0590a> f54519a = new HashMap<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ReentrantLock f54524f = new ReentrantLock();

    /* JADX INFO: renamed from: hb0.a$a, reason: collision with other inner class name */
    public static class C0590a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f54525a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f54526b = -1;

        public final long a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "109026866") ? ((Long) iSurgeon.surgeon$dispatch("109026866", new Object[]{this})).longValue() : this.f54526b - this.f54525a;
        }
    }

    public interface b {
        void m0(String str, HashMap map);
    }

    public a(String str, int i12, b bVar) {
        this.f54522d = str;
        if (i12 <= 0) {
            throw new IllegalArgumentException();
        }
        this.f54523e = i12;
        this.f54521c = new AtomicInteger(i12);
        this.f54520b = bVar;
    }

    public final void a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1858070552")) {
            iSurgeon.surgeon$dispatch("-1858070552", new Object[]{this, str});
            return;
        }
        AtomicInteger atomicInteger = this.f54521c;
        if (atomicInteger.get() > 0) {
            ReentrantLock reentrantLock = this.f54524f;
            reentrantLock.lock();
            try {
                C0590a c0590a = new C0590a();
                c0590a.f54525a = SystemClock.elapsedRealtime();
                C0590a c0590aPut = this.f54519a.put(str, c0590a);
                if (c0590aPut != null && c0590aPut.f54526b != -1) {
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
        AtomicInteger atomicInteger = this.f54521c;
        if (atomicInteger.get() > 0) {
            ReentrantLock reentrantLock = this.f54524f;
            reentrantLock.lock();
            HashMap<String, C0590a> map = this.f54519a;
            try {
                C0590a c0590a = map.get(str);
                if (c0590a != null) {
                    if (c0590a.f54526b == -1) {
                        atomicInteger.decrementAndGet();
                    }
                    c0590a.f54526b = SystemClock.elapsedRealtime();
                    if (atomicInteger.get() == 0) {
                        this.f54520b.m0(this.f54522d, map);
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
        ReentrantLock reentrantLock = this.f54524f;
        reentrantLock.lock();
        try {
            this.f54521c.set(this.f54523e);
            this.f54519a.clear();
        } finally {
            reentrantLock.unlock();
        }
    }
}
