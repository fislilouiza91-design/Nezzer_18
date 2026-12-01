package com.lazada.msg.ui.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.core.BaseMsgRunnable;
import com.taobao.message.kit.core.Coordinator;
import com.taobao.message.opensdk.permission.UTUtils;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Deprecated
public final class n0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final ArrayList<c> a = new ArrayList<>();

    public class a extends BaseMsgRunnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ ArrayList a;

        public a(ArrayList arrayList) {
            this.a = arrayList;
        }

        public final void execute() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1916255910")) {
                iSurgeon.surgeon$dispatch("1916255910", new Object[]{this});
                return;
            }
            for (c cVar : this.a) {
                int i = cVar.b;
                HashMap map = cVar.d;
                String str = cVar.c;
                String str2 = cVar.a;
                if (i == 2101) {
                    UTUtils.clickEventTrack(str2, str, map);
                } else if (i == 2201) {
                    UTUtils.showEventTrack(str2, str, map);
                } else if (i == 19999) {
                    UTUtils.customEventTrack(str2, str, map);
                }
            }
        }
    }

    public static class b {
        public static final n0 a = new n0();
    }

    public static class c {
        public final String a;
        public final int b;
        public final String c;
        public final HashMap d;

        public c(String str, HashMap map, String str2, int i) {
            this.a = str;
            this.b = i;
            this.c = str2;
            this.d = map;
        }
    }

    public static n0 b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1778709835") ? (n0) iSurgeon.surgeon$dispatch("1778709835", new Object[0]) : b.a;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1902894079")) {
            iSurgeon.surgeon$dispatch("-1902894079", new Object[]{this});
        } else {
            this.a.clear();
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1533448484")) {
            iSurgeon.surgeon$dispatch("1533448484", new Object[]{this});
        } else {
            Coordinator.doBackGroundSerialTask(new a(new ArrayList(this.a)));
        }
    }
}
