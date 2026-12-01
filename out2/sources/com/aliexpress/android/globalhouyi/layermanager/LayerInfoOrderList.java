package com.aliexpress.android.globalhouyi.layermanager;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class LayerInfoOrderList extends ArrayList<c> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private c.a mListener;

    public LayerInfoOrderList(c.a aVar) {
        this.mListener = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$sort$0(c cVar, c cVar2) {
        return cVar.j() - cVar2.j();
    }

    private void sort() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1703804312")) {
            iSurgeon.surgeon$dispatch("-1703804312", new Object[]{this});
        } else {
            Collections.sort(this, new i30.b());
        }
    }

    public c findLayerInfoByLevel(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2107000614")) {
            return (c) iSurgeon.surgeon$dispatch("2107000614", new Object[]{this, Integer.valueOf(i)});
        }
        for (c cVar : this) {
            if (cVar.j() == i) {
                return cVar;
            }
        }
        c cVar2 = new c(i, this.mListener);
        add(cVar2);
        return cVar2;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1770029069")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1770029069", new Object[]{this, cVar})).booleanValue();
        }
        boolean zAdd = super.add(cVar);
        sort();
        return zAdd;
    }
}
