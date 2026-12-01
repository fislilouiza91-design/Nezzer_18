package ub0;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OrangeConfig;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i implements m4.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void a(@NonNull String[] strArr, @NonNull m4.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1354281335")) {
            iSurgeon.surgeon$dispatch("1354281335", new Object[]{this, strArr, cVar, Boolean.TRUE});
        } else {
            OrangeConfig.getInstance().registerListener(strArr, new h(cVar), true);
        }
    }

    public final String getConfig(@NonNull String str, @NonNull String str2, @Nullable String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "304535510") ? (String) iSurgeon.surgeon$dispatch("304535510", new Object[]{this, str, str2, str3}) : OrangeConfig.getInstance().getConfig(str, str2, str3);
    }
}
