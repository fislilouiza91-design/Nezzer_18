package com.ahe.android.hybridengine.model;

import androidx.collection.e;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHELongSparseArray<E> extends e<E> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public AHELongSparseArray() {
    }

    public void putAll(AHELongSparseArray<E> aHELongSparseArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1341380272")) {
            iSurgeon.surgeon$dispatch("1341380272", new Object[]{this, aHELongSparseArray});
        } else {
            if (aHELongSparseArray == null) {
                return;
            }
            for (int i10 = 0; i10 < aHELongSparseArray.size(); i10++) {
                put(aHELongSparseArray.keyAt(i10), aHELongSparseArray.valueAt(i10));
            }
        }
    }

    public AHELongSparseArray(int i10) {
        super(i10);
    }

    public AHELongSparseArray(AHELongSparseArray<E> aHELongSparseArray) {
        putAll((AHELongSparseArray) aHELongSparseArray);
    }

    public void putAll(Map<Long, E> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2034093611")) {
            iSurgeon.surgeon$dispatch("2034093611", new Object[]{this, map});
        } else {
            if (map == null) {
                return;
            }
            for (Map.Entry<Long, E> entry : map.entrySet()) {
                put(entry.getKey().longValue(), entry.getValue());
            }
        }
    }
}
