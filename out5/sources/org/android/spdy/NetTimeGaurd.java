package org.android.spdy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class NetTimeGaurd {
    static final int CREATE = 0;
    static final int ERROR = 2;
    static final int PING = 1;
    static final int STREAM = 3;
    private static final long calltime = 10;
    private static final long total = 50;
    private static long[] totaltime = new long[4];

    public static long begin() {
        if (SpdyAgent.enableTimeGaurd) {
            return System.currentTimeMillis();
        }
        return 0L;
    }

    public static void end(String str, int i, long j) {
        if (SpdyAgent.enableTimeGaurd) {
            long jCurrentTimeMillis = System.currentTimeMillis() - j;
            long[] jArr = totaltime;
            jArr[i] = jArr[i] + jCurrentTimeMillis;
            if (jCurrentTimeMillis <= calltime) {
                return;
            }
            throw new SpdyErrorException("CallBack:" + str + " timeconsuming:" + jCurrentTimeMillis + "  mustlessthan:10", -1);
        }
    }

    public static void finish(int i) {
        if (SpdyAgent.enableTimeGaurd && totaltime[i] > total) {
            throw new SpdyErrorException(a50.a.d(new StringBuilder("CallBack totaltimeconsuming:"), totaltime[i], "  mustlessthan:50"), -1);
        }
    }

    public static void start(int i) {
        if (SpdyAgent.enableTimeGaurd) {
            totaltime[i] = 0;
        }
    }
}
