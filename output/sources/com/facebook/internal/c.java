package com.facebook.internal;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public Uri f42558a;

    public c(@NotNull String str, @Nullable Bundle bundle) {
        Uri uriA;
        bundle = bundle == null ? new Bundle() : bundle;
        GamingAction[] gamingActionArrValuesCustom = GamingAction.valuesCustom();
        ArrayList arrayList = new ArrayList(gamingActionArrValuesCustom.length);
        for (GamingAction gamingAction : gamingActionArrValuesCustom) {
            arrayList.add(gamingAction.getRawValue());
        }
        if (arrayList.contains(str)) {
            p0 p0Var = p0.f42653a;
            int i12 = j0.f42606a;
            com.facebook.p pVar = com.facebook.p.f42882a;
            uriA = p0.a(bundle, String.format("%s", Arrays.copyOf(new Object[]{"fb.gg"}, 1)), kotlin.jvm.internal.i.l(str, "/dialog/"));
        } else {
            p0 p0Var2 = p0.f42653a;
            uriA = p0.a(bundle, j0.a(), com.facebook.p.e() + "/dialog/" + str);
        }
        this.f42558a = uriA;
    }
}
