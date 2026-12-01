package com.aliexpress.common.util;

import android.os.Environment;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static File a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2038853794")) {
            return (File) iSurgeon.surgeon$dispatch("-2038853794", new Object[]{"Aliexpress"});
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Environment.getExternalStorageDirectory());
        String str = File.separator;
        sb2.append(str);
        return new File(b.b.a(Environment.DIRECTORY_DCIM, str, "Aliexpress", sb2));
    }
}
