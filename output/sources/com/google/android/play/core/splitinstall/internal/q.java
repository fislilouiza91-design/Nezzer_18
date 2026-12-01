package com.google.android.play.core.splitinstall.internal;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.PowerManager;
import anet.channel.util.ALog;
import java.io.File;
import java.lang.reflect.Method;
import java.util.concurrent.Future;
import kotlin.reflect.jvm.internal.y2;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class q implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile Boolean f46300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static long f46301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Future f46302c;

    public static boolean a() {
        try {
            Context contextD = anet.channel.g.d();
            if (contextD == null) {
                ALog.h("awcn.PowerSaveUtils", "Context is null, cannot check power save mode", null, new Object[0]);
                return false;
            }
            PowerManager powerManager = (PowerManager) contextD.getSystemService("power");
            if (powerManager != null) {
                return powerManager.isPowerSaveMode();
            }
            ALog.h("awcn.PowerSaveUtils", "Cannot get PowerManager service", null, new Object[0]);
            return false;
        } catch (Exception e12) {
            ALog.g("awcn.PowerSaveUtils", "Check power save mode failed", null, e12, new Object[0]);
            return false;
        }
    }

    public static final String c(Method method) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(method.getName());
        Class<?>[] parameterTypes = method.getParameterTypes();
        kotlin.jvm.internal.i.e(parameterTypes, "getParameterTypes(...)");
        sb2.append(kotlin.collections.o.t(parameterTypes, "", "(", ")", y2.f59698a, 24));
        Class<?> returnType = method.getReturnType();
        kotlin.jvm.internal.i.e(returnType, "getReturnType(...)");
        sb2.append(kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f.b(returnType));
        return sb2.toString();
    }

    public static int d() {
        Future future;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (f46300a != null && jCurrentTimeMillis - f46301b < 60000) {
            return f46300a.booleanValue() ? 1 : 0;
        }
        if (jCurrentTimeMillis - f46301b >= 60000 && ((future = f46302c) == null || future.isDone())) {
            f46302c = t3.b.f68827a.submit(new u3.l());
        }
        return (f46300a == null || !f46300a.booleanValue()) ? 0 : 1;
    }

    public static void e(Rect rect, RectF rectF, Rect rect2) {
        rect2.left = (int) ((rect.width() * rectF.left) + rect.left);
        rect2.top = (int) ((rect.height() * rectF.top) + rect.top);
        rect2.right = (int) ((rect.width() * rectF.right) + rect.left);
        rect2.bottom = (int) ((rect.height() * rectF.bottom) + rect.top);
    }

    public static void f(RectF rectF, RectF rectF2, RectF rectF3) {
        rectF3.left = (rectF.width() * rectF2.left) + rectF.left;
        rectF3.top = (rectF.height() * rectF2.top) + rectF.top;
        rectF3.right = (rectF.width() * rectF2.right) + rectF.left;
        rectF3.bottom = (rectF.height() * rectF2.bottom) + rectF.top;
    }

    @Override // com.google.android.play.core.splitinstall.internal.r
    public boolean b(Object obj, File file, File file2) {
        Class<?> cls = obj.getClass();
        try {
            return android.taobao.windvane.extra.uc.u.c((String) String.class.cast(i0.i(cls, "optimizedPathFor", File.class, File.class).invoke(null, file, file2)));
        } catch (Exception e12) {
            throw new zzbl(androidx.p004lifecycle.r0.a(cls, "Failed to invoke static method optimizedPathFor on type "), e12);
        }
    }
}
