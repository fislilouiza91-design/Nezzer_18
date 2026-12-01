package com.aliexpress.android.aesearch.recommend.common;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import tt.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final RecyclerView.ItemDecoration a(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1754695382") ? (RecyclerView.ItemDecoration) iSurgeon.surgeon$dispatch("-1754695382", new Object[]{context}) : new i(context).i(6.0f).d().f().e(true).b();
    }
}
