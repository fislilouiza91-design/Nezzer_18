package wd0;

import android.content.Context;
import android.taobao.windvane.webview.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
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
    public static final ReentrantReadWriteLock a = new ReentrantReadWriteLock();
    public static final ArrayList b = new ArrayList();

    public static void a(c cVar) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-231695144")) {
            iSurgeon.surgeon$dispatch("-231695144", new Object[]{cVar, -1});
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = a;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            b.add(cVar);
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    @JvmStatic
    @Nullable
    public static final String b(@NotNull String str, @NotNull Context context, @Nullable h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1821969061")) {
            return (String) iSurgeon.surgeon$dispatch("-1821969061", new Object[]{context, hVar, str});
        }
        i.g(context, "context");
        i.g(str, DialogData.ActionBtn.ACTION_URL);
        ReentrantReadWriteLock.ReadLock lock = a.readLock();
        lock.lock();
        try {
            Iterator it = b.iterator();
            while (it.hasNext()) {
                String strA = ((c) it.next()).a(str, context, hVar);
                if (strA != null) {
                    return strA;
                }
            }
            return str;
        } finally {
            lock.unlock();
        }
    }
}
