package com.aliexpress.common.channel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class u {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final ArrayList a;

    static {
        ArrayList arrayList = new ArrayList();
        a = arrayList;
        arrayList.add(new o());
        arrayList.add(new a0());
        arrayList.add(new p());
        arrayList.add(new r());
        n nVar = new n();
        nVar.a = InitSecurityBridge.BLANK_STRING;
        arrayList.add(nVar);
        arrayList.add(new y());
        arrayList.add(new z());
        arrayList.add(new b0());
    }

    public static void a(String str) throws ChannelNotValidException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "102412071")) {
            iSurgeon.surgeon$dispatch("102412071", new Object[]{str});
            return;
        }
        Iterator it = a.iterator();
        while (it.hasNext()) {
            if (str.equals(((s) it.next()).d())) {
                d.e("PreInstalledConfig", "valid preinstalled channel", new Object[0]);
                return;
            }
        }
        d.e("PreInstalledConfig", "Invalid preinstalled channel", new Object[0]);
        throw new ChannelNotValidException("Invalid preinstalled channel");
    }

    public static final List<s> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-835240616") ? (List) iSurgeon.surgeon$dispatch("-835240616", new Object[0]) : a;
    }
}
