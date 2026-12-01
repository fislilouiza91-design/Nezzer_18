package o4;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f14997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f14998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f14999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public short f15000d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f15001e;

    public final void a(g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "776298045")) {
            iSurgeon.surgeon$dispatch("776298045", new Object[]{this, gVar});
        } else {
            if (gVar == null) {
                return;
            }
            if (this.f14998b == null) {
                this.f14998b = new ArrayList();
            }
            gVar.f14997a = this;
            this.f14998b.add(gVar);
        }
    }

    public Object b(@Nullable p4.c cVar, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1086652235") ? iSurgeon.surgeon$dispatch("-1086652235", new Object[]{this, cVar, aHERuntimeContext}) : this.f15001e;
    }

    public final short c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-583244932") ? ((Short) iSurgeon.surgeon$dispatch("-583244932", new Object[]{this})).shortValue() : this.f15000d;
    }

    public final void d(short s10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "10067962")) {
            iSurgeon.surgeon$dispatch("10067962", new Object[]{this, Short.valueOf(s10)});
        } else {
            this.f15000d = s10;
        }
    }

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1270353147")) {
            return (String) iSurgeon.surgeon$dispatch("1270353147", new Object[]{this});
        }
        String strA = androidx.core.util.c.a(new StringBuilder(), ":", TextUtils.isEmpty(this.f15001e) ? Long.valueOf(this.f14999c) : this.f15001e);
        ArrayList<g> arrayList = this.f14998b;
        if (arrayList != null) {
            for (g gVar : arrayList) {
                StringBuilder sbA = m0.b.a(strA);
                sbA.append(gVar.toString());
                strA = sbA.toString();
            }
        }
        return strA;
    }
}
