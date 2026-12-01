package com.aliexpress.android.aeflash.config;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import kotlin.collections.r;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final d f17373a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final ArrayList<String> f17374b;

    static {
        ArrayList<String> arrayList = new ArrayList<>();
        f17374b = arrayList;
        arrayList.addAll(r.g("Page under maintenance", "We are working hard to fix this problem. Please check back later.", "Webpage not available", "Whoops! There seems to be a problem connecting to the server. Try checking your internet connection and try again.", "Loading error, click to try again or press Back.", "Server or network error, please try again.", "网络错误，点击刷新重试！"));
    }

    public final boolean a(@NotNull String text) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "410129584")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("410129584", new Object[]{this, text})).booleanValue();
        }
        i.f(text, "text");
        if (text.length() == 0) {
            return false;
        }
        return f17374b.contains(text);
    }
}
