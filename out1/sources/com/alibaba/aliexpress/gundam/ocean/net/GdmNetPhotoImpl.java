package com.alibaba.aliexpress.gundam.ocean.net;

import com.alibaba.aliexpress.gundam.netengine.NameValuePair;
import com.alibaba.aliexpress.gundam.ocean.c;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmRequestException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmServerStatusException;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import ec.f;
import ec.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import oc.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class GdmNetPhotoImpl implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // oc.b
    public final boolean a(GdmOceanNetScene gdmOceanNetScene) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1093582741")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1093582741", new Object[]{this, gdmOceanNetScene})).booleanValue();
        }
        return false;
    }

    @Override // oc.b
    public final Object b(GdmOceanNetScene gdmOceanNetScene) throws GdmBaseException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "595081596")) {
            return iSurgeon.surgeon$dispatch("595081596", new Object[]{this, gdmOceanNetScene});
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
        f fVarB = j.a().b(gdmOceanNetScene.getUrl(), arrayList, map, gdmOceanNetScene.getExtraHeaders());
        if (fVarB.c()) {
            return gdmOceanNetScene.parseResponse(fVarB.f13133h);
        }
        if (!fVarB.a() || fVarB.b()) {
            throw new GdmRequestException(fVarB.f13130e, fVarB.f13133h, gdmOceanNetScene.getUrl());
        }
        throw new GdmServerStatusException(fVarB.f13129d, fVarB.f13133h, gdmOceanNetScene.getUrl());
    }
}
