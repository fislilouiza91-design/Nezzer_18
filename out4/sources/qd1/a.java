package qd1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;
import kotlin.g;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public int a = 1;
    public int b = 20;
    public int c;
    public int d;

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1054073654")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1054073654", new Object[]{this})).intValue();
        }
        if (this.c >= this.d) {
            return -1;
        }
        int i = this.a + this.b;
        this.a = i;
        return i;
    }

    public final void b(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        Integer numValueOf;
        Object obj;
        Integer numValueOf2;
        Object obj2;
        Integer numValueOf3;
        Object obj3;
        Integer numValueOf4;
        Object obj4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "159599401")) {
            iSurgeon.surgeon$dispatch("159599401", new Object[]{this, str, str2, str3, str4});
            return;
        }
        if (str2 != null) {
            try {
                numValueOf = Integer.valueOf(Integer.parseInt(str2));
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
        } else {
            numValueOf = null;
        }
        obj = Result.constructor-impl(numValueOf);
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        Integer num = (Integer) obj;
        this.b = num != null ? num.intValue() : 0;
        if (str != null) {
            try {
                numValueOf2 = Integer.valueOf(Integer.parseInt(str));
            } catch (Throwable th2) {
                obj2 = Result.constructor-impl(g.a(th2));
            }
        } else {
            numValueOf2 = null;
        }
        obj2 = Result.constructor-impl(numValueOf2);
        if (Result.isFailure-impl(obj2)) {
            obj2 = null;
        }
        if (str3 != null) {
            try {
                numValueOf3 = Integer.valueOf(Integer.parseInt(str3));
            } catch (Throwable th3) {
                obj3 = Result.constructor-impl(g.a(th3));
            }
        } else {
            numValueOf3 = null;
        }
        obj3 = Result.constructor-impl(numValueOf3);
        if (Result.isFailure-impl(obj3)) {
            obj3 = null;
        }
        Integer num2 = (Integer) obj3;
        this.c = num2 != null ? num2.intValue() : 0;
        if (str4 != null) {
            try {
                numValueOf4 = Integer.valueOf(Integer.parseInt(str4));
            } catch (Throwable th4) {
                obj4 = Result.constructor-impl(g.a(th4));
            }
        } else {
            numValueOf4 = null;
        }
        obj4 = Result.constructor-impl(numValueOf4);
        Integer num3 = (Integer) (Result.isFailure-impl(obj4) ? null : obj4);
        this.d = num3 != null ? num3.intValue() : 0;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "754514734")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("754514734", new Object[]{this})).booleanValue();
        }
        return this.c >= this.d;
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1813165850")) {
            iSurgeon.surgeon$dispatch("-1813165850", new Object[]{this});
        } else {
            this.a = 1;
        }
    }
}
