package com.ahe.android.hybridengine.widget;

import android.util.SparseArray;
import android.util.SparseIntArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray<ArrayList<AHEWidgetNode>> f5684a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseIntArray f5685b = new SparseIntArray();

    public final AHEWidgetNode a(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1690004729")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1690004729", new Object[]{this, Integer.valueOf(i10)});
        }
        ArrayList<AHEWidgetNode> arrayList = this.f5684a.get(i10);
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size() - 1;
        AHEWidgetNode aHEWidgetNode = arrayList.get(size);
        arrayList.remove(size);
        return aHEWidgetNode;
    }

    public final void b(AHEWidgetNode aHEWidgetNode, int i10) {
        ArrayList<AHEWidgetNode> arrayList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1539846692")) {
            iSurgeon.surgeon$dispatch("-1539846692", new Object[]{this, Integer.valueOf(i10), aHEWidgetNode});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "1112505707");
        SparseIntArray sparseIntArray = this.f5685b;
        if (zSupport) {
            arrayList = (ArrayList) iSurgeon2.surgeon$dispatch("1112505707", new Object[]{this, Integer.valueOf(i10)});
        } else {
            SparseArray<ArrayList<AHEWidgetNode>> sparseArray = this.f5684a;
            ArrayList<AHEWidgetNode> arrayList2 = sparseArray.get(i10);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList<>();
                sparseArray.put(i10, arrayList2);
                if (sparseIntArray.indexOfKey(i10) < 0) {
                    sparseIntArray.put(i10, 10);
                }
            }
            arrayList = arrayList2;
        }
        if (sparseIntArray.get(i10) <= arrayList.size()) {
            return;
        }
        arrayList.add(aHEWidgetNode);
    }
}
