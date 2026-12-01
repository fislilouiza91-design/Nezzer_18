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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<c> f48222a = new ArrayList<>();

    public class a extends BaseMsgRunnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ArrayList f48223a;

        public a(ArrayList arrayList) {
            this.f48223a = arrayList;
        }

        @Override // com.taobao.message.kit.core.BaseMsgRunnable
        public final void execute() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1916255910")) {
                iSurgeon.surgeon$dispatch("1916255910", new Object[]{this});
                return;
            }
            for (c cVar : this.f48223a) {
                int i12 = cVar.f48226b;
                HashMap map = cVar.f48228d;
                String str = cVar.f48227c;
                String str2 = cVar.f48225a;
                if (i12 == 2101) {
                    UTUtils.clickEventTrack(str2, str, map);
                } else if (i12 == 2201) {
                    UTUtils.showEventTrack(str2, str, map);
                } else if (i12 == 19999) {
                    UTUtils.customEventTrack(str2, str, map);
                }
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final n0 f48224a = new n0();
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f48225a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f48226b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f48227c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final HashMap f48228d;

        public c(String str, HashMap map, String str2, int i12) {
            this.f48225a = str;
            this.f48226b = i12;
            this.f48227c = str2;
            this.f48228d = map;
        }
    }

    public static n0 b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1778709835") ? (n0) iSurgeon.surgeon$dispatch("1778709835", new Object[0]) : b.f48224a;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1902894079")) {
            iSurgeon.surgeon$dispatch("-1902894079", new Object[]{this});
        } else {
            this.f48222a.clear();
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1533448484")) {
            iSurgeon.surgeon$dispatch("1533448484", new Object[]{this});
        } else {
            Coordinator.doBackGroundSerialTask(new a(new ArrayList(this.f48222a)));
        }
    }
}
