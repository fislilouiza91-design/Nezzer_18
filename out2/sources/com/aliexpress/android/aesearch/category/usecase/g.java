package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final g a = new g();

    @NotNull
    public final Map<String, String> a(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1754953867")) {
            return (Map) iSurgeon.surgeon$dispatch("-1754953867", new Object[]{this, str, str2, str3, str4});
        }
        kotlin.jvm.internal.i.f(str, "categoryRequest");
        LinkedHashMap linkedHashMapK = kotlin.collections.i0.k(new Pair[]{new Pair("appId", "35917"), new Pair("categoryRequest", str), new Pair("style", PhotoPickerActivity.PHOTO_PICKER_LIST), new Pair("osf", "category_navigate_newTab2"), new Pair("supportNJ", "true"), new Pair("isAENSearch", "true")});
        if (str3 != null && str3.length() != 0) {
            linkedHashMapK.put("themeTab", str3);
        } else if (str2 != null && str2.length() != 0) {
            linkedHashMapK.put("categoryTab", str2);
        }
        if (str.equals("newViewMore")) {
            linkedHashMapK.put("isFirstRequest", "true");
        }
        if (str4 != null && str4.length() != 0) {
            linkedHashMapK.put("userMemberSeq", str4);
        }
        return linkedHashMapK;
    }

    @NotNull
    public final String b(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1758427660")) {
            return (String) iSurgeon.surgeon$dispatch("1758427660", new Object[]{this, Boolean.valueOf(z)});
        }
        return z ? "newViewMore" : "categoryPageMain";
    }
}
