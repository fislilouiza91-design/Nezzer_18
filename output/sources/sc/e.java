package sc;

import android.os.SystemClock;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanParam2Result;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import java.util.Objects;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f68043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static long f68044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ReentrantReadWriteLock f68045c = new ReentrantReadWriteLock();

    public static long a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1156910174")) {
            return ((Long) iSurgeon.surgeon$dispatch("-1156910174", new Object[0])).longValue();
        }
        ReentrantReadWriteLock reentrantReadWriteLock = f68045c;
        reentrantReadWriteLock.readLock().lock();
        long jElapsedRealtime = 0;
        try {
            try {
                long j12 = f68043a;
                if (j12 == 0) {
                    return j12;
                }
                try {
                    jElapsedRealtime = (f68043a + SystemClock.elapsedRealtime()) - f68044b;
                    l.e("GdmServerTimeUtil", "getLastRequestServerTime serverTime: " + jElapsedRealtime, new Object[0]);
                    return jElapsedRealtime;
                } catch (Exception e12) {
                    e = e12;
                    jElapsedRealtime = j12;
                }
            } catch (Exception e13) {
                e = e13;
            }
        } finally {
            reentrantReadWriteLock.readLock().unlock();
        }
        l.d("GdmServerTimeUtil", e, new Object[0]);
        return jElapsedRealtime;
    }

    public static long b() {
        long j12;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "740295537")) {
            return ((Long) iSurgeon.surgeon$dispatch("740295537", new Object[0])).longValue();
        }
        ReentrantReadWriteLock reentrantReadWriteLock = f68045c;
        reentrantReadWriteLock.readLock().lock();
        try {
            try {
                j12 = f68043a;
                try {
                    l.e("GdmServerTimeUtil", "getLastRequestServerTime serverTime: " + j12, new Object[0]);
                    return j12;
                } catch (Exception e12) {
                    e = e12;
                    l.d("GdmServerTimeUtil", e, new Object[0]);
                    return j12;
                }
            } finally {
                reentrantReadWriteLock.readLock().unlock();
            }
        } catch (Exception e13) {
            e = e13;
            j12 = 0;
        }
    }

    public static void c(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1473300566")) {
            iSurgeon.surgeon$dispatch("-1473300566", new Object[]{Long.valueOf(j12)});
            return;
        }
        if (j12 > 0) {
            ReentrantReadWriteLock reentrantReadWriteLock = f68045c;
            reentrantReadWriteLock.writeLock().lock();
            try {
                f68043a = j12;
                f68044b = SystemClock.elapsedRealtime();
            } catch (Exception e12) {
                l.d("GdmServerTimeUtil", e12, new Object[0]);
            } finally {
                reentrantReadWriteLock.writeLock().unlock();
            }
        }
    }

    public static void d(GdmOceanNetScene gdmOceanNetScene) {
        Long l12;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "77418462")) {
            iSurgeon.surgeon$dispatch("77418462", new Object[]{gdmOceanNetScene});
            return;
        }
        Objects.toString(gdmOceanNetScene);
        if (gdmOceanNetScene.isOptimizeParseResponse()) {
            JSONObject mtop2OceanHeader = gdmOceanNetScene.getMtop2OceanHeader();
            if (mtop2OceanHeader == null || (l12 = mtop2OceanHeader.getLong("serverTime")) == null || l12.longValue() <= 0) {
                return;
            }
            c(l12.longValue());
            return;
        }
        GdmOceanParam2Result.Head responseHeader = gdmOceanNetScene.getResponseHeader();
        if (responseHeader == null || responseHeader.serverTime <= 0) {
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = f68045c;
        reentrantReadWriteLock.writeLock().lock();
        try {
            f68043a = responseHeader.serverTime;
            f68044b = SystemClock.elapsedRealtime();
        } catch (Exception e12) {
            l.d("GdmServerTimeUtil", e12, new Object[0]);
        } finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
    }
}
