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
    public static volatile Boolean a;
    public static long b;
    public static Future c;

    public static boolean a() {
        try {
            Context contextD = anet.channel.g.d();
            if (contextD == null) {
                ALog.h("awcn.PowerSaveUtils", "Context is null, cannot check power save mode", (String) null, new Object[0]);
                return false;
            }
            PowerManager powerManager = (PowerManager) contextD.getSystemService("power");
            if (powerManager != null) {
                return powerManager.isPowerSaveMode();
            }
            ALog.h("awcn.PowerSaveUtils", "Cannot get PowerManager service", (String) null, new Object[0]);
            return false;
        } catch (Exception e) {
            ALog.g("awcn.PowerSaveUtils", "Check power save mode failed", (String) null, e, new Object[0]);
            return false;
        }
    }

    public static final String c(Method method) {
        StringBuilder sb = new StringBuilder();
        sb.append(method.getName());
        Class<?>[] parameterTypes = method.getParameterTypes();
        kotlin.jvm.internal.i.e(parameterTypes, "getParameterTypes(...)");
        sb.append(kotlin.collections.o.t(parameterTypes, "", "(", ")", y2.a, 24));
        Class<?> returnType = method.getReturnType();
        kotlin.jvm.internal.i.e(returnType, "getReturnType(...)");
        sb.append(kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f.b(returnType));
        return sb.toString();
    }

    public static int d() {
        Future future;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (a != null && jCurrentTimeMillis - b < 60000) {
            return a.booleanValue() ? 1 : 0;
        }
        if (jCurrentTimeMillis - b >= 60000 && ((future = c) == null || future.isDone())) {
            c = t3.b.a.submit(new u3.l());
        }
        return (a == null || !a.booleanValue()) ? 0 : 1;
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
        } catch (Exception e) {
            throw new zzbl(androidx.lifecycle.r0.a(cls, "Failed to invoke static method optimizedPathFor on type "), e);
        }
    }
}
