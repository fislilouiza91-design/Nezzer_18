package o4;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.Constants;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f63741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f63742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f63743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public short f63744d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f63745e;

    public final void a(g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "776298045")) {
            iSurgeon.surgeon$dispatch("776298045", new Object[]{this, gVar});
        } else {
            if (gVar == null) {
                return;
            }
            if (this.f63742b == null) {
                this.f63742b = new ArrayList();
            }
            gVar.f63741a = this;
            this.f63742b.add(gVar);
        }
    }

    public Object b(@Nullable p4.c cVar, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1086652235") ? iSurgeon.surgeon$dispatch("-1086652235", new Object[]{this, cVar, aHERuntimeContext}) : this.f63745e;
    }

    public final short c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-583244932") ? ((Short) iSurgeon.surgeon$dispatch("-583244932", new Object[]{this})).shortValue() : this.f63744d;
    }

    public final void d(short s12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "10067962")) {
            iSurgeon.surgeon$dispatch("10067962", new Object[]{this, Short.valueOf(s12)});
        } else {
            this.f63744d = s12;
        }
    }

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1270353147")) {
            return (String) iSurgeon.surgeon$dispatch("1270353147", new Object[]{this});
        }
        String strA = androidx.core.util.c.a(new StringBuilder(), Constants.Symbol.COLON, TextUtils.isEmpty(this.f63745e) ? Long.valueOf(this.f63743c) : this.f63745e);
        ArrayList<g> arrayList = this.f63742b;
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
