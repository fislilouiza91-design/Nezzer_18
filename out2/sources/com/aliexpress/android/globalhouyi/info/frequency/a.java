package com.aliexpress.android.globalhouyi.info.frequency;

import android.os.Looper;
import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;
import t30.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public volatile JSONObject a;
    public final b30.c b = new b30.c("global_houyi_frequency_page");

    public void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1115915978")) {
            iSurgeon.surgeon$dispatch("1115915978", new Object[]{this});
        } else {
            this.a = this.b.e();
        }
    }

    /* JADX WARN: Code duplicated, block: B:87:0x01c4  */
    public final int b(String str, String str2, long j, long j2, long j3, int i, long j4, long j5, long j6) {
        char c;
        int i2;
        FrequencyManager.FrequencyInfo frequencyInfo;
        long jLongValue;
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        int i3 = 4;
        if (InstrumentAPI.support(iSurgeon, "-274292832")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-274292832", new Object[]{this, str, str2, Long.valueOf(j), Long.valueOf(j2), Long.valueOf(j3), Integer.valueOf(i), Long.valueOf(j4), Long.valueOf(j5), Long.valueOf(j6)})).intValue();
        }
        try {
            if (f(j3, j6) && j2 > 0 && j > 0) {
                synchronized (a.class) {
                    try {
                        JSONObject jSONObject = this.a;
                        if (jSONObject != null && !TextUtils.isEmpty(str)) {
                            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
                            if (jSONObject2 == null) {
                                f.g("configCheck", str2, "checkFrequencyInfo.infoJsonConfigObject=null", new Object[0]);
                                return 1;
                            }
                            if (jSONObject2.containsKey(str2)) {
                                c = 1;
                                i2 = 2;
                                frequencyInfo = (FrequencyManager.FrequencyInfo) jSONObject2.getJSONObject(str2).toJavaObject(FrequencyManager.FrequencyInfo.class);
                            } else {
                                c = 1;
                                i2 = 2;
                                frequencyInfo = new FrequencyManager.FrequencyInfo();
                            }
                            if (j6 > 0 && (j2 - frequencyInfo.lastIncreaseTime) / 1000 < j6) {
                                f.g("configCheck", str2, "checkFrequencyInfo.interval.fail.", new Object[0]);
                                return 5;
                            }
                            if (j3 <= 0) {
                                f.g("configCheck", str2, "checkFrequencyInfo.frequencySecs<=0.", new Object[0]);
                                return 0;
                            }
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "-1169635169")) {
                                Long lValueOf = Long.valueOf(j3);
                                Long lValueOf2 = Long.valueOf(j2);
                                Long lValueOf3 = Long.valueOf(j);
                                Long lValueOf4 = Long.valueOf(j4);
                                Object[] objArr = new Object[5];
                                objArr[0] = this;
                                objArr[c] = lValueOf;
                                objArr[i2] = lValueOf2;
                                objArr[3] = lValueOf3;
                                objArr[4] = lValueOf4;
                                jLongValue = ((Long) iSurgeon2.surgeon$dispatch("-1169635169", objArr)).longValue();
                            } else {
                                long j7 = j2 - j;
                                if (j7 <= 0) {
                                    jLongValue = -1;
                                } else {
                                    long j8 = j7 / 1000;
                                    long j9 = j4 < 0 ? 0L : j4;
                                    if (j9 > 0) {
                                        jLongValue = j8 < j9 ? 0L : ((j8 - j9) / j3) + 1;
                                    } else {
                                        jLongValue = j8 / j3;
                                    }
                                }
                            }
                            if (jLongValue < 0) {
                                f.g("configCheck", str2, "FrequencyManager.checkFrequencyInfo.not started.", new Object[0]);
                                return i2;
                            }
                            frequencyInfo.curFIndex = jLongValue;
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "1926010583")) {
                                Long lValueOf5 = Long.valueOf(j3);
                                Long lValueOf6 = Long.valueOf(j2);
                                Long lValueOf7 = Long.valueOf(j);
                                Long lValueOf8 = Long.valueOf(j4);
                                Long lValueOf9 = Long.valueOf(j5);
                                Object[] objArr2 = new Object[6];
                                objArr2[0] = this;
                                objArr2[c] = lValueOf5;
                                objArr2[i2] = lValueOf6;
                                objArr2[3] = lValueOf7;
                                objArr2[4] = lValueOf8;
                                objArr2[5] = lValueOf9;
                                zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("1926010583", objArr2)).booleanValue();
                            } else if (j5 <= 0 || j5 >= j3) {
                                zBooleanValue = true;
                            } else {
                                long j11 = j2 - j;
                                if (j11 > 0) {
                                    long j12 = j11 / 1000;
                                    long j13 = j4 < 0 ? 0L : j4;
                                    if (j13 <= 0 || j12 >= j13) {
                                        long j14 = (j12 - j13) / j3;
                                        Long.signum(j14);
                                        if (j12 - ((j14 * j3) + j13) < j5) {
                                            zBooleanValue = true;
                                        }
                                    } else if (j12 < j5) {
                                        zBooleanValue = true;
                                    }
                                }
                                zBooleanValue = false;
                            }
                            if (zBooleanValue) {
                                if (frequencyInfo.popInfoMap.get(Long.valueOf(jLongValue)) == null) {
                                    frequencyInfo.popInfoMap.put(Long.valueOf(jLongValue), 0);
                                } else if (i > 0 && frequencyInfo.popInfoMap.get(Long.valueOf(jLongValue)).intValue() >= i) {
                                    Long lValueOf10 = Long.valueOf(jLongValue);
                                    Integer num = frequencyInfo.popInfoMap.get(Long.valueOf(jLongValue));
                                    Object[] objArr3 = new Object[2];
                                    objArr3[0] = lValueOf10;
                                    objArr3[c] = num;
                                    f.g("configCheck", str2, "FrequencyManager.checkFrequencyInfo.index=%s.curFPopTimes{%s} is max.Can't open.", objArr3);
                                    return 3;
                                }
                                i3 = 0;
                            } else {
                                f.g("configCheck", str2, "FrequencyManager.checkFrequencyInfo.index=%s.not inEnableSection.", Long.valueOf(jLongValue));
                            }
                            jSONObject2.put(str2, frequencyInfo);
                            jSONObject.put(str, jSONObject2);
                            this.b.g(this.a.toJSONString());
                            return i3;
                        }
                        f.g("configCheck", str2, "checkFrequencyInfo.mFileJsonObject=null", new Object[0]);
                        return 1;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return -1;
        } catch (Throwable th2) {
            f.h("FrequencyManager.checkFrequencyInfo.error.", th2);
            return 1;
        }
    }

    public final void c(ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-44906093")) {
            iSurgeon.surgeon$dispatch("-44906093", new Object[]{this, arrayList});
            return;
        }
        if (arrayList.isEmpty()) {
            return;
        }
        synchronized (a.class) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (this.a.containsKey(str)) {
                        this.a.put(str, new JSONObject());
                    }
                }
                this.b.g(this.a.toJSONString());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final FrequencyManager.FrequencyInfo e(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-8166921")) {
            return (FrequencyManager.FrequencyInfo) iSurgeon.surgeon$dispatch("-8166921", new Object[]{this, str, str2});
        }
        try {
            synchronized (a.class) {
                try {
                    JSONObject jSONObject = this.a;
                    if (jSONObject == null) {
                        return null;
                    }
                    JSONObject jSONObject2 = jSONObject.getJSONObject(str);
                    if (jSONObject2 == null) {
                        return null;
                    }
                    return jSONObject2.containsKey(str2) ? (FrequencyManager.FrequencyInfo) jSONObject2.getObject(str2, FrequencyManager.FrequencyInfo.class) : null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            f.h("FrequencyManager.getFrequencyInfo.error.", th2);
            return null;
        }
    }

    public final boolean f(long j, long j2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-543893979")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-543893979", new Object[]{this, Long.valueOf(j), Long.valueOf(j2)})).booleanValue();
        }
        return j > 0 || j2 > 0;
    }

    public final void g(String str, ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2007639769")) {
            iSurgeon.surgeon$dispatch("-2007639769", new Object[]{this, str, arrayList});
            return;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                f.b("Please don't execute on UI Thread.");
                return;
            }
            synchronized (a.class) {
                try {
                    JSONObject jSONObject = this.a;
                    if (jSONObject != null && !TextUtils.isEmpty(str)) {
                        JSONObject jSONObject2 = jSONObject.getJSONObject(str);
                        JSONObject jSONObject3 = new JSONObject();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            String str2 = (String) it.next();
                            if (!TextUtils.isEmpty(str2)) {
                                FrequencyManager.FrequencyInfo frequencyInfo = new FrequencyManager.FrequencyInfo();
                                if (jSONObject2 != null && jSONObject2.containsKey(str2)) {
                                    FrequencyManager.FrequencyInfo frequencyInfo2 = (FrequencyManager.FrequencyInfo) jSONObject2.getJSONObject(str2).toJavaObject(FrequencyManager.FrequencyInfo.class);
                                    frequencyInfo2.reduceMapSize(100);
                                    frequencyInfo.popInfoMap = frequencyInfo2.popInfoMap;
                                    frequencyInfo.curFIndex = frequencyInfo2.curFIndex;
                                    frequencyInfo.lastIncreaseTime = frequencyInfo2.lastIncreaseTime;
                                }
                                jSONObject3.put(str2, frequencyInfo);
                            }
                        }
                        jSONObject.put(str, jSONObject3);
                        this.b.g(this.a.toJSONString());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            f.h("FrequencyManager.putFrequencyInfos.error.", th2);
        }
    }

    public final int h(int i, String str, String str2, long j, long j2, long j3, long j4) {
        int i2;
        int i3;
        FrequencyManager.FrequencyInfo frequencyInfo;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1762746049")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1762746049", new Object[]{this, str, str2, Long.valueOf(j), Long.valueOf(j2), Long.valueOf(j3), Integer.valueOf(i), Long.valueOf(j4)})).intValue();
        }
        try {
            if (f(j3, j4) && j2 > 0 && j > 0) {
                if (TextUtils.isEmpty(str)) {
                    f.g("configCheck", str2, "updateFrequencyInfo.infoKey=null", new Object[0]);
                    return 1;
                }
                try {
                    synchronized (a.class) {
                        try {
                            JSONObject jSONObject = this.a;
                            if (jSONObject == null) {
                                f.g("configCheck", str2, "updateFrequencyInfo.mFileJsonObject=null", new Object[0]);
                                return 1;
                            }
                            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
                            if (jSONObject2 == null) {
                                f.g("configCheck", str2, "updateFrequencyInfo.infoJsonConfigObject=null", new Object[0]);
                                return 1;
                            }
                            if (jSONObject2.containsKey(str2)) {
                                i3 = 3;
                                frequencyInfo = (FrequencyManager.FrequencyInfo) jSONObject2.getJSONObject(str2).toJavaObject(FrequencyManager.FrequencyInfo.class);
                            } else {
                                i3 = 3;
                                frequencyInfo = new FrequencyManager.FrequencyInfo();
                            }
                            if (j2 - j <= 0) {
                                f.g("configCheck", str2, "FrequencyManager.updateFrequencyInfo.not started.", new Object[0]);
                                return 2;
                            }
                            long j5 = frequencyInfo.curFIndex;
                            if (frequencyInfo.popInfoMap.get(Long.valueOf(j5)) == null) {
                                frequencyInfo.popInfoMap.put(Long.valueOf(j5), 1);
                                frequencyInfo.lastIncreaseTime = j2;
                                f.g("configCheck", str2, "FrequencyManager.updateFrequencyInfo.init update.index=%s.curFPopTimes=1.", Long.valueOf(j5));
                            } else {
                                if (i > 0 && frequencyInfo.popInfoMap.get(Long.valueOf(j5)).intValue() >= i) {
                                    f.g("configCheck", str2, "FrequencyManager.checkFrequencyInfo.same index.curFPopTimes{%s} is max.Can't open.index=%s.", frequencyInfo.popInfoMap.get(Long.valueOf(j5)), Long.valueOf(j5));
                                    return i3;
                                }
                                int iIntValue = frequencyInfo.popInfoMap.get(Long.valueOf(j5)).intValue() + 1;
                                frequencyInfo.popInfoMap.put(Long.valueOf(j5), Integer.valueOf(iIntValue));
                                frequencyInfo.lastIncreaseTime = j2;
                                f.g("configCheck", str2, "FrequencyManager.updateFrequencyInfo.update.index=%s.curFPopTimes=%s.", Long.valueOf(j5), Integer.valueOf(iIntValue));
                            }
                            jSONObject2.put(str2, frequencyInfo);
                            jSONObject.put(str, jSONObject2);
                            this.b.g(this.a.toJSONString());
                            return 0;
                        } catch (Throwable th) {
                            th = th;
                            i2 = 1;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    throw th;
                } catch (Throwable th3) {
                    th = th3;
                    f.h("FrequencyManager.updateFrequencyInfo.error.", th);
                    return i2;
                }
            }
            return -1;
        } catch (Throwable th4) {
            th = th4;
            i2 = 1;
        }
    }
}
