package gg0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.File;
import java.io.FileFilter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class e implements FileFilter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2033004605")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2033004605", new Object[]{this, file})).booleanValue();
        }
        return true;
    }
}
