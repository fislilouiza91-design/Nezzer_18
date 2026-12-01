package ov;

import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.safemode.startup.StartupContext;
import com.aliexpress.android.aeflash.utils.e;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Field f65162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Field f65163b;

    /* JADX INFO: renamed from: ov.a$a, reason: collision with other inner class name */
    public static class C0834a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f65164a = a.a();
    }

    static {
        e eVar = e.f17641a;
        try {
            Field declaredField = MessageQueue.class.getDeclaredField("mMessages");
            f65162a = declaredField;
            declaredField.setAccessible(true);
        } catch (Exception e12) {
            eVar.a("SafeMode", "on Reflect Messages Field", e12.getMessage());
        }
        try {
            Field declaredField2 = Message.class.getDeclaredField("next");
            f65163b = declaredField2;
            declaredField2.setAccessible(true);
        } catch (Exception e13) {
            eVar.a("SafeMode", "on Reflect Messages Next Field", e13.getMessage());
        }
    }

    public static a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-314492323")) {
            return (a) iSurgeon.surgeon$dispatch("-314492323", new Object[0]);
        }
        return Build.VERSION.SDK_INT < 28 ? new c() : new b();
    }

    public static StartupContext c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-347216547")) {
            return (StartupContext) iSurgeon.surgeon$dispatch("-347216547", new Object[0]);
        }
        try {
            for (Message message = (Message) f65162a.get(Looper.myQueue()); message != null; message = (Message) f65163b.get(message)) {
                StartupContext startupContextB = C0834a.f65164a.b(message);
                if (startupContextB != null) {
                    return startupContextB;
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static StartupContext d(Message message) {
        StartupContext startupContextB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1845909290")) {
            return (StartupContext) iSurgeon.surgeon$dispatch("1845909290", new Object[]{message});
        }
        if (message != null) {
            try {
                startupContextB = C0834a.f65164a.b(message);
            } catch (Exception unused) {
                startupContextB = null;
            }
        } else {
            startupContextB = null;
        }
        return startupContextB != null ? startupContextB : c();
    }

    public StartupContext b(Message message) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1686528601")) {
            return (StartupContext) iSurgeon.surgeon$dispatch("-1686528601", new Object[]{this, message});
        }
        int i12 = message.what;
        if (i12 != 121 && i12 != 114 && i12 != 115 && i12 != 113) {
            return null;
        }
        try {
            return new StartupContext(message.obj.toString());
        } catch (Throwable unused) {
            return null;
        }
    }
}
