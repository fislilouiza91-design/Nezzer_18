package com.aliexpress.android.placeorder.types.popup;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class GlobalPopupData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public String popupData;

    @Nullable
    public String scheme;

    public boolean isValid() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1649215227")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1649215227", new Object[]{this})).booleanValue();
        }
        String str = this.scheme;
        return (str == null || str.isEmpty()) ? false : true;
    }
}
