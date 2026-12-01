package ym;

import com.alibaba.taffy.bus.EventStatus;
import com.alibaba.taffy.bus.exception.EventTransferException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f74586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Method f74587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Class<?> f74588c;

    public a(Object obj, Method method, Class<?> cls) {
        if (obj == null) {
            throw new IllegalArgumentException("target cannot be null.");
        }
        this.f74586a = obj;
        this.f74587b = method;
        this.f74588c = cls;
        method.setAccessible(true);
    }

    @Override // ym.b
    public final EventStatus U(xm.a aVar) {
        try {
            boolean zIsAssignableFrom = this.f74588c.isAssignableFrom(aVar.getClass());
            Object obj = this.f74586a;
            Method method = this.f74587b;
            Object objInvoke = !zIsAssignableFrom ? method.invoke(obj, aVar.a()) : method.invoke(obj, aVar);
            return objInvoke instanceof EventStatus ? (EventStatus) objInvoke : EventStatus.SUCCESS;
        } catch (IllegalAccessException e12) {
            throw new EventTransferException(e12);
        } catch (InvocationTargetException e13) {
            throw new EventTransferException(e13);
        }
    }
}
