package iv;

import android.app.Application;
import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.AESreFlash;
import com.aliexpress.android.aeflash.error.ErrorLevel;
import com.aliexpress.android.aeflash.monitor.page.PageType;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements jv.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final c a = new c();

    @NotNull
    public static final HashSet<zu.a> b = new HashSet<>(4);

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[PageType.values().length];
            iArr[PageType.WEEX.ordinal()] = 1;
            iArr[PageType.NATIVE.ordinal()] = 2;
            a = iArr;
            int[] iArr2 = new int[ErrorLevel.values().length];
            iArr2[ErrorLevel.P1.ordinal()] = 1;
            iArr2[ErrorLevel.P2.ordinal()] = 2;
            iArr2[ErrorLevel.P3.ordinal()] = 3;
            iArr2[ErrorLevel.P4.ordinal()] = 4;
            b = iArr2;
        }
    }

    @Override // jv.a
    public final void a(@NotNull cv.b bVar, @NotNull ErrorLevel errorLevel) {
        Context applicationContext;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "216169091")) {
            iSurgeon.surgeon$dispatch("216169091", new Object[]{this, bVar, errorLevel});
            return;
        }
        i.f(errorLevel, "errorLevel");
        int i = a.b[errorLevel.ordinal()];
        if (i == 1) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "2082432392")) {
                iSurgeon2.surgeon$dispatch("2082432392", new Object[]{this, bVar});
                return;
            }
            Application applicationD = AESreFlash.f.a().d();
            applicationContext = applicationD != null ? applicationD.getApplicationContext() : null;
            if (applicationContext == null) {
                return;
            }
            zu.b.a.a(applicationContext);
            return;
        }
        if (i == 2) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1443364889")) {
                iSurgeon3.surgeon$dispatch("-1443364889", new Object[]{this, bVar});
                return;
            }
            Application applicationD2 = AESreFlash.f.a().d();
            applicationContext = applicationD2 != null ? applicationD2.getApplicationContext() : null;
            if (applicationContext == null) {
                return;
            }
            Iterator<zu.a> it = b.iterator();
            while (it.hasNext()) {
                it.next().a(applicationContext);
            }
            return;
        }
        if (i != 3) {
            return;
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-674194874")) {
            iSurgeon4.surgeon$dispatch("-674194874", new Object[]{this, bVar});
            return;
        }
        cv.a aVar = (cv.a) y.Q(bVar.c());
        if (aVar == null) {
            return;
        }
        PageType pageTypeC = aVar.c();
        if ((pageTypeC == null ? -1 : a.a[pageTypeC.ordinal()]) != 1) {
            return;
        }
        Application applicationD3 = AESreFlash.f.a().d();
        applicationContext = applicationD3 != null ? applicationD3.getApplicationContext() : null;
        if (applicationContext != null) {
            zu.c.a.a(applicationContext);
        }
    }

    @NotNull
    public final HashSet<zu.a> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1385449784") ? (HashSet) iSurgeon.surgeon$dispatch("1385449784", new Object[]{this}) : b;
    }
}
