package com.taobao.accs.data;

import android.text.TextUtils;
import androidx.work.WorkRequest;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.ut.monitor.AssembleMonitor;
import com.taobao.accs.utl.ALog;
import com.taobao.orange.OConstant;
import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.android.agoo.common.EncryptUtil;
import y2.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AssembleMessage {
    private static final int DEFAULT_ASSEMBLE_TIMEOUT = 30000;
    private static final char[] DIGITS_LOWER = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final int SPLITTED_DATA_INDEX = 17;
    public static final int SPLITTED_DATA_MD5 = 18;
    public static final int SPLITTED_DATA_NUMS = 16;
    public static final int SPLITTED_TIME_OUT = 15;
    private static final int STATUS_COMPLETE = 2;
    private static final int STATUS_FAIL = 3;
    private static final int STATUS_TIMEOUT = 1;
    private static final int STATUS_VALID = 0;
    private static final String TAG = "AssembleMessage";
    private String dataId;
    private String dataMd5;
    private int dataNums;
    private long firstDataBurstTime;
    private ScheduledFuture<?> timeoutFuture;
    private volatile int status = 0;
    private Map<Integer, byte[]> burstMessages = new TreeMap(new Comparator<Integer>() { // from class: com.taobao.accs.data.AssembleMessage.1
        @Override // java.util.Comparator
        public int compare(Integer num, Integer num2) {
            return num.intValue() - num2.intValue();
        }
    });

    public AssembleMessage(String str, int i12, String str2) {
        this.dataId = str;
        this.dataNums = i12;
        this.dataMd5 = str2;
    }

    private static char[] encodeHex(byte[] bArr) {
        char[] cArr = new char[bArr.length << 1];
        int i12 = 0;
        for (byte b12 : bArr) {
            int i13 = i12 + 1;
            char[] cArr2 = DIGITS_LOWER;
            cArr[i12] = cArr2[(b12 & 240) >>> 4];
            i12 += 2;
            cArr[i13] = cArr2[b12 & 15];
        }
        return cArr;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00f1  */
    public byte[] putBurst(int i12, int i13, byte[] bArr) {
        long length;
        long jCurrentTimeMillis;
        if (ALog.isPrintLog(ALog.Level.D)) {
            ALog.d(TAG, "putBurst", "dataId", this.dataId, "index", Integer.valueOf(i12));
        }
        byte[] bArr2 = null;
        if (i13 != this.dataNums) {
            ALog.e(TAG, "putBurst fail as burstNums not match", new Object[0]);
            return null;
        }
        if (i12 < 0 || i12 >= i13) {
            ALog.e(TAG, "putBurst fail as burstIndex invalid", new Object[0]);
            return null;
        }
        synchronized (this) {
            try {
                if (this.status != 0) {
                    ALog.e(TAG, "putBurst fail", "status", Integer.valueOf(this.status));
                } else {
                    if (this.burstMessages.get(Integer.valueOf(i12)) != null) {
                        ALog.e(TAG, "putBurst fail as exist old", new Object[0]);
                        return null;
                    }
                    if (this.burstMessages.isEmpty()) {
                        this.firstDataBurstTime = System.currentTimeMillis();
                    }
                    this.burstMessages.put(Integer.valueOf(i12), bArr);
                    if (this.burstMessages.size() == this.dataNums) {
                        byte[] bArr3 = null;
                        for (byte[] bArr4 : this.burstMessages.values()) {
                            if (bArr3 == null) {
                                bArr3 = bArr4;
                            } else {
                                byte[] bArr5 = new byte[bArr3.length + bArr4.length];
                                System.arraycopy(bArr3, 0, bArr5, 0, bArr3.length);
                                System.arraycopy(bArr4, 0, bArr5, bArr3.length, bArr4.length);
                                bArr3 = bArr5;
                            }
                        }
                        if (TextUtils.isEmpty(this.dataMd5)) {
                            bArr2 = bArr3;
                        } else {
                            String str = new String(encodeHex(EncryptUtil.md5(bArr3)));
                            if (this.dataMd5.equals(str)) {
                                bArr2 = bArr3;
                            } else {
                                ALog.w(TAG, "putBurst fail", "dataId", this.dataId, "dataMd5", this.dataMd5, "finalDataMd5", str);
                                this.status = 3;
                            }
                        }
                        if (bArr2 != null) {
                            length = bArr2.length;
                            jCurrentTimeMillis = System.currentTimeMillis() - this.firstDataBurstTime;
                            this.status = 2;
                            ALog.i(TAG, "putBurst completed", "dataId", this.dataId, "length", Long.valueOf(length), OConstant.MEASURE_FILE_COST_TIME, Long.valueOf(jCurrentTimeMillis));
                        } else {
                            length = 0;
                            jCurrentTimeMillis = 0;
                        }
                        AssembleMonitor assembleMonitor = new AssembleMonitor(this.dataId, String.valueOf(this.status));
                        assembleMonitor.assembleLength = length;
                        assembleMonitor.assembleTimes = jCurrentTimeMillis;
                        a.f73674a.commitStat(assembleMonitor);
                        this.burstMessages.clear();
                        ScheduledFuture<?> scheduledFuture = this.timeoutFuture;
                        if (scheduledFuture != null) {
                            scheduledFuture.cancel(false);
                        }
                        return bArr2;
                    }
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void setTimeOut(long j12) {
        if (j12 <= 0) {
            j12 = WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS;
        }
        this.timeoutFuture = ThreadPoolExecutorFactory.getScheduledExecutor().schedule(new Runnable() { // from class: com.taobao.accs.data.AssembleMessage.2
            @Override // java.lang.Runnable
            public void run() {
                synchronized (AssembleMessage.this) {
                    try {
                        if (AssembleMessage.this.status == 0) {
                            ALog.e(AssembleMessage.TAG, "timeout", "dataId", AssembleMessage.this.dataId);
                            AssembleMessage.this.status = 1;
                            AssembleMessage.this.burstMessages.clear();
                            a.f73674a.commitStat(new AssembleMonitor(AssembleMessage.this.dataId, String.valueOf(AssembleMessage.this.status)));
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }, j12, TimeUnit.MILLISECONDS);
    }
}
