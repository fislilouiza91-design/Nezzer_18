package com.facebook.internal;

import com.facebook.LoggingBehavior;
import com.huawei.hms.support.feature.result.CommonConstant;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d0 {

    @NotNull
    public static final a d = new a();

    @NotNull
    public static final HashMap<String, String> e = new HashMap<>();

    @NotNull
    public final LoggingBehavior a;

    @NotNull
    public final String b;

    @NotNull
    public StringBuilder c;

    public static final class a {
        @JvmStatic
        public static void a(@NotNull LoggingBehavior loggingBehavior, @NotNull String str, @NotNull String str2) {
            kotlin.jvm.internal.i.f(loggingBehavior, "behavior");
            kotlin.jvm.internal.i.f(str, "tag");
            kotlin.jvm.internal.i.f(str2, "string");
            c(loggingBehavior, str, str2);
        }

        @JvmStatic
        public static void b(@NotNull LoggingBehavior loggingBehavior, @NotNull String str, @NotNull String str2, @NotNull Object... objArr) {
            kotlin.jvm.internal.i.f(loggingBehavior, "behavior");
            kotlin.jvm.internal.i.f(str, "tag");
            com.facebook.p.i(loggingBehavior);
        }

        @JvmStatic
        public static void c(@NotNull LoggingBehavior loggingBehavior, @NotNull String str, @NotNull String str2) {
            kotlin.jvm.internal.i.f(loggingBehavior, "behavior");
            kotlin.jvm.internal.i.f(str, "tag");
            kotlin.jvm.internal.i.f(str2, "string");
            com.facebook.p.i(loggingBehavior);
        }

        @JvmStatic
        public final synchronized void d(@NotNull String str) {
            kotlin.jvm.internal.i.f(str, CommonConstant.KEY_ACCESS_TOKEN);
            com.facebook.p pVar = com.facebook.p.a;
            com.facebook.p.i(LoggingBehavior.INCLUDE_ACCESS_TOKENS);
            e(str);
        }

        @JvmStatic
        public final synchronized void e(@NotNull String str) {
            kotlin.jvm.internal.i.f(str, "original");
            d0.e.put(str, "ACCESS_TOKEN_REMOVED");
        }
    }

    public d0(@NotNull LoggingBehavior loggingBehavior) {
        kotlin.jvm.internal.i.f(loggingBehavior, "behavior");
        this.a = loggingBehavior;
        q0.f("Request", "tag");
        this.b = kotlin.jvm.internal.i.l("Request", "FacebookSDK.");
        this.c = new StringBuilder();
    }

    public final void a(@NotNull Object obj, @NotNull String str) {
        kotlin.jvm.internal.i.f(str, "key");
        kotlin.jvm.internal.i.f(obj, "value");
        b();
    }

    public final void b() {
        com.facebook.p pVar = com.facebook.p.a;
        com.facebook.p.i(this.a);
    }
}
