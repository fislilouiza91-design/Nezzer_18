package com.alibaba.aliexpress.gundam.ocean.net;

import com.alibaba.aliexpress.gundam.netengine.NameValuePair;
import com.alibaba.aliexpress.gundam.ocean.c;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import ec.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import oc.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class GdmNetOriginResponsePhotoImpl implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // oc.b
    public final boolean a(GdmOceanNetScene gdmOceanNetScene) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-874733636")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-874733636", new Object[]{this, gdmOceanNetScene})).booleanValue();
        }
        return false;
    }

    @Override // oc.b
    public final Object b(GdmOceanNetScene gdmOceanNetScene) throws GdmBaseException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-987409181")) {
            return iSurgeon.surgeon$dispatch("-987409181", new Object[]{this, gdmOceanNetScene});
        }
        ArrayList arrayList = new ArrayList();
        HashMap map = (HashMap) gdmOceanNetScene.rr.f7836a.c();
        if (gdmOceanNetScene.rr.f7836a.d() != null && gdmOceanNetScene.rr.f7836a.d().size() > 0) {
            for (Map.Entry<String, String> entry : gdmOceanNetScene.rr.f7836a.d().entrySet()) {
                if (entry.getValue() != null) {
                    arrayList.add(new NameValuePair(entry.getKey(), entry.getValue()));
                }
            }
        }
        arrayList.add(new NameValuePair("_aop_nonce", c.a()));
        return j.a().b(gdmOceanNetScene.getUrl(), arrayList, map, gdmOceanNetScene.getExtraHeaders());
    }
}
