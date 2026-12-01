package com.google.android.play.core.splitinstall.internal;

import android.content.Context;
import com.taobao.ju.track.param.BaseParamBuilder;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f46283a;

    public j0(Context context) {
        this.f46283a = context;
    }

    public static String a(Locale locale) {
        return String.valueOf(locale.getLanguage()).concat(locale.getCountry().isEmpty() ? "" : BaseParamBuilder.DIVIDER.concat(String.valueOf(locale.getCountry())));
    }
}
