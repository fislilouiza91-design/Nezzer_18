package d3;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import anet.channel.statist.MtuDetectStat;
import anet.channel.util.ALog;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Future;
import org.android.netutil.PingTask;
import org.android.spdy.SpdyAgent;
import org.android.spdy.SpdySessionKind;
import org.android.spdy.SpdyVersion;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap<String, Long> f12755a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f12756b = new ConcurrentHashMap();

    public static void a(n nVar, String str) {
        org.android.netutil.b bVar;
        nVar.getClass();
        if (!anet.channel.b.M0()) {
            ALog.f("anet.MTUDetector", "mtu detect closed.", null, new Object[0]);
            return;
        }
        ALog.e("anet.MTUDetector", "mtuDetectTask start", null, new Object[0]);
        SpdyAgent.getInstance(anet.channel.g.d(), SpdyVersion.SPDY3, SpdySessionKind.NONE_SESSION);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap<String, Long> map = f12755a;
        Long l10 = map.get(str);
        if (l10 == null || jCurrentTimeMillis >= l10.longValue()) {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(anet.channel.g.d());
            long j10 = defaultSharedPreferences.getLong("sp_mtu_" + str, 0L);
            if (jCurrentTimeMillis < j10) {
                map.put(str, Long.valueOf(j10));
                ALog.e("anet.MTUDetector", "mtuDetectTask in period of validity", null, new Object[0]);
                return;
            }
            List<anet.channel.strategy.d> listH = anet.channel.strategy.n.a().h("guide-acs.m.taobao.com");
            String ip = (listH == null || listH.isEmpty()) ? null : listH.get(0).getIp();
            if (TextUtils.isEmpty(ip)) {
                return;
            }
            ALog.e("anet.MTUDetector", "[mtuDetectTask]", null, "ip", ip);
            Future futureLaunch = new PingTask(ip, 1000, 3, 0, 0).launch();
            Future futureLaunch2 = new PingTask(ip, 1000, 3, 972, 0).launch();
            Future futureLaunch3 = new PingTask(ip, 1000, 3, 1172, 0).launch();
            Future futureLaunch4 = new PingTask(ip, 1000, 3, 1272, 0).launch();
            Future futureLaunch5 = new PingTask(ip, 1000, 3, 1372, 0).launch();
            Future futureLaunch6 = new PingTask(ip, 1000, 3, 1432, 0).launch();
            try {
                bVar = (org.android.netutil.b) futureLaunch.get();
            } catch (Exception unused) {
                bVar = null;
            }
            if (bVar == null) {
                return;
            }
            if (bVar.d < 2) {
                ALog.e("anet.MTUDetector", "MTU detect preTask error", null, "errCode", Integer.valueOf(bVar.c), "successCount", Integer.valueOf(bVar.d));
                return;
            }
            int i10 = b(ip, 1000, futureLaunch2) ? 1000 : 0;
            if (b(ip, 1200, futureLaunch3)) {
                i10 = 1200;
            }
            if (b(ip, 1300, futureLaunch4)) {
                i10 = 1300;
            }
            if (b(ip, 1400, futureLaunch5)) {
                i10 = 1400;
            }
            if (b(ip, 1460, futureLaunch6)) {
                i10 = 1460;
            }
            ALog.e("anet.MTUDetector", "MTU detect.", null, "uniqueId", str, "maxAvailableMTU", Integer.valueOf(i10));
            long j11 = jCurrentTimeMillis + 432000000;
            map.put(str, Long.valueOf(j11));
            f12756b.put(str, Integer.valueOf(i10));
            defaultSharedPreferences.edit().putLong("sp_mtu_" + str, j11).apply();
        }
    }

    public static boolean b(String str, int i10, Future future) {
        org.android.netutil.b bVar;
        try {
            bVar = (org.android.netutil.b) future.get();
        } catch (Exception unused) {
            bVar = null;
        }
        if (bVar == null) {
            return false;
        }
        int i11 = bVar.d;
        int i12 = 3 - i11;
        StringBuilder sb2 = new StringBuilder();
        org.android.netutil.a[] aVarArr = bVar.e;
        int length = aVarArr.length;
        for (int i13 = 0; i13 < length; i13++) {
            sb2.append(aVarArr[i13].a);
            if (i13 != length - 1) {
                sb2.append(",");
            }
        }
        ALog.e("anet.MTUDetector", "MTU detect result", null, "mtu", Integer.valueOf(i10), "successCount", Integer.valueOf(i11), "timeoutCount", Integer.valueOf(i12));
        MtuDetectStat mtuDetectStat = new MtuDetectStat();
        mtuDetectStat.mtu = i10;
        mtuDetectStat.ip = str;
        mtuDetectStat.pingSuccessCount = i11;
        mtuDetectStat.pingTimeoutCount = i12;
        mtuDetectStat.rtt = sb2.toString();
        mtuDetectStat.errCode = bVar.c;
        y2.a.f17057a.commitStat(mtuDetectStat);
        return i11 > i12;
    }
}
