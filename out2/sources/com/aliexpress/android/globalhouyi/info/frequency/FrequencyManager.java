package com.aliexpress.android.globalhouyi.info.frequency;

import aj1.j;
import android.annotation.SuppressLint;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import t30.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class FrequencyManager extends b30.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Code duplicated, block: B:97:0x01ca  */
    public final int k(String str, String str2, long j, long j2, long j3, int i, long j4, long j5, long j6) {
        int i2;
        char c;
        FrequencyInfo frequencyInfo;
        int i3;
        long jLongValue;
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        int i4 = 4;
        if (InstrumentAPI.support(iSurgeon, "-1580993564")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1580993564", new Object[]{this, str, str2, Long.valueOf(j), Long.valueOf(j2), Long.valueOf(j3), Integer.valueOf(i), Long.valueOf(j4), Long.valueOf(j5), Long.valueOf(j6)})).intValue();
        }
        try {
            if (n(j3, j6) && j2 > 0 && j > 0) {
                if (!this.b) {
                    a();
                }
                if (this.a != null && !TextUtils.isEmpty(str)) {
                    synchronized (FrequencyManager.class) {
                        try {
                            JSONObject jSONObject = this.a.getJSONObject(str);
                            if (jSONObject == null) {
                                f.g("configCheck", str2, "checkFrequencyInfo.infoJsonConfigObject=null", new Object[0]);
                                return 1;
                            }
                            if (jSONObject.containsKey(str2)) {
                                i2 = 3;
                                try {
                                    c = 1;
                                    frequencyInfo = (FrequencyInfo) jSONObject.getJSONObject(str2).toJavaObject(FrequencyInfo.class);
                                } catch (Throwable th) {
                                    th = th;
                                    throw th;
                                }
                            } else {
                                i2 = 3;
                                c = 1;
                                frequencyInfo = new FrequencyInfo();
                            }
                            if (j6 > 0) {
                                i3 = 2;
                                if ((j2 - frequencyInfo.lastIncreaseTime) / 1000 < j6) {
                                    f.g("configCheck", str2, "checkFrequencyInfo.interval.fail.", new Object[0]);
                                    return 5;
                                }
                            } else {
                                i3 = 2;
                            }
                            if (j3 <= 0) {
                                f.g("configCheck", str2, "checkFrequencyInfo.frequencySecs<=0.", new Object[0]);
                                return 0;
                            }
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "329566683")) {
                                Long lValueOf = Long.valueOf(j3);
                                Long lValueOf2 = Long.valueOf(j2);
                                Long lValueOf3 = Long.valueOf(j);
                                Long lValueOf4 = Long.valueOf(j4);
                                Object[] objArr = new Object[5];
                                objArr[0] = this;
                                objArr[c] = lValueOf;
                                objArr[i3] = lValueOf2;
                                objArr[i2] = lValueOf3;
                                objArr[4] = lValueOf4;
                                jLongValue = ((Long) iSurgeon2.surgeon$dispatch("329566683", objArr)).longValue();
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
                                return i3;
                            }
                            frequencyInfo.curFIndex = jLongValue;
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "-1469073645")) {
                                Long lValueOf5 = Long.valueOf(j3);
                                Long lValueOf6 = Long.valueOf(j2);
                                Long lValueOf7 = Long.valueOf(j);
                                Long lValueOf8 = Long.valueOf(j4);
                                Long lValueOf9 = Long.valueOf(j5);
                                Object[] objArr2 = new Object[6];
                                objArr2[0] = this;
                                objArr2[c] = lValueOf5;
                                objArr2[i3] = lValueOf6;
                                objArr2[i2] = lValueOf7;
                                objArr2[4] = lValueOf8;
                                objArr2[5] = lValueOf9;
                                zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("-1469073645", objArr2)).booleanValue();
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
                                    return i2;
                                }
                                i4 = 0;
                            } else {
                                f.g("configCheck", str2, "FrequencyManager.checkFrequencyInfo.index=%s.not inEnableSection.", Long.valueOf(jLongValue));
                            }
                            jSONObject.put(str2, frequencyInfo);
                            this.a.put(str, jSONObject);
                            j();
                            return i4;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                }
                f.g("configCheck", str2, "checkFrequencyInfo.mFileJsonObject=null", new Object[0]);
                return 1;
            }
            return -1;
        } catch (Throwable th3) {
            f.h("FrequencyManager.checkFrequencyInfo.error.", th3);
            return 1;
        }
    }

    public final void l(ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1511247055")) {
            iSurgeon.surgeon$dispatch("1511247055", new Object[]{this, arrayList});
            return;
        }
        if (arrayList.isEmpty()) {
            return;
        }
        if (this.a == null) {
            f.b("FrequencyManager clearInfoKey, mFileJsonObject == null, infoKeys: " + arrayList);
            return;
        }
        synchronized (FrequencyManager.class) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (this.a.containsKey(str)) {
                        this.a.put(str, new JSONObject());
                    }
                }
                j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final FrequencyInfo m(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1550446021")) {
            return (FrequencyInfo) iSurgeon.surgeon$dispatch("-1550446021", new Object[]{this, str, str2});
        }
        try {
            if (!this.b) {
                a();
            }
            if (this.a == null) {
                return null;
            }
            synchronized (FrequencyManager.class) {
                try {
                    JSONObject jSONObject = this.a.getJSONObject(str);
                    if (jSONObject == null) {
                        return null;
                    }
                    return jSONObject.containsKey(str2) ? (FrequencyInfo) jSONObject.getObject(str2, FrequencyInfo.class) : null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            f.h("FrequencyManager.getFrequencyInfo.error.", th2);
            return null;
        }
    }

    public final boolean n(long j, long j2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "503968353")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("503968353", new Object[]{this, Long.valueOf(j), Long.valueOf(j2)})).booleanValue();
        }
        return j > 0 || j2 > 0;
    }

    public final void o(String str, ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1034940267")) {
            iSurgeon.surgeon$dispatch("1034940267", new Object[]{this, str, arrayList});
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
            if (!this.b) {
                a();
            }
            if (this.a != null && !TextUtils.isEmpty(str)) {
                synchronized (FrequencyManager.class) {
                    try {
                        JSONObject jSONObject = this.a.getJSONObject(str);
                        JSONObject jSONObject2 = new JSONObject();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            String str2 = (String) it.next();
                            if (!TextUtils.isEmpty(str2)) {
                                FrequencyInfo frequencyInfo = new FrequencyInfo();
                                if (jSONObject != null && jSONObject.containsKey(str2)) {
                                    FrequencyInfo frequencyInfo2 = (FrequencyInfo) jSONObject.getJSONObject(str2).toJavaObject(FrequencyInfo.class);
                                    frequencyInfo2.reduceMapSize(100);
                                    frequencyInfo.popInfoMap = frequencyInfo2.popInfoMap;
                                    frequencyInfo.curFIndex = frequencyInfo2.curFIndex;
                                    frequencyInfo.lastIncreaseTime = frequencyInfo2.lastIncreaseTime;
                                }
                                jSONObject2.put(str2, frequencyInfo);
                            }
                        }
                        this.a.put(str, jSONObject2);
                        j();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            f.h("FrequencyManager.putFrequencyInfos.error.", th2);
        }
    }

    public final int p(int i, String str, String str2, long j, long j2, long j3, long j4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2020183555")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2020183555", new Object[]{this, str, str2, Long.valueOf(j), Long.valueOf(j2), Long.valueOf(j3), Integer.valueOf(i), Long.valueOf(j4)})).intValue();
        }
        try {
            if (n(j3, j4) && j2 > 0 && j > 0) {
                if (!this.b) {
                    a();
                }
                try {
                    if (this.a == null || TextUtils.isEmpty(str)) {
                        f.g("configCheck", str2, "updateFrequencyInfo.mFileJsonObject=null", new Object[0]);
                        HashMap map = new HashMap();
                        map.put("popTrackTag", "true");
                        j.e("CheckResult_commonFailed_empty", map);
                        return 1;
                    }
                    try {
                        synchronized (FrequencyManager.class) {
                            try {
                                JSONObject jSONObject = this.a.getJSONObject(str);
                                if (jSONObject == null) {
                                    f.g("configCheck", str2, "updateFrequencyInfo.infoJsonConfigObject=null", new Object[0]);
                                    HashMap map2 = new HashMap();
                                    map2.put("popTrackTag", "true");
                                    j.e("CheckResult_commonFailed_infoJsonConfigObject_empty", map2);
                                    return 1;
                                }
                                FrequencyInfo frequencyInfo = jSONObject.containsKey(str2) ? (FrequencyInfo) jSONObject.getJSONObject(str2).toJavaObject(FrequencyInfo.class) : new FrequencyInfo();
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
                                        return 3;
                                    }
                                    int iIntValue = frequencyInfo.popInfoMap.get(Long.valueOf(j5)).intValue() + 1;
                                    frequencyInfo.popInfoMap.put(Long.valueOf(j5), Integer.valueOf(iIntValue));
                                    frequencyInfo.lastIncreaseTime = j2;
                                    f.g("configCheck", str2, "FrequencyManager.updateFrequencyInfo.update.index=%s.curFPopTimes=%s.", Long.valueOf(j5), Integer.valueOf(iIntValue));
                                }
                                jSONObject.put(str2, frequencyInfo);
                                this.a.put(str, jSONObject);
                                j();
                                return 0;
                            } catch (Throwable th) {
                                th = th;
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
                f.h("FrequencyManager.updateFrequencyInfo.error.", th);
                HashMap map3 = new HashMap();
                map3.put("popTrackTag", "true");
                map3.put("reason", Arrays.toString(th.getStackTrace()));
                j.e("CheckResult_commonFailed", map3);
                return 1;
            }
            return -1;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    @SuppressLint({"UseSparseArrays"})
    public static class FrequencyInfo implements Serializable, Parcelable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final Parcelable.Creator<FrequencyInfo> CREATOR = new a();
        public long curFIndex;
        public long lastIncreaseTime;
        public Map<Long, Integer> popInfoMap;

        public class a implements Parcelable.Creator<FrequencyInfo> {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // android.os.Parcelable.Creator
            public final FrequencyInfo createFromParcel(Parcel parcel) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1135150672") ? (FrequencyInfo) iSurgeon.surgeon$dispatch("-1135150672", new Object[]{this, parcel}) : new FrequencyInfo(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final FrequencyInfo[] newArray(int i) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1404293017") ? (FrequencyInfo[]) iSurgeon.surgeon$dispatch("1404293017", new Object[]{this, Integer.valueOf(i)}) : new FrequencyInfo[i];
            }
        }

        public FrequencyInfo() {
            this.curFIndex = 0L;
            this.popInfoMap = new HashMap();
            this.lastIncreaseTime = 0L;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2084006070")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-2084006070", new Object[]{this})).intValue();
            }
            return 0;
        }

        public void reduceMapSize(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "933775532")) {
                iSurgeon.surgeon$dispatch("933775532", new Object[]{this, Integer.valueOf(i)});
                return;
            }
            if (i <= 0) {
                return;
            }
            try {
                int size = this.popInfoMap.size();
                if (size > i) {
                    ArrayList arrayList = new ArrayList(this.popInfoMap.keySet());
                    Collections.sort(arrayList);
                    for (int i2 = 0; i2 < size - i; i2++) {
                        this.popInfoMap.remove(arrayList.get(i2));
                    }
                }
            } catch (Throwable th) {
                f.h("FrequencyManager.reduceMapSize.error.", th);
            }
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1766845121")) {
                iSurgeon.surgeon$dispatch("1766845121", new Object[]{this, parcel, Integer.valueOf(i)});
                return;
            }
            parcel.writeLong(this.curFIndex);
            parcel.writeLong(this.lastIncreaseTime);
            parcel.writeInt(this.popInfoMap.size());
            for (Map.Entry<Long, Integer> entry : this.popInfoMap.entrySet()) {
                parcel.writeLong(entry.getKey().longValue());
                parcel.writeInt(entry.getValue().intValue());
            }
        }

        public FrequencyInfo(Parcel parcel) {
            this.curFIndex = 0L;
            this.popInfoMap = new HashMap();
            this.lastIncreaseTime = 0L;
            this.curFIndex = parcel.readLong();
            this.lastIncreaseTime = parcel.readLong();
            int i = parcel.readInt();
            for (int i2 = 0; i2 < i; i2++) {
                this.popInfoMap.put(Long.valueOf(parcel.readLong()), Integer.valueOf(parcel.readInt()));
            }
        }
    }
}
