package com.facebook;

import com.facebook.internal.FeatureManager;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class l implements FeatureManager.a {
    public static void a(ArrayList arrayList, String str, zm1.h hVar, int i, ArrayList arrayList2) {
        arrayList.add(str);
        arrayList2.add(hVar.b(i));
    }

    @Override // com.facebook.internal.FeatureManager.a
    public void b(boolean z) {
        if (z && d0.c()) {
            FeatureManager featureManager = FeatureManager.a;
            FeatureManager.a(new ah1.c(), FeatureManager.Feature.CrashReport);
            FeatureManager.a(new ah1.d(), FeatureManager.Feature.ErrorReport);
            FeatureManager.a(new ah1.e(), FeatureManager.Feature.AnrReport);
        }
    }
}
