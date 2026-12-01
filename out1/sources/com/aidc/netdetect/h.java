package com.aidc.netdetect;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HashMap f6350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f6351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f6352c;

    public h(k kVar, HashMap map, ArrayList arrayList) {
        this.f6352c = kVar;
        this.f6350a = map;
        this.f6351b = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k kVar = this.f6352c;
        kVar.getClass();
        for (Map.Entry entry : this.f6350a.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            List list = (List) entry.getValue();
            if (iIntValue > 0 && list != null) {
                q.f6386a.scheduleAtFixedRate(new i(kVar, list, iIntValue), 0L, (list.size() * 5) + iIntValue, TimeUnit.SECONDS);
            }
        }
        q.f6386a.schedule(new j(kVar, this.f6351b, 0), 0L, TimeUnit.SECONDS);
    }
}
