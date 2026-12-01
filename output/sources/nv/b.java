package nv;

import android.content.Intent;
import android.os.IBinder;
import android.os.Message;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // nv.e
    public final void a(Message message) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "5135065")) {
            iSurgeon.surgeon$dispatch("5135065", new Object[]{this, message});
            return;
        }
        try {
            Object obj = message.obj;
            Field declaredField = obj.getClass().getDeclaredField("token");
            declaredField.setAccessible(true);
            e((IBinder) declaredField.get(obj));
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    @Override // nv.e
    public final void b(Message message) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2000922399")) {
            iSurgeon.surgeon$dispatch("2000922399", new Object[]{this, message});
        } else {
            f(message);
        }
    }

    @Override // nv.e
    public final void c(Message message) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1377104784")) {
            iSurgeon.surgeon$dispatch("-1377104784", new Object[]{this, message});
        } else {
            f(message);
        }
    }

    @Override // nv.e
    public final void d(Message message) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1809629846")) {
            iSurgeon.surgeon$dispatch("-1809629846", new Object[]{this, message});
        } else {
            f(message);
        }
    }

    public final void e(IBinder iBinder) throws Exception {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1437554833")) {
            iSurgeon.surgeon$dispatch("-1437554833", new Object[]{this, iBinder});
            return;
        }
        Object objInvoke = Class.forName("android.app.ActivityManagerNative").getDeclaredMethod("getDefault", new Class[0]).invoke(null, new Object[0]);
        Class<?> cls = objInvoke.getClass();
        Class<?> cls2 = Integer.TYPE;
        cls.getDeclaredMethod("finishActivity", IBinder.class, cls2, Intent.class, cls2).invoke(objInvoke, iBinder, 0, null, 0);
    }

    public final void f(Message message) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1482454058")) {
            iSurgeon.surgeon$dispatch("1482454058", new Object[]{this, message});
            return;
        }
        try {
            Object obj = message.obj;
            Field declaredField = obj.getClass().getDeclaredField(UTDataCollectorNodeColumn.ARG1);
            declaredField.setAccessible(true);
            e((IBinder) declaredField.get(obj));
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
