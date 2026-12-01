package com.alibaba.ability;

import android.os.Handler;
import android.os.Looper;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.m;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class MegaUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ l[] f6570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f6571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f6572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final MegaUtils f6573d;

    static {
        m mVar = kotlin.jvm.internal.l.a;
        f6570a = new l[]{mVar.property1(new PropertyReference1Impl(mVar.getOrCreateKotlinClass(MegaUtils.class), "sThreadPool", "getSThreadPool()Ljava/util/concurrent/ExecutorService;")), mVar.property1(new PropertyReference1Impl(mVar.getOrCreateKotlinClass(MegaUtils.class), "sHandler", "getSHandler()Landroid/os/Handler;"))};
        f6573d = new MegaUtils();
        f6571b = f.b(new kv1.a<ThreadPoolExecutor>() { // from class: com.alibaba.ability.MegaUtils$sThreadPool$2
            @NotNull
            public final ThreadPoolExecutor invoke() {
                return new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new s7.a());
            }
        });
        f6572c = f.b(new kv1.a<Handler>() { // from class: com.alibaba.ability.MegaUtils$sHandler$2
            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Handler m102invoke() {
                return new Handler(Looper.getMainLooper());
            }
        });
    }

    @JvmStatic
    @Nullable
    public static final String a(@NotNull String str, @Nullable String str2, @Nullable Map map) {
        Object obj;
        String string;
        return (map == null || (obj = map.get(str)) == null || (string = obj.toString()) == null) ? str2 : string;
    }
}
