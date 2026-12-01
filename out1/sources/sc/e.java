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
    public static long f15799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static long f15800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ReentrantReadWriteLock f15801c = new ReentrantReadWriteLock();

    public static long a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1156910174")) {
            return ((Long) iSurgeon.surgeon$dispatch("-1156910174", new Object[0])).longValue();
        }
        ReentrantReadWriteLock reentrantReadWriteLock = f15801c;
        reentrantReadWriteLock.readLock().lock();
        long jElapsedRealtime = 0;
        try {
            try {
                long j10 = f15799a;
                if (j10 == 0) {
                    return j10;
                }
                try {
                    jElapsedRealtime = (f15799a + SystemClock.elapsedRealtime()) - f15800b;
                    l.e("GdmServerTimeUtil", "getLastRequestServerTime serverTime: " + jElapsedRealtime, new Object[0]);
                    return jElapsedRealtime;
                } catch (Exception e10) {
                    e = e10;
                    jElapsedRealtime = j10;
                }
            } catch (Exception e11) {
                e = e11;
            }
        } finally {
            reentrantReadWriteLock.readLock().unlock();
        }
        l.d("GdmServerTimeUtil", e, new Object[0]);
        return jElapsedRealtime;
    }

    public static long b() {
        long j10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "740295537")) {
            return ((Long) iSurgeon.surgeon$dispatch("740295537", new Object[0])).longValue();
        }
        ReentrantReadWriteLock reentrantReadWriteLock = f15801c;
        reentrantReadWriteLock.readLock().lock();
        try {
            try {
                j10 = f15799a;
                try {
                    l.e("GdmServerTimeUtil", "getLastRequestServerTime serverTime: " + j10, new Object[0]);
                    return j10;
                } catch (Exception e10) {
                    e = e10;
                    l.d("GdmServerTimeUtil", e, new Object[0]);
                    return j10;
                }
            } finally {
                reentrantReadWriteLock.readLock().unlock();
            }
        } catch (Exception e11) {
            e = e11;
            j10 = 0;
        }
    }

    public static void c(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1473300566")) {
            iSurgeon.surgeon$dispatch("-1473300566", new Object[]{Long.valueOf(j10)});
            return;
        }
        if (j10 > 0) {
            ReentrantReadWriteLock reentrantReadWriteLock = f15801c;
            reentrantReadWriteLock.writeLock().lock();
            try {
                f15799a = j10;
                f15800b = SystemClock.elapsedRealtime();
            } catch (Exception e10) {
                l.d("GdmServerTimeUtil", e10, new Object[0]);
            } finally {
                reentrantReadWriteLock.writeLock().unlock();
            }
        }
    }

    public static void d(GdmOceanNetScene gdmOceanNetScene) {
        Long l10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "77418462")) {
            iSurgeon.surgeon$dispatch("77418462", new Object[]{gdmOceanNetScene});
            return;
        }
        Objects.toString(gdmOceanNetScene);
        if (gdmOceanNetScene.isOptimizeParseResponse()) {
            JSONObject mtop2OceanHeader = gdmOceanNetScene.getMtop2OceanHeader();
            if (mtop2OceanHeader == null || (l10 = mtop2OceanHeader.getLong("serverTime")) == null || l10.longValue() <= 0) {
                return;
            }
            c(l10.longValue());
            return;
        }
        GdmOceanParam2Result.Head responseHeader = gdmOceanNetScene.getResponseHeader();
        if (responseHeader == null || responseHeader.serverTime <= 0) {
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = f15801c;
        reentrantReadWriteLock.writeLock().lock();
        try {
            f15799a = responseHeader.serverTime;
            f15800b = SystemClock.elapsedRealtime();
        } catch (Exception e10) {
            l.d("GdmServerTimeUtil", e10, new Object[0]);
        } finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
    }
}
