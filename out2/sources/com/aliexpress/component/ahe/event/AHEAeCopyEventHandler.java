package com.aliexpress.component.ahe.event;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.text.TextUtils;
import android.widget.Toast;
import com.ahe.android.annotation.EventHandler;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@EventHandler(id = AHEAeCopyEventHandler.DX_EVENT_AHE_COPY)
public class AHEAeCopyEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DX_EVENT_AHE_COPY = 8836415528718375L;

    public static void aheHandleEvent(p4.c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        Object obj;
        Object obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1271386327")) {
            iSurgeon.surgeon$dispatch("1271386327", new Object[]{cVar, objArr, aHERuntimeContext});
            return;
        }
        Context contextQ = aHERuntimeContext.q();
        if (contextQ == null || objArr == null || objArr.length <= 0) {
            return;
        }
        try {
            ((ClipboardManager) contextQ.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Text", String.valueOf(objArr[0])));
            if (objArr.length < 2 || (obj2 = objArr[1]) == null || TextUtils.isEmpty(String.valueOf(obj2))) {
                return;
            }
            Toast.makeText(contextQ, String.valueOf(objArr[1]), 1).show();
        } catch (Exception e) {
            e.printStackTrace();
            if (objArr.length < 3 || (obj = objArr[2]) == null || TextUtils.isEmpty(String.valueOf(obj))) {
                return;
            }
            Toast.makeText(contextQ, String.valueOf(objArr[2]), 1).show();
        }
    }

    public void handleEvent(p4.c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1559743917")) {
            iSurgeon.surgeon$dispatch("1559743917", new Object[]{this, cVar, objArr, aHERuntimeContext});
        } else {
            aheHandleEvent(cVar, objArr, aHERuntimeContext);
        }
    }
}
