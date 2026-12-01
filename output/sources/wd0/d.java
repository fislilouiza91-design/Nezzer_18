package wd0;

import android.content.Context;
import android.taobao.windvane.webview.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ReentrantReadWriteLock f71969a = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ArrayList f71970b = new ArrayList();

    public static void a(c cVar) {
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-231695144")) {
            iSurgeon.surgeon$dispatch("-231695144", new Object[]{cVar, -1});
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = f71969a;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i13 = 0; i13 < readHoldCount; i13++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            f71970b.add(cVar);
            while (i12 < readHoldCount) {
                lock.lock();
                i12++;
            }
        } finally {
            while (i12 < readHoldCount) {
                lock.lock();
                i12++;
            }
            writeLock.unlock();
        }
    }

    @JvmStatic
    @Nullable
    public static final String b(@NotNull String url, @NotNull Context context, @Nullable h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1821969061")) {
            return (String) iSurgeon.surgeon$dispatch("-1821969061", new Object[]{context, hVar, url});
        }
        i.g(context, "context");
        i.g(url, "url");
        ReentrantReadWriteLock.ReadLock lock = f71969a.readLock();
        lock.lock();
        try {
            Iterator it = f71970b.iterator();
            while (it.hasNext()) {
                String strA = ((c) it.next()).a(url, context, hVar);
                if (strA != null) {
                    return strA;
                }
            }
            return url;
        } finally {
            lock.unlock();
        }
    }
}
