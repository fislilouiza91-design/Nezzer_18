package com.aliexpress.android.aeflash.config;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import java.util.ArrayList;
import kotlin.collections.r;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final d a = new d();

    @NotNull
    public static final ArrayList<String> b;

    static {
        ArrayList<String> arrayList = new ArrayList<>();
        b = arrayList;
        arrayList.addAll(r.g(new String[]{"Page under maintenance", "We are working hard to fix this problem. Please check back later.", "Webpage not available", "Whoops! There seems to be a problem connecting to the server. Try checking your internet connection and try again.", "Loading error, click to try again or press Back.", "Server or network error, please try again.", "网络错误，点击刷新重试！"}));
    }

    public final boolean a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "410129584")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("410129584", new Object[]{this, str})).booleanValue();
        }
        i.f(str, AEDetailRichTextBannerItem.TYPE_TEXT);
        if (str.length() == 0) {
            return false;
        }
        return b.contains(str);
    }
}
