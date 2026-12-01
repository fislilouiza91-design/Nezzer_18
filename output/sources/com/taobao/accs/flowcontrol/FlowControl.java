package com.taobao.accs.flowcontrol;

import ag0.i;
import android.content.Context;
import android.text.TextUtils;
import com.aliexpress.framework.base.a;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.utl.ALog;
import com.taobao.ju.track.param.BaseParamBuilder;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class FlowControl {
    public static final int DELAY_MAX = -1;
    public static final int DELAY_MAX_BRUSH = -1000;
    public static final int HIGH_FLOW_CTRL = 2;
    public static final int HIGH_FLOW_CTRL_BRUSH = 3;
    public static final int LOW_FLOW_CTRL = 1;
    public static final int NO_FLOW_CTRL = 0;
    public static final String SERVICE_ALL = "ALL";
    public static final String SERVICE_ALL_BRUSH = "ALL_BRUSH";
    public static final int STATUS_FLOW_CTRL_ALL = 420;
    public static final int STATUS_FLOW_CTRL_BRUSH = 422;
    public static final int STATUS_FLOW_CTRL_CUR = 421;
    private static final String TAG = "FlowControl";
    private Context mContext;
    private FlowCtrlInfoHolder mFlowCtrlHolder;

    public static class FlowControlInfo implements Serializable {
        private static final long serialVersionUID = -2259991484877844919L;
        public String bizId;
        public long delayTime;
        public long expireTime;
        public String serviceId;
        public long startTime;
        public int status;

        public FlowControlInfo(String str, String str2, int i12, long j12, long j13, long j14) {
            this.serviceId = str;
            this.bizId = str2;
            this.status = i12;
            this.delayTime = j12;
            this.expireTime = j13 <= 0 ? 0L : j13;
            this.startTime = j14 <= 0 ? 0L : j14;
        }

        public boolean isExpired() {
            return System.currentTimeMillis() - (this.startTime + this.expireTime) > 0;
        }

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer("flow ctrl serviceId:");
            stringBuffer.append(this.serviceId);
            stringBuffer.append(" bizId:");
            stringBuffer.append(this.bizId);
            stringBuffer.append(" status:");
            stringBuffer.append(this.status);
            stringBuffer.append(" delayTime:");
            stringBuffer.append(this.delayTime);
            stringBuffer.append(" startTime:");
            stringBuffer.append(this.startTime);
            stringBuffer.append(" expireTime:");
            stringBuffer.append(this.expireTime);
            return stringBuffer.toString();
        }
    }

    public static class FlowCtrlInfoHolder implements Serializable {
        private static final long serialVersionUID = 6307563052429742524L;
        Map<String, FlowControlInfo> flowCtrlMap = null;

        public FlowControlInfo get(String str, String str2) {
            if (this.flowCtrlMap == null) {
                return null;
            }
            if (!TextUtils.isEmpty(str2)) {
                str = a.a(str, BaseParamBuilder.DIVIDER, str2);
            }
            return this.flowCtrlMap.get(str);
        }

        public void put(String str, String str2, FlowControlInfo flowControlInfo) {
            if (!TextUtils.isEmpty(str2)) {
                str = a.a(str, BaseParamBuilder.DIVIDER, str2);
            }
            if (this.flowCtrlMap == null) {
                this.flowCtrlMap = new HashMap();
            }
            this.flowCtrlMap.put(str, flowControlInfo);
        }
    }

    public FlowControl(Context context) {
        this.mContext = context;
    }

    private void checkFlowCtrl() {
        FlowCtrlInfoHolder flowCtrlInfoHolder = this.mFlowCtrlHolder;
        if (flowCtrlInfoHolder == null || flowCtrlInfoHolder.flowCtrlMap == null) {
            return;
        }
        synchronized (this) {
            try {
                Iterator<Map.Entry<String, FlowControlInfo>> it = this.mFlowCtrlHolder.flowCtrlMap.entrySet().iterator();
                while (it.hasNext()) {
                    if (it.next().getValue().isExpired()) {
                        it.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private boolean checkFlowCtrlInfo(long j12, long j13) {
        if (j12 != 0 && j13 > 0) {
            return true;
        }
        ALog.e(TAG, "error flow ctrl info", new Object[0]);
        return false;
    }

    public long getFlowCtrlDelay(String str, String str2) {
        long j12;
        long j13;
        long j14;
        FlowCtrlInfoHolder flowCtrlInfoHolder = this.mFlowCtrlHolder;
        long j15 = 0;
        if (flowCtrlInfoHolder == null || flowCtrlInfoHolder.flowCtrlMap == null || TextUtils.isEmpty(str)) {
            return 0L;
        }
        synchronized (this) {
            try {
                FlowControlInfo flowControlInfo = this.mFlowCtrlHolder.get(SERVICE_ALL, null);
                FlowControlInfo flowControlInfo2 = this.mFlowCtrlHolder.get(SERVICE_ALL_BRUSH, null);
                FlowControlInfo flowControlInfo3 = this.mFlowCtrlHolder.get(str, null);
                FlowControlInfo flowControlInfo4 = this.mFlowCtrlHolder.get(str, str2);
                j12 = (flowControlInfo == null || flowControlInfo.isExpired()) ? 0L : flowControlInfo.delayTime;
                long j16 = (flowControlInfo2 == null || flowControlInfo2.isExpired()) ? 0L : flowControlInfo2.delayTime;
                j13 = (flowControlInfo3 == null || flowControlInfo3.isExpired()) ? 0L : flowControlInfo3.delayTime;
                if (flowControlInfo4 != null && !flowControlInfo4.isExpired()) {
                    j15 = flowControlInfo4.delayTime;
                }
                j14 = -1;
                if (j12 != -1 && j15 != -1 && j13 != -1) {
                    if (j16 == -1) {
                        j14 = -1000;
                    } else {
                        long j17 = j12 > j15 ? j12 : j15;
                        j14 = j17 > j13 ? j17 : j13;
                    }
                }
                if ((flowControlInfo4 != null && flowControlInfo4.isExpired()) || (flowControlInfo != null && flowControlInfo.isExpired())) {
                    checkFlowCtrl();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        StringBuilder sbC = i.c("getFlowCtrlDelay service ", str, " biz ", str2, " result:");
        sbC.append(j14);
        sbC.append(" global:");
        sbC.append(j12);
        sbC.append(" serviceDelay:");
        sbC.append(j13);
        sbC.append(" bidDelay:");
        sbC.append(j15);
        ALog.e(TAG, sbC.toString(), new Object[0]);
        return j14;
    }

    /* JADX WARN: Code duplicated, block: B:70:0x012b A[Catch: all -> 0x011f, TryCatch #7 {all -> 0x011f, blocks: (B:70:0x012b, B:71:0x0142, B:73:0x0148, B:63:0x0116), top: B:109:0x0092 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:70:0x012b, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v20 */
    /* JADX WARN: Type inference failed for: r16v21 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r19v0, types: [long] */
    /* JADX WARN: Type inference failed for: r19v1, types: [long] */
    /* JADX WARN: Type inference failed for: r23v0, types: [com.taobao.accs.flowcontrol.FlowControl] */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v8, types: [long] */
    public int updateFlowCtrlInfo(Map<Integer, String> map, String str) {
        long jLongValue;
        ?? r13;
        long j12;
        ?? r16;
        int i12;
        boolean z12;
        boolean z13;
        FlowControlInfo flowControlInfo;
        boolean z14;
        ?? r14;
        if (map != null) {
            try {
                String str2 = map.get(Integer.valueOf(TaoBaseService.ExtHeaderType.TYPE_STATUS.ordinal()));
                String str3 = map.get(Integer.valueOf(TaoBaseService.ExtHeaderType.TYPE_DELAY.ordinal()));
                String str4 = map.get(Integer.valueOf(TaoBaseService.ExtHeaderType.TYPE_EXPIRE.ordinal()));
                String str5 = map.get(Integer.valueOf(TaoBaseService.ExtHeaderType.TYPE_BUSINESS.ordinal()));
                int iIntValue = TextUtils.isEmpty(str2) ? 0 : Integer.valueOf(str2).intValue();
                try {
                    jLongValue = TextUtils.isEmpty(str3) ? 0L : Long.valueOf(str3).longValue();
                    try {
                        ?? LongValue = TextUtils.isEmpty(str4) ? 0 : Long.valueOf(str4).longValue();
                        if ((iIntValue != 420 && iIntValue != 421 && iIntValue != 422) || !checkFlowCtrlInfo(jLongValue, LongValue)) {
                            return 0;
                        }
                        try {
                            synchronized (this) {
                                try {
                                    if (this.mFlowCtrlHolder == null) {
                                        this.mFlowCtrlHolder = new FlowCtrlInfoHolder();
                                    }
                                    try {
                                        try {
                                            if (iIntValue == 420) {
                                                z12 = iIntValue == true ? 1 : 0;
                                                try {
                                                    j12 = jLongValue;
                                                    flowControlInfo = new FlowControlInfo(SERVICE_ALL, "", z12 ? 1 : 0, j12, LongValue, System.currentTimeMillis());
                                                    z14 = z12 ? 1 : 0;
                                                    this.mFlowCtrlHolder.put(SERVICE_ALL, "", flowControlInfo);
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    j12 = jLongValue;
                                                    boolean z15 = z12 ? 1 : 0;
                                                    r16 = z12;
                                                    try {
                                                        throw th;
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        r13 = r16;
                                                        jLongValue = j12;
                                                    }
                                                }
                                            } else {
                                                ?? r19 = LongValue;
                                                char c12 = iIntValue == true ? 1 : 0;
                                                j12 = jLongValue;
                                                if (c12 == 422) {
                                                    flowControlInfo = new FlowControlInfo(SERVICE_ALL_BRUSH, "", c12 == true ? 1 : 0, j12, r19, System.currentTimeMillis());
                                                    z14 = c12 == true ? 1 : 0;
                                                    this.mFlowCtrlHolder.put(SERVICE_ALL_BRUSH, "", flowControlInfo);
                                                } else if (c12 != 421 || TextUtils.isEmpty(str)) {
                                                    z13 = c12 == true ? 1 : 0;
                                                    flowControlInfo = null;
                                                } else {
                                                    jLongValue = j12;
                                                    try {
                                                        long jCurrentTimeMillis = System.currentTimeMillis();
                                                        iIntValue = c12 == true ? 1 : 0;
                                                        FlowControlInfo flowControlInfo2 = new FlowControlInfo(str, str5, iIntValue == true ? 1 : 0, jLongValue, r19, jCurrentTimeMillis);
                                                        z13 = iIntValue == true ? 1 : 0;
                                                        j12 = jLongValue;
                                                        this.mFlowCtrlHolder.put(str, str5, flowControlInfo2);
                                                        flowControlInfo = flowControlInfo2;
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        i12 = c12 == true ? 1 : 0;
                                                        j12 = jLongValue;
                                                        r16 = i12;
                                                        throw th;
                                                    }
                                                }
                                                if (flowControlInfo != null) {
                                                    ALog.e(TAG, "updateFlowCtrlInfo " + flowControlInfo.toString(), new Object[0]);
                                                }
                                                r14 = z13;
                                                jLongValue = j12;
                                            }
                                            z12 = z14;
                                            z13 = z12;
                                            if (flowControlInfo != null) {
                                                ALog.e(TAG, "updateFlowCtrlInfo " + flowControlInfo.toString(), new Object[0]);
                                            }
                                            r14 = z13;
                                            jLongValue = j12;
                                        } catch (Throwable th5) {
                                            th = th5;
                                            r16 = LongValue;
                                            throw th;
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    i12 = iIntValue;
                                }
                            }
                        } catch (Throwable th8) {
                            th = th8;
                        }
                    } catch (Throwable th9) {
                        th = th9;
                        boolean z16 = iIntValue == true ? 1 : 0;
                        r13 = iIntValue;
                    }
                } catch (Throwable th10) {
                    th = th10;
                    boolean z17 = iIntValue == true ? 1 : 0;
                    jLongValue = 0;
                    r13 = iIntValue;
                }
            } catch (Throwable th11) {
                th = th11;
                jLongValue = 0;
                r13 = 0;
            }
            ALog.e(TAG, "updateFlowCtrlInfo", th, new Object[0]);
            r14 = r13;
        } else {
            jLongValue = 0;
            r14 = 0;
        }
        if (jLongValue > 0) {
            return 1;
        }
        if (jLongValue == 0) {
            return 0;
        }
        return 422 == r14 ? 3 : 2;
    }
}
