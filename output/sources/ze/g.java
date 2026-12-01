package ze;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g extends gf1.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public gf1.a f75325b;

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1762345453")) {
            iSurgeon.surgeon$dispatch("1762345453", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        gf1.a aVarBuild = InstrumentAPI.support(iSurgeon2, "-2142188465") ? (gf1.a) iSurgeon2.surgeon$dispatch("-2142188465", new Object[]{this}) : super.build();
        synchronized (this) {
            this.f75325b = aVarBuild;
        }
        try {
            Method declaredMethod = aVarBuild.getClass().getDeclaredMethod("getDiskCache", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(aVarBuild, new Object[0]);
            StringBuilder sb2 = new StringBuilder("backup preload success: ");
            sb2.append(objInvoke);
            String strValueOf = String.valueOf(sb2.toString() != null);
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "285219563")) {
                iSurgeon3.surgeon$dispatch("285219563", new Object[]{this, strValueOf});
            } else if (ph0.c.f65725i) {
                System.out.println("disk_opt_tag : " + strValueOf);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // gf1.d, gf1.a.InterfaceC0559a
    public final gf1.a build() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "781631180")) {
            return (gf1.a) iSurgeon.surgeon$dispatch("781631180", new Object[]{this});
        }
        if (this.f75325b == null) {
            synchronized (this) {
                try {
                    if (this.f75325b == null) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        this.f75325b = InstrumentAPI.support(iSurgeon2, "-2142188465") ? (gf1.a) iSurgeon2.surgeon$dispatch("-2142188465", new Object[]{this}) : super.build();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f75325b;
    }
}
