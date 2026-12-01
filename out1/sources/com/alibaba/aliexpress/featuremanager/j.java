package com.alibaba.aliexpress.featuremanager;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final List<String> f7657a = kotlin.collections.r.g(new String[]{"remoteFeedback", "remoteAIQa", "ugc", "aiFoundation", "push", "widget"});

    public static ArrayList a() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String strG = tg0.e.q().g();
        if (kotlin.jvm.internal.i.a(strG, "KR")) {
            arrayList2.add("koreaOnly");
        } else if (kotlin.jvm.internal.i.a(strG, "JP")) {
            arrayList2.add("japanOnly");
        } else if (kotlin.jvm.internal.i.a(strG, "GB") || kotlin.jvm.internal.i.a(strG, "UK")) {
            arrayList2.add("oidcOnly");
        }
        arrayList.addAll(arrayList2);
        arrayList.addAll(f7657a);
        return arrayList;
    }

    public static ArrayList b(Set set) {
        ArrayList arrayList = new ArrayList();
        if (set == null || set.isEmpty()) {
            arrayList.addAll(a());
            return arrayList;
        }
        for (String str : a()) {
            if (!set.contains(str)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }
}
