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
import com.taobao.tao.log.statistics.TLogEventConst;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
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
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final int k(String str, String str2, long j12, long j13, long j14, int i12, long j15, long j16, long j17) {
        int i13;
        char c12;
        FrequencyInfo frequencyInfo;
        int i14;
        long jLongValue;
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        int i15 = 4;
        if (InstrumentAPI.support(iSurgeon, "-1580993564")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1580993564", new Object[]{this, str, str2, Long.valueOf(j12), Long.valueOf(j13), Long.valueOf(j14), Integer.valueOf(i12), Long.valueOf(j15), Long.valueOf(j16), Long.valueOf(j17)})).intValue();
        }
        try {
            if (n(j14, j17) && j13 > 0 && j12 > 0) {
                if (!this.f5585b) {
                    a();
                }
                if (this.f5584a != null && !TextUtils.isEmpty(str)) {
                    synchronized (FrequencyManager.class) {
                        try {
                            JSONObject jSONObject = this.f5584a.getJSONObject(str);
                            if (jSONObject == null) {
                                f.g("configCheck", str2, "checkFrequencyInfo.infoJsonConfigObject=null", new Object[0]);
                                return 1;
                            }
                            if (jSONObject.containsKey(str2)) {
                                i13 = 3;
                                try {
                                    c12 = 1;
                                    frequencyInfo = (FrequencyInfo) jSONObject.getJSONObject(str2).toJavaObject(FrequencyInfo.class);
                                } catch (Throwable th2) {
                                    th = th2;
                                    throw th;
                                }
                            } else {
                                i13 = 3;
                                c12 = 1;
                                frequencyInfo = new FrequencyInfo();
                            }
                            if (j17 > 0) {
                                i14 = 2;
                                if ((j13 - frequencyInfo.lastIncreaseTime) / 1000 < j17) {
                                    f.g("configCheck", str2, "checkFrequencyInfo.interval.fail.", new Object[0]);
                                    return 5;
                                }
                            } else {
                                i14 = 2;
                            }
                            if (j14 <= 0) {
                                f.g("configCheck", str2, "checkFrequencyInfo.frequencySecs<=0.", new Object[0]);
                                return 0;
                            }
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "329566683")) {
                                Long lValueOf = Long.valueOf(j14);
                                Long lValueOf2 = Long.valueOf(j13);
                                Long lValueOf3 = Long.valueOf(j12);
                                Long lValueOf4 = Long.valueOf(j15);
                                Object[] objArr = new Object[5];
                                objArr[0] = this;
                                objArr[c12] = lValueOf;
                                objArr[i14] = lValueOf2;
                                objArr[i13] = lValueOf3;
                                objArr[4] = lValueOf4;
                                jLongValue = ((Long) iSurgeon2.surgeon$dispatch("329566683", objArr)).longValue();
                            } else {
                                long j18 = j13 - j12;
                                if (j18 <= 0) {
                                    jLongValue = -1;
                                } else {
                                    long j19 = j18 / 1000;
                                    long j22 = j15 < 0 ? 0L : j15;
                                    if (j22 > 0) {
                                        jLongValue = j19 < j22 ? 0L : ((j19 - j22) / j14) + 1;
                                    } else {
                                        jLongValue = j19 / j14;
                                    }
                                }
                            }
                            if (jLongValue < 0) {
                                f.g("configCheck", str2, "FrequencyManager.checkFrequencyInfo.not started.", new Object[0]);
                                return i14;
                            }
                            frequencyInfo.curFIndex = jLongValue;
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "-1469073645")) {
                                Long lValueOf5 = Long.valueOf(j14);
                                Long lValueOf6 = Long.valueOf(j13);
                                Long lValueOf7 = Long.valueOf(j12);
                                Long lValueOf8 = Long.valueOf(j15);
                                Long lValueOf9 = Long.valueOf(j16);
                                Object[] objArr2 = new Object[6];
                                objArr2[0] = this;
                                objArr2[c12] = lValueOf5;
                                objArr2[i14] = lValueOf6;
                                objArr2[i13] = lValueOf7;
                                objArr2[4] = lValueOf8;
                                objArr2[5] = lValueOf9;
                                zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("-1469073645", objArr2)).booleanValue();
                            } else if (j16 <= 0 || j16 >= j14) {
                                zBooleanValue = true;
                            } else {
                                long j23 = j13 - j12;
                                if (j23 > 0) {
                                    long j24 = j23 / 1000;
                                    long j25 = j15 < 0 ? 0L : j15;
                                    if (j25 <= 0 || j24 >= j25) {
                                        long j26 = (j24 - j25) / j14;
                                        Long.signum(j26);
                                        if (j24 - ((j26 * j14) + j25) < j16) {
                                            zBooleanValue = true;
                                        }
                                    } else if (j24 < j16) {
                                        zBooleanValue = true;
                                    }
                                }
                                zBooleanValue = false;
                            }
                            if (zBooleanValue) {
                                if (frequencyInfo.popInfoMap.get(Long.valueOf(jLongValue)) == null) {
                                    frequencyInfo.popInfoMap.put(Long.valueOf(jLongValue), 0);
                                } else if (i12 > 0 && frequencyInfo.popInfoMap.get(Long.valueOf(jLongValue)).intValue() >= i12) {
                                    Long lValueOf10 = Long.valueOf(jLongValue);
                                    Integer num = frequencyInfo.popInfoMap.get(Long.valueOf(jLongValue));
                                    Object[] objArr3 = new Object[2];
                                    objArr3[0] = lValueOf10;
                                    objArr3[c12] = num;
                                    f.g("configCheck", str2, "FrequencyManager.checkFrequencyInfo.index=%s.curFPopTimes{%s} is max.Can't open.", objArr3);
                                    return i13;
                                }
                                i15 = 0;
                            } else {
                                f.g("configCheck", str2, "FrequencyManager.checkFrequencyInfo.index=%s.not inEnableSection.", Long.valueOf(jLongValue));
                            }
                            jSONObject.put(str2, (Object) frequencyInfo);
                            this.f5584a.put(str, (Object) jSONObject);
                            j();
                            return i15;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                }
                f.g("configCheck", str2, "checkFrequencyInfo.mFileJsonObject=null", new Object[0]);
                return 1;
            }
            return -1;
        } catch (Throwable th4) {
            f.h("FrequencyManager.checkFrequencyInfo.error.", th4);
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
        if (this.f5584a == null) {
            f.b("FrequencyManager clearInfoKey, mFileJsonObject == null, infoKeys: " + arrayList);
            return;
        }
        synchronized (FrequencyManager.class) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (this.f5584a.containsKey(str)) {
                        this.f5584a.put(str, (Object) new JSONObject());
                    }
                }
                j();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final FrequencyInfo m(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1550446021")) {
            return (FrequencyInfo) iSurgeon.surgeon$dispatch("-1550446021", new Object[]{this, str, str2});
        }
        try {
            if (!this.f5585b) {
                a();
            }
            if (this.f5584a == null) {
                return null;
            }
            synchronized (FrequencyManager.class) {
                try {
                    JSONObject jSONObject = this.f5584a.getJSONObject(str);
                    if (jSONObject == null) {
                        return null;
                    }
                    return jSONObject.containsKey(str2) ? (FrequencyInfo) jSONObject.getObject(str2, FrequencyInfo.class) : null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            f.h("FrequencyManager.getFrequencyInfo.error.", th3);
            return null;
        }
    }

    public final boolean n(long j12, long j13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "503968353")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("503968353", new Object[]{this, Long.valueOf(j12), Long.valueOf(j13)})).booleanValue();
        }
        return j12 > 0 || j13 > 0;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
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
            if (!this.f5585b) {
                a();
            }
            if (this.f5584a != null && !TextUtils.isEmpty(str)) {
                synchronized (FrequencyManager.class) {
                    try {
                        JSONObject jSONObject = this.f5584a.getJSONObject(str);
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
                                jSONObject2.put(str2, (Object) frequencyInfo);
                            }
                        }
                        this.f5584a.put(str, (Object) jSONObject2);
                        j();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        } catch (Throwable th3) {
            f.h("FrequencyManager.putFrequencyInfos.error.", th3);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final int p(int i12, String str, String str2, long j12, long j13, long j14, long j15) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2020183555")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2020183555", new Object[]{this, str, str2, Long.valueOf(j12), Long.valueOf(j13), Long.valueOf(j14), Integer.valueOf(i12), Long.valueOf(j15)})).intValue();
        }
        try {
            if (n(j14, j15) && j13 > 0 && j12 > 0) {
                if (!this.f5585b) {
                    a();
                }
                try {
                    if (this.f5584a == null || TextUtils.isEmpty(str)) {
                        f.g("configCheck", str2, "updateFrequencyInfo.mFileJsonObject=null", new Object[0]);
                        HashMap map = new HashMap();
                        map.put("popTrackTag", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
                        j.e("CheckResult_commonFailed_empty", map);
                        return 1;
                    }
                    try {
                        synchronized (FrequencyManager.class) {
                            try {
                                JSONObject jSONObject = this.f5584a.getJSONObject(str);
                                if (jSONObject == null) {
                                    f.g("configCheck", str2, "updateFrequencyInfo.infoJsonConfigObject=null", new Object[0]);
                                    HashMap map2 = new HashMap();
                                    map2.put("popTrackTag", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
                                    j.e("CheckResult_commonFailed_infoJsonConfigObject_empty", map2);
                                    return 1;
                                }
                                FrequencyInfo frequencyInfo = jSONObject.containsKey(str2) ? (FrequencyInfo) jSONObject.getJSONObject(str2).toJavaObject(FrequencyInfo.class) : new FrequencyInfo();
                                if (j13 - j12 <= 0) {
                                    f.g("configCheck", str2, "FrequencyManager.updateFrequencyInfo.not started.", new Object[0]);
                                    return 2;
                                }
                                long j16 = frequencyInfo.curFIndex;
                                if (frequencyInfo.popInfoMap.get(Long.valueOf(j16)) == null) {
                                    frequencyInfo.popInfoMap.put(Long.valueOf(j16), 1);
                                    frequencyInfo.lastIncreaseTime = j13;
                                    f.g("configCheck", str2, "FrequencyManager.updateFrequencyInfo.init update.index=%s.curFPopTimes=1.", Long.valueOf(j16));
                                } else {
                                    if (i12 > 0 && frequencyInfo.popInfoMap.get(Long.valueOf(j16)).intValue() >= i12) {
                                        f.g("configCheck", str2, "FrequencyManager.checkFrequencyInfo.same index.curFPopTimes{%s} is max.Can't open.index=%s.", frequencyInfo.popInfoMap.get(Long.valueOf(j16)), Long.valueOf(j16));
                                        return 3;
                                    }
                                    int iIntValue = frequencyInfo.popInfoMap.get(Long.valueOf(j16)).intValue() + 1;
                                    frequencyInfo.popInfoMap.put(Long.valueOf(j16), Integer.valueOf(iIntValue));
                                    frequencyInfo.lastIncreaseTime = j13;
                                    f.g("configCheck", str2, "FrequencyManager.updateFrequencyInfo.update.index=%s.curFPopTimes=%s.", Long.valueOf(j16), Integer.valueOf(iIntValue));
                                }
                                jSONObject.put(str2, (Object) frequencyInfo);
                                this.f5584a.put(str, (Object) jSONObject);
                                j();
                                return 0;
                            } catch (Throwable th2) {
                                th = th2;
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
                f.h("FrequencyManager.updateFrequencyInfo.error.", th);
                HashMap map3 = new HashMap();
                map3.put("popTrackTag", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
                map3.put(TLogEventConst.PARAM_UPLOAD_REASON, Arrays.toString(th.getStackTrace()));
                j.e("CheckResult_commonFailed", map3);
                return 1;
            }
            return -1;
        } catch (Throwable th5) {
            th = th5;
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
            public final FrequencyInfo[] newArray(int i12) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1404293017") ? (FrequencyInfo[]) iSurgeon.surgeon$dispatch("1404293017", new Object[]{this, Integer.valueOf(i12)}) : new FrequencyInfo[i12];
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

        public void reduceMapSize(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "933775532")) {
                iSurgeon.surgeon$dispatch("933775532", new Object[]{this, Integer.valueOf(i12)});
                return;
            }
            if (i12 <= 0) {
                return;
            }
            try {
                int size = this.popInfoMap.size();
                if (size > i12) {
                    ArrayList arrayList = new ArrayList(this.popInfoMap.keySet());
                    Collections.sort(arrayList);
                    for (int i13 = 0; i13 < size - i12; i13++) {
                        this.popInfoMap.remove(arrayList.get(i13));
                    }
                }
            } catch (Throwable th2) {
                f.h("FrequencyManager.reduceMapSize.error.", th2);
            }
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1766845121")) {
                iSurgeon.surgeon$dispatch("1766845121", new Object[]{this, parcel, Integer.valueOf(i12)});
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
            int i12 = parcel.readInt();
            for (int i13 = 0; i13 < i12; i13++) {
                this.popInfoMap.put(Long.valueOf(parcel.readLong()), Integer.valueOf(parcel.readInt()));
            }
        }
    }
}
