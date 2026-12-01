package com.taobao.message.platform.init;

import android.taobao.windvane.jsbridge.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.accs.base.AccsDataListener;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.message.kit.network.ConnectionAdapterManager;
import com.taobao.message.orm_common.constant.tree.NodeModelKey;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class IMAccsDataListener implements AccsDataListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public void onAntiBrush(boolean z, TaoBaseService.ExtraInfo extraInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1101164795")) {
            iSurgeon.surgeon$dispatch("1101164795", new Object[]{this, Boolean.valueOf(z), extraInfo});
        }
    }

    public void onBind(String str, int i, TaoBaseService.ExtraInfo extraInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2075237073")) {
            iSurgeon.surgeon$dispatch("-2075237073", new Object[]{this, str, Integer.valueOf(i), extraInfo});
        }
    }

    public void onConnected(TaoBaseService.ConnectInfo connectInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-159752950")) {
            iSurgeon.surgeon$dispatch("-159752950", new Object[]{this, connectInfo});
        }
    }

    public void onData(String str, String str2, String str3, byte[] bArr, TaoBaseService.ExtraInfo extraInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "827825890")) {
            iSurgeon.surgeon$dispatch("827825890", new Object[]{this, str, str2, str3, bArr, extraInfo});
            return;
        }
        HashMap mapA = c.a("serviceId", str, "userId", str2);
        mapA.put(NodeModelKey.DATA_ID, str3);
        mapA.put("data", bArr);
        mapA.put("extraInfo", extraInfo);
        ConnectionAdapterManager.instance().getConnection(2).onReceive(str, mapA);
    }

    public void onDisconnected(TaoBaseService.ConnectInfo connectInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-134174626")) {
            iSurgeon.surgeon$dispatch("-134174626", new Object[]{this, connectInfo});
        }
    }

    public void onResponse(String str, String str2, int i, byte[] bArr, TaoBaseService.ExtraInfo extraInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "605397006")) {
            iSurgeon.surgeon$dispatch("605397006", new Object[]{this, str, str2, Integer.valueOf(i), bArr, extraInfo});
        }
    }

    public void onSendData(String str, String str2, int i, TaoBaseService.ExtraInfo extraInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1560930948")) {
            iSurgeon.surgeon$dispatch("1560930948", new Object[]{this, str, str2, Integer.valueOf(i), extraInfo});
        }
    }

    public void onUnbind(String str, int i, TaoBaseService.ExtraInfo extraInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "439600886")) {
            iSurgeon.surgeon$dispatch("439600886", new Object[]{this, str, Integer.valueOf(i), extraInfo});
        }
    }
}
