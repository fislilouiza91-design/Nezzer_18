package com.facebook;

import java.io.IOException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class r implements GraphRequest.d {
    public final /* synthetic */ ArrayList<String> a;

    public r(ArrayList<String> arrayList) {
        this.a = arrayList;
    }

    @Override // com.facebook.GraphRequest.d
    public final void a(@NotNull String str, @NotNull String str2) throws IOException {
        kotlin.jvm.internal.i.f(str2, "value");
        this.a.add(String.format(Locale.US, "%s=%s", Arrays.copyOf(new Object[]{str, URLEncoder.encode(str2, "UTF-8")}, 2)));
    }
}
