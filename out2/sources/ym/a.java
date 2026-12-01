package ym;

import com.alibaba.taffy.bus.EventStatus;
import com.alibaba.taffy.bus.exception.EventTransferException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements b {
    public final Object a;
    public final Method b;
    public final Class<?> c;

    public a(Object obj, Method method, Class<?> cls) {
        if (obj == null) {
            throw new IllegalArgumentException("target cannot be null.");
        }
        this.a = obj;
        this.b = method;
        this.c = cls;
        method.setAccessible(true);
    }

    @Override // ym.b
    public final EventStatus U(xm.a aVar) {
        try {
            boolean zIsAssignableFrom = this.c.isAssignableFrom(aVar.getClass());
            Object obj = this.a;
            Method method = this.b;
            Object objInvoke = !zIsAssignableFrom ? method.invoke(obj, aVar.a()) : method.invoke(obj, aVar);
            return objInvoke instanceof EventStatus ? (EventStatus) objInvoke : EventStatus.SUCCESS;
        } catch (IllegalAccessException e) {
            throw new EventTransferException(e);
        } catch (InvocationTargetException e2) {
            throw new EventTransferException(e2);
        }
    }
}
