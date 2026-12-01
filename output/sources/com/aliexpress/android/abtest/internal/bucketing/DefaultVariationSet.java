package com.aliexpress.android.abtest.internal.bucketing;

import android.os.Parcel;
import android.os.Parcelable;
import bu.b;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.abtest.Variation;
import com.aliexpress.android.abtest.VariationSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class DefaultVariationSet implements VariationSet {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final Parcelable.Creator<DefaultVariationSet> CREATOR = new a();
    private static final String TAG = "DefaultVariationSet";
    private long experimentGroupId;
    private long experimentId;
    private long experimentReleaseId;
    private Map<String, Variation> variations;

    public static final class a implements Parcelable.Creator<DefaultVariationSet> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.os.Parcelable.Creator
        public final DefaultVariationSet createFromParcel(Parcel parcel) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1802372362")) {
                return (DefaultVariationSet) iSurgeon.surgeon$dispatch("-1802372362", new Object[]{this, parcel});
            }
            try {
                return new DefaultVariationSet(parcel);
            } catch (Throwable th2) {
                b.h(DefaultVariationSet.TAG, th2.getMessage(), th2);
                return null;
            }
        }

        @Override // android.os.Parcelable.Creator
        public final DefaultVariationSet[] newArray(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "983210171") ? (DefaultVariationSet[]) iSurgeon.surgeon$dispatch("983210171", new Object[]{this, Integer.valueOf(i12)}) : new DefaultVariationSet[i12];
        }
    }

    public DefaultVariationSet() {
        this.variations = Collections.unmodifiableMap(new HashMap());
    }

    @Override // com.aliexpress.android.abtest.VariationSet
    public boolean contains(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1459242435") ? ((Boolean) iSurgeon.surgeon$dispatch("-1459242435", new Object[]{this, str})).booleanValue() : this.variations.containsKey(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-282141060")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-282141060", new Object[]{this})).intValue();
        }
        return 0;
    }

    @Override // com.aliexpress.android.abtest.VariationSet
    @Deprecated
    public long getExperimentBucketId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "689057304") ? ((Long) iSurgeon.surgeon$dispatch("689057304", new Object[]{this})).longValue() : this.experimentGroupId;
    }

    @Override // com.aliexpress.android.abtest.VariationSet
    public long getExperimentId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1674767586") ? ((Long) iSurgeon.surgeon$dispatch("1674767586", new Object[]{this})).longValue() : this.experimentId;
    }

    @Override // com.aliexpress.android.abtest.VariationSet
    public long getExperimentReleaseId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1661426253") ? ((Long) iSurgeon.surgeon$dispatch("-1661426253", new Object[]{this})).longValue() : this.experimentReleaseId;
    }

    @Override // com.aliexpress.android.abtest.VariationSet
    public Variation getVariation(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-464518490") ? (Variation) iSurgeon.surgeon$dispatch("-464518490", new Object[]{this, str}) : this.variations.get(str);
    }

    @Override // com.aliexpress.android.abtest.VariationSet
    public Iterator<Variation> iterator() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-944322057") ? (Iterator) iSurgeon.surgeon$dispatch("-944322057", new Object[]{this}) : this.variations.values().iterator();
    }

    public void setExperimentGroupId(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "78044369")) {
            iSurgeon.surgeon$dispatch("78044369", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.experimentGroupId = j12;
        }
    }

    public void setExperimentId(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1165509470")) {
            iSurgeon.surgeon$dispatch("-1165509470", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.experimentId = j12;
        }
    }

    public void setExperimentReleaseId(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "407662169")) {
            iSurgeon.surgeon$dispatch("407662169", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.experimentReleaseId = j12;
        }
    }

    public void setVariations(Map<String, Variation> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-761181077")) {
            iSurgeon.surgeon$dispatch("-761181077", new Object[]{this, map});
        } else {
            this.variations = map;
        }
    }

    @Override // com.aliexpress.android.abtest.VariationSet
    public int size() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-133606016") ? ((Integer) iSurgeon.surgeon$dispatch("-133606016", new Object[]{this})).intValue() : this.variations.size();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1356770767")) {
            iSurgeon.surgeon$dispatch("1356770767", new Object[]{this, parcel, Integer.valueOf(i12)});
            return;
        }
        try {
            parcel.writeLong(this.experimentId);
            parcel.writeLong(this.experimentReleaseId);
            parcel.writeLong(this.experimentGroupId);
            parcel.writeMap(this.variations);
        } catch (Throwable th2) {
            b.f(TAG, th2.getMessage(), th2);
        }
    }

    public DefaultVariationSet(Parcel parcel) {
        this.experimentId = parcel.readLong();
        this.experimentReleaseId = parcel.readLong();
        this.experimentGroupId = parcel.readLong();
        this.variations = parcel.readHashMap(DefaultVariationSet.class.getClassLoader());
    }

    public DefaultVariationSet(long j12, long j13, long j14, Map<String, Variation> map) {
        this.experimentId = j12;
        this.experimentReleaseId = j13;
        this.experimentGroupId = j14;
        this.variations = map;
    }
}
