package com.taobao.message.configs;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.abtest.Variation;
import com.aliexpress.android.abtest.VariationSet;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class EmptyVariationSet implements VariationSet {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int BUCKET_ID_INVALID = -1;
    public static final Parcelable.Creator<EmptyVariationSet> CREATOR = new Parcelable.Creator<EmptyVariationSet>() { // from class: com.taobao.message.configs.EmptyVariationSet.1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EmptyVariationSet createFromParcel(Parcel parcel) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2103383304") ? (EmptyVariationSet) iSurgeon.surgeon$dispatch("-2103383304", new Object[]{this, parcel}) : new EmptyVariationSet(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EmptyVariationSet[] newArray(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1516569733") ? (EmptyVariationSet[]) iSurgeon.surgeon$dispatch("-1516569733", new Object[]{this, Integer.valueOf(i12)}) : new EmptyVariationSet[i12];
        }
    };

    public static class EmptyVariationSetHolder {
        private static final EmptyVariationSet INSTANCE = new EmptyVariationSet();

        private EmptyVariationSetHolder() {
        }
    }

    public static EmptyVariationSet getInstance() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-402351870") ? (EmptyVariationSet) iSurgeon.surgeon$dispatch("-402351870", new Object[0]) : EmptyVariationSetHolder.INSTANCE;
    }

    @Override // com.aliexpress.android.abtest.VariationSet
    public boolean contains(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "723774158")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("723774158", new Object[]{this, str})).booleanValue();
        }
        return false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1522819149")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1522819149", new Object[]{this})).intValue();
        }
        return 0;
    }

    @Override // com.aliexpress.android.abtest.VariationSet
    public long getExperimentBucketId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "946480871")) {
            return ((Long) iSurgeon.surgeon$dispatch("946480871", new Object[]{this})).longValue();
        }
        return -1L;
    }

    @Override // com.aliexpress.android.abtest.VariationSet
    public long getExperimentId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1871539441")) {
            return ((Long) iSurgeon.surgeon$dispatch("1871539441", new Object[]{this})).longValue();
        }
        return 0L;
    }

    @Override // com.aliexpress.android.abtest.VariationSet
    public long getExperimentReleaseId() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2023737028")) {
            return ((Long) iSurgeon.surgeon$dispatch("2023737028", new Object[]{this})).longValue();
        }
        return 0L;
    }

    @Override // com.aliexpress.android.abtest.VariationSet
    public Variation getVariation(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-353083977")) {
            return (Variation) iSurgeon.surgeon$dispatch("-353083977", new Object[]{this, str});
        }
        return null;
    }

    @Override // com.aliexpress.android.abtest.VariationSet
    public Iterator<Variation> iterator() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1990284410")) {
            return (Iterator) iSurgeon.surgeon$dispatch("-1990284410", new Object[]{this});
        }
        return null;
    }

    @Override // com.aliexpress.android.abtest.VariationSet
    public int size() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1526614225")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1526614225", new Object[]{this})).intValue();
        }
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-537597922")) {
            iSurgeon.surgeon$dispatch("-537597922", new Object[]{this, parcel, Integer.valueOf(i12)});
        }
    }

    private EmptyVariationSet() {
    }

    private EmptyVariationSet(Parcel parcel) {
    }
}
