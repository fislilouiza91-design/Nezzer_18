package com.alibaba.aliexpress.android.search.core.net.datasource;

import android.os.Parcel;
import android.os.Parcelable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class SrpSearchLocalManagerV2 implements LocalDataManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final Parcelable.Creator<SrpSearchLocalManagerV2> CREATOR = new a();
    public final Map<String, Boolean> filterState = new HashMap();
    public final HashSet<String> selectedFilterKey = new HashSet<>();

    public class a implements Parcelable.Creator<SrpSearchLocalManagerV2> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.os.Parcelable.Creator
        public final SrpSearchLocalManagerV2 createFromParcel(Parcel parcel) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-818115082") ? (SrpSearchLocalManagerV2) iSurgeon.surgeon$dispatch("-818115082", new Object[]{this, parcel}) : new SrpSearchLocalManagerV2(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final SrpSearchLocalManagerV2[] newArray(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-447348363") ? (SrpSearchLocalManagerV2[]) iSurgeon.surgeon$dispatch("-447348363", new Object[]{this, Integer.valueOf(i10)}) : new SrpSearchLocalManagerV2[i10];
        }
    }

    public SrpSearchLocalManagerV2() {
    }

    public void addSelectedFilterKey(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-238494145")) {
            iSurgeon.surgeon$dispatch("-238494145", new Object[]{this, str});
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-905766738")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-905766738", new Object[]{this})).intValue();
        }
        return 0;
    }

    public void resetFilter() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1093574877")) {
            iSurgeon.surgeon$dispatch("-1093574877", new Object[]{this});
        } else {
            this.filterState.clear();
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1782832605")) {
            iSurgeon.surgeon$dispatch("1782832605", new Object[]{this, parcel, Integer.valueOf(i10)});
        }
    }

    public SrpSearchLocalManagerV2(Parcel parcel) {
    }
}
