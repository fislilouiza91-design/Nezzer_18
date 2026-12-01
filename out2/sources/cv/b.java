package cv;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.error.SreErrorType;
import java.util.ArrayList;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final SreErrorType a;

    @NotNull
    public final ArrayList<a> b;
    public long c;

    public b(@NotNull SreErrorType sreErrorType) {
        i.f(sreErrorType, "errorType");
        this.a = sreErrorType;
        this.b = new ArrayList<>();
    }

    public final void a(@Nullable a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "321765744")) {
            ((Boolean) iSurgeon.surgeon$dispatch("321765744", new Object[]{this, aVar})).getClass();
            return;
        }
        if (e(aVar)) {
            if (aVar.d() <= 0) {
                aVar.h(com.aliexpress.android.aeflash.utils.i.a.d());
            }
            ArrayList<a> arrayList = this.b;
            this.c = arrayList.isEmpty() ? 0L : ((a) y.P(arrayList)).d() - aVar.d();
            if (aVar.b() == SreErrorType.CRASH && this.c > 50000) {
                arrayList.clear();
            }
            arrayList.add(aVar);
        }
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1921503996")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1921503996", new Object[]{this})).intValue();
        }
        return 0;
    }

    @NotNull
    public final ArrayList<a> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1893696370") ? (ArrayList) iSurgeon.surgeon$dispatch("-1893696370", new Object[]{this}) : this.b;
    }

    @NotNull
    public final SreErrorType d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1119862860") ? (SreErrorType) iSurgeon.surgeon$dispatch("-1119862860", new Object[]{this}) : this.a;
    }

    public final boolean e(@NotNull a aVar) {
        int iIntValue = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-696881657")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-696881657", new Object[]{this, aVar})).booleanValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-1088947792");
        ArrayList<a> arrayList = this.b;
        if (zSupport) {
            iIntValue = ((Integer) iSurgeon2.surgeon$dispatch("-1088947792", new Object[]{this})).intValue();
        } else {
            int size = arrayList.size();
            if (size >= 0) {
                iIntValue = size;
            }
        }
        if (iIntValue == 0) {
            return true;
        }
        return i.a(y.P(arrayList), aVar);
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-772549499")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-772549499", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.a == ((b) obj).a;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1728351684") ? ((Integer) iSurgeon.surgeon$dispatch("-1728351684", new Object[]{this})).intValue() : this.a.hashCode() * 31;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1362521784")) {
            return (String) iSurgeon.surgeon$dispatch("-1362521784", new Object[]{this});
        }
        return "ErrorInfo(errorType=" + this.a + ", errorCount=0)";
    }
}
