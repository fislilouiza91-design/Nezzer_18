package ca;

import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class i extends va0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final Object optimizeParseResponse(ec.f fVar) throws GdmBaseException {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1325146928") ? (JSONObject) iSurgeon.surgeon$dispatch("-1325146928", new Object[]{this, fVar}) : fVar.f13136k;
    }
}
