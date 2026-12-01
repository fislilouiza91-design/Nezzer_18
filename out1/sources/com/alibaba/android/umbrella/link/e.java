package com.alibaba.android.umbrella.link;

import androidx.appcompat.widget.ActivityChooserView;
import com.alibaba.android.umbrella.link.export.UMDimKey;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.taobao.android.AliLogInterface;
import com.taobao.android.AliLogServiceFetcher;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e extends j.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f9252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f9253b;

    public e(h hVar, c cVar) {
        this.f9253b = hVar;
        this.f9252a = cVar;
    }

    @Override // com.alibaba.android.umbrella.link.j.a
    public final void a() {
        boolean zB;
        c cVar = this.f9252a;
        if (TLogger.f9231b == null) {
            synchronized (TLogger.class) {
                try {
                    if (TLogger.f9231b == null) {
                        TLogger.f9231b = AliLogServiceFetcher.getLogService();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        AliLogInterface aliLogInterface = TLogger.f9231b;
        if (aliLogInterface != null) {
            TLogger.LinkLogTLogDO linkLogTLogDO = new TLogger.LinkLogTLogDO();
            linkLogTLogDO.umb1 = cVar.f9237a;
            linkLogTLogDO.umb2 = cVar.f9238b;
            linkLogTLogDO.umb3 = cVar.f9239c;
            l lVar = cVar.f9240d;
            linkLogTLogDO.umb4 = lVar == null ? CodeInputView.EMPTY_TEXT : lVar.f9276a;
            linkLogTLogDO.umb5 = cVar.f9241e;
            linkLogTLogDO.umb6 = cVar.f9242f;
            linkLogTLogDO.umb7 = cVar.f9243g;
            linkLogTLogDO.umb8 = cVar.f9244h;
            linkLogTLogDO.umb9 = cVar.f9245i;
            linkLogTLogDO.umb10 = String.valueOf(cVar.f9246j);
            linkLogTLogDO.umb11 = String.valueOf(cVar.f9247k);
            linkLogTLogDO.umb12 = cVar.f9250n;
            d dVar = cVar.f9249m;
            linkLogTLogDO.umb20 = dVar == null ? CodeInputView.EMPTY_TEXT : dVar.f9251a;
            Map<UMDimKey, Object> map = cVar.f9248l;
            if (map != null) {
                linkLogTLogDO.umb21 = ci.d.b(map.get(UMDimKey.DIM_1));
                linkLogTLogDO.umb22 = ci.d.b(map.get(UMDimKey.DIM_2));
                linkLogTLogDO.umb23 = ci.d.b(map.get(UMDimKey.DIM_3));
                linkLogTLogDO.umb24 = ci.d.b(map.get(UMDimKey.DIM_4));
                linkLogTLogDO.umb25 = ci.d.b(map.get(UMDimKey.DIM_5));
                linkLogTLogDO.umb26 = ci.d.b(map.get(UMDimKey.DIM_6));
                linkLogTLogDO.umb27 = ci.d.b(map.get(UMDimKey.DIM_7));
                linkLogTLogDO.umb28 = ci.d.b(map.get(UMDimKey.DIM_8));
                linkLogTLogDO.umb29 = ci.d.b(map.get(UMDimKey.DIM_9));
                linkLogTLogDO.umb30 = ci.d.b(map.get(UMDimKey.DIM_10));
                linkLogTLogDO.umb31 = ci.d.b(map.get(UMDimKey.TAG_1));
                linkLogTLogDO.umb32 = ci.d.b(map.get(UMDimKey.TAG_2));
                linkLogTLogDO.umb33 = ci.d.b(map.get(UMDimKey.TAG_3));
                linkLogTLogDO.umb34 = ci.d.b(map.get(UMDimKey.TAG_4));
                linkLogTLogDO.umb35 = ci.d.b(map.get(UMDimKey.TAG_5));
            }
            String strB = ci.d.b(linkLogTLogDO);
            int iNextInt = TLogger.f9230a.nextInt(ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED);
            int length = strB.length();
            if (length < 20480) {
                TLogger.a(aliLogInterface, cVar, strB, iNextInt, "-1");
            } else {
                int i10 = 0;
                int i11 = 0;
                while (i10 < length) {
                    int i12 = i10 + 20480;
                    TLogger.a(aliLogInterface, cVar, strB.substring(i10, Math.min(i12, length)), iNextInt, String.valueOf(i11));
                    i11++;
                    i10 = i12;
                }
            }
        }
        c cVar2 = this.f9252a;
        String str = cVar2.f9237a;
        String str2 = cVar2.f9238b;
        String str3 = cVar2.f9243g;
        String str4 = cVar2.f9244h;
        tu1.f fVar = this.f9253b.f9270a;
        fVar.getClass();
        double dRandom = Math.random();
        if (!m.b(str2)) {
            str2 = "ANY";
        }
        if (m.b(str4)) {
            zB = fVar.b(dRandom, new String[]{b.b.a(str3, "_", str4, ag0.i.c("F_", str, "_", str2, "_")), android.taobao.windvane.extra.uc.i.b("F_", str, "_ANY_ANY_ANY"), "F_ANY_ANY_ANY_ANY"});
        } else {
            StringBuilder sbC = ag0.i.c("I_", str, "_", str2, "_");
            sbC.append(str3);
            zB = fVar.b(dRandom, new String[]{sbC.toString(), android.taobao.windvane.extra.uc.i.b("I_", str, "_ANY_ANY"), "I_ANY_ANY_ANY"});
        }
        if (zB) {
            return;
        }
        b<c> bVar = this.f9253b.f9272c;
        bVar.f9235a.put(Integer.valueOf(bVar.f9236b.getAndIncrement()), this.f9252a);
    }
}
