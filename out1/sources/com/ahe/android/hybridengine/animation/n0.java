package com.ahe.android.hybridengine.animation;

import android.animation.TimeInterpolator;
import android.text.TextUtils;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f5003a = new a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static Float a(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1176096781")) {
                return (Float) iSurgeon.surgeon$dispatch("1176096781", new Object[]{str});
            }
            kotlin.jvm.internal.i.e(str, "raw");
            return Float.valueOf(Float.parseFloat(str));
        }

        @Nullable
        public final TimeInterpolator b(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "206668282")) {
                return (TimeInterpolator) iSurgeon.surgeon$dispatch("206668282", new Object[]{this, str});
            }
            if ("linear".equalsIgnoreCase(str)) {
                return new LinearInterpolator();
            }
            if ("easeIn".equalsIgnoreCase(str)) {
                return new AccelerateInterpolator();
            }
            if ("easeOut".equalsIgnoreCase(str)) {
                return new DecelerateInterpolator();
            }
            if ("easeInOut".equalsIgnoreCase(str)) {
                return new AccelerateDecelerateInterpolator();
            }
            if ("ease".equalsIgnoreCase(str)) {
                return w1.a.b(0.25f, 0.1f, 0.25f, 1.0f);
            }
            if (str == null) {
                return null;
            }
            try {
                List listC = new u0(str, new t0()).c();
                kotlin.jvm.internal.i.e(listC, "parser.parse(\"cubicBezier\")");
                if (listC.size() == 4) {
                    return w1.a.b(((Number) listC.get(0)).floatValue(), ((Number) listC.get(1)).floatValue(), ((Number) listC.get(2)).floatValue(), ((Number) listC.get(3)).floatValue());
                }
                return null;
            } catch (RuntimeException unused) {
                return null;
            }
        }

        public final int c(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "839734665")) {
                return ((Integer) iSurgeon.surgeon$dispatch("839734665", new Object[]{this, Integer.valueOf(i10)})).intValue();
            }
            if (i10 < 0) {
                return -1;
            }
            if (i10 > 1) {
                return i10 - 1;
            }
            return 0;
        }

        public final int d(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "778500104")) {
                return ((Integer) iSurgeon.surgeon$dispatch("778500104", new Object[]{this, str})).intValue();
            }
            if (!TextUtils.isEmpty(str)) {
                kotlin.jvm.internal.i.c(str);
                String lowerCase = str.toLowerCase();
                kotlin.jvm.internal.i.e(lowerCase, "(this as java.lang.String).toLowerCase()");
                if ("reverse".equals(lowerCase)) {
                    return 2;
                }
            }
            return 1;
        }
    }
}
