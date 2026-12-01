package qd1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;
import kotlin.g;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f66394a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f66395b = 20;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f66396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f66397d;

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1054073654")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1054073654", new Object[]{this})).intValue();
        }
        if (this.f66396c >= this.f66397d) {
            return -1;
        }
        int i12 = this.f66394a + this.f66395b;
        this.f66394a = i12;
        return i12;
    }

    public final void b(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        Integer numValueOf;
        Object objM197constructorimpl;
        Integer numValueOf2;
        Object objM197constructorimpl2;
        Integer numValueOf3;
        Object objM197constructorimpl3;
        Integer numValueOf4;
        Object objM197constructorimpl4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "159599401")) {
            iSurgeon.surgeon$dispatch("159599401", new Object[]{this, str, str2, str3, str4});
            return;
        }
        if (str2 != null) {
            try {
                numValueOf = Integer.valueOf(Integer.parseInt(str2));
            } catch (Throwable th2) {
                objM197constructorimpl = Result.m197constructorimpl(g.a(th2));
            }
        } else {
            numValueOf = null;
        }
        objM197constructorimpl = Result.m197constructorimpl(numValueOf);
        if (Result.m203isFailureimpl(objM197constructorimpl)) {
            objM197constructorimpl = null;
        }
        Integer num = (Integer) objM197constructorimpl;
        this.f66395b = num != null ? num.intValue() : 0;
        if (str != null) {
            try {
                numValueOf2 = Integer.valueOf(Integer.parseInt(str));
            } catch (Throwable th3) {
                objM197constructorimpl2 = Result.m197constructorimpl(g.a(th3));
            }
        } else {
            numValueOf2 = null;
        }
        objM197constructorimpl2 = Result.m197constructorimpl(numValueOf2);
        if (Result.m203isFailureimpl(objM197constructorimpl2)) {
            objM197constructorimpl2 = null;
        }
        if (str3 != null) {
            try {
                numValueOf3 = Integer.valueOf(Integer.parseInt(str3));
            } catch (Throwable th4) {
                objM197constructorimpl3 = Result.m197constructorimpl(g.a(th4));
            }
        } else {
            numValueOf3 = null;
        }
        objM197constructorimpl3 = Result.m197constructorimpl(numValueOf3);
        if (Result.m203isFailureimpl(objM197constructorimpl3)) {
            objM197constructorimpl3 = null;
        }
        Integer num2 = (Integer) objM197constructorimpl3;
        this.f66396c = num2 != null ? num2.intValue() : 0;
        if (str4 != null) {
            try {
                numValueOf4 = Integer.valueOf(Integer.parseInt(str4));
            } catch (Throwable th5) {
                objM197constructorimpl4 = Result.m197constructorimpl(g.a(th5));
            }
        } else {
            numValueOf4 = null;
        }
        objM197constructorimpl4 = Result.m197constructorimpl(numValueOf4);
        Integer num3 = (Integer) (Result.m203isFailureimpl(objM197constructorimpl4) ? null : objM197constructorimpl4);
        this.f66397d = num3 != null ? num3.intValue() : 0;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "754514734")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("754514734", new Object[]{this})).booleanValue();
        }
        return this.f66396c >= this.f66397d;
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1813165850")) {
            iSurgeon.surgeon$dispatch("-1813165850", new Object[]{this});
        } else {
            this.f66394a = 1;
        }
    }
}
