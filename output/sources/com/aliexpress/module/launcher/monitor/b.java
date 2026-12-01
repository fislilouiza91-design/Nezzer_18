package com.aliexpress.module.launcher.monitor;

import android.os.Handler;
import android.os.Looper;
import com.aliexpress.common.util.TimeTracer;
import com.aliexpress.service.utils.x;
import java.util.HashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f32200b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final AtomicBoolean f32199a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final Handler f32201c = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final HashMap<String, String> f32202d = new HashMap<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final ConcurrentLinkedQueue<TimeTracer.TimeRecord> f32203e = new ConcurrentLinkedQueue<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final ConcurrentLinkedQueue<Pair<String, String>> f32204f = new ConcurrentLinkedQueue<>();

    public static void a(@Nullable TimeTracer.TimeRecord timeRecord) {
        if (!f32199a.get() && x.f(timeRecord.getMessage())) {
            f32203e.offer(timeRecord);
        }
    }
}
