package com.aliexpress.component.ahe.event;

import android.os.Bundle;
import com.ahe.android.annotation.EventHandler;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.service.nav.Nav;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@EventHandler(id = AHEAeDXDialogEventHandler.DX_EVENT_AEDXDIALOG)
public class AHEAeDXDialogEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_EVENT_AEDXDIALOG = 4994762596772361916L;

    private void showDialog(AHERuntimeContext aHERuntimeContext, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1458873903")) {
            iSurgeon.surgeon$dispatch("1458873903", new Object[]{this, aHERuntimeContext, jSONObject});
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString(AHEWrapperView.DATA, jSONObject.getString(AHEWrapperView.DATA));
        bundle.putString("version", jSONObject.getString("version"));
        bundle.putString(DialogData.ActionBtn.ACTION_URL, jSONObject.getString(DialogData.ActionBtn.ACTION_URL));
        bundle.putString("name", jSONObject.getString("name"));
        Nav.d(aHERuntimeContext.q()).C(bundle).z("https://m.aliexpress.com/dxdialog.htm");
    }

    public void handleEvent(p4.c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1967920794")) {
            iSurgeon.surgeon$dispatch("-1967920794", new Object[]{this, cVar, objArr, aHERuntimeContext});
            return;
        }
        if (objArr != null) {
            try {
                if (objArr.length <= 0 || (obj = objArr[0]) == null) {
                    return;
                }
                if (obj instanceof JSONObject) {
                    showDialog(aHERuntimeContext, (JSONObject) obj);
                } else if (obj instanceof String) {
                    showDialog(aHERuntimeContext, JSON.parseObject(String.valueOf(obj)));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void prepareBindEventWithArgs(Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1086939484")) {
            iSurgeon.surgeon$dispatch("1086939484", new Object[]{this, objArr, aHERuntimeContext});
        } else {
            super.prepareBindEventWithArgs(objArr, aHERuntimeContext);
        }
    }
}
