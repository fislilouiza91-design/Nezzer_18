package ca;

import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class a extends va0.a<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final Object parseResponse(String str) throws GdmBaseException {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "520958178") ? (String) iSurgeon.surgeon$dispatch("520958178", new Object[]{this, str}) : str;
    }
}
