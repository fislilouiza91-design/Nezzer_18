package uo1;

import android.annotation.SuppressLint;
import androidx.annotation.Nullable;
import androidx.lifecycle.f0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SuppressLint({"RestrictedApi"})
public final class c<K, V> extends g1.b<K, V> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final Object e(f0 f0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1923607245")) {
            return iSurgeon.surgeon$dispatch("-1923607245", new Object[]{this, f0Var});
        }
        g1.b.c cVarA = a(f0Var);
        if (cVarA != null) {
            return cVarA.b;
        }
        return null;
    }
}
