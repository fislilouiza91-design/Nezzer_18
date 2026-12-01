package ye;

import androidx.annotation.Nullable;
import androidx.core.util.Pair;
import com.alibaba.aliexpress.painter.util.g;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.bumptech.glide.ae.model.LogModel;
import java.util.List;
import java.util.Objects;
import sh0.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d extends LogModel implements bf1.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ef.b f17310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List<Pair<String, String>> f17311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f17313d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f17314e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f17315f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f17316g;

    public d(String str) {
        ef.b bVar = new ef.b();
        this.f17310a = bVar;
        this.f17316g = 0;
        bVar.f13188n = str;
        bVar.f13175a = System.currentTimeMillis();
        bVar.f13190p = true;
        bVar.f13191q = true;
        bVar.f13192r = true;
        bVar.f13182h = j.c;
        bVar.f13183i = j.b;
        bVar.f13184j = true;
        this.f17314e = str;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1954885570")) {
            iSurgeon.surgeon$dispatch("1954885570", new Object[]{this, Boolean.TRUE});
        } else {
            this.f17310a.B = true;
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1761291899")) {
            iSurgeon.surgeon$dispatch("-1761291899", new Object[]{this});
        } else {
            this.f17310a.f13177c = System.currentTimeMillis();
        }
    }

    @Nullable
    public final int[] c() {
        int i10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-235327653")) {
            return (int[]) iSurgeon.surgeon$dispatch("-235327653", new Object[]{this});
        }
        int[] iArr = this.f17313d;
        if (iArr == null || (i10 = this.f17312c) == 0 || i10 == iArr[0]) {
            return null;
        }
        return iArr;
    }

    public final bf1.a d(int i10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2074131986")) {
            return (bf1.a) iSurgeon.surgeon$dispatch("-2074131986", new Object[]{this, str, Integer.valueOf(i10)});
        }
        this.f17314e = str;
        return this;
    }

    @Nullable
    public final String e(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1612900306")) {
            return (String) iSurgeon.surgeon$dispatch("-1612900306", new Object[]{this, Integer.valueOf(i10)});
        }
        int i11 = this.f17312c;
        if (i10 == i11) {
            return null;
        }
        if (i10 < i11 && this.f17316g == 1) {
            return this.f17314e.replace(this.f17312c + "x" + this.f17312c, i10 + "x" + i10);
        }
        if (i10 <= i11) {
            return null;
        }
        return this.f17314e.replace(this.f17312c + "x" + this.f17312c, i10 + "x" + i10);
    }

    public final boolean equals(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2031291367")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2031291367", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f17315f == dVar.f17315f) {
                return Objects.equals(this.f17314e, dVar.f17314e);
            }
        }
        return false;
    }

    public final bf1.a f(int i10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1943137751")) {
            return (bf1.a) iSurgeon.surgeon$dispatch("1943137751", new Object[]{this, str, Integer.valueOf(i10)});
        }
        d dVar = new d(str);
        dVar.f17315f = this.f17315f;
        return dVar;
    }

    public final d g(List<Pair<String, String>> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-867401267")) {
            return (d) iSurgeon.surgeon$dispatch("-867401267", new Object[]{this, list});
        }
        this.f17311b = list;
        return this;
    }

    public final d h(g.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1305170527")) {
            return (d) iSurgeon.surgeon$dispatch("1305170527", new Object[]{this, aVar});
        }
        if (aVar == null) {
            aVar = g.a.f7988h;
        }
        this.f17310a.f13195u = aVar.a();
        return this;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1143880144") ? ((Integer) iSurgeon.surgeon$dispatch("1143880144", new Object[]{this})).intValue() : Objects.hash(Boolean.valueOf(this.f17315f), this.f17314e);
    }

    public final d i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "102634369")) {
            return (d) iSurgeon.surgeon$dispatch("102634369", new Object[]{this});
        }
        this.f17315f = true;
        return this;
    }

    public final d j(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "983327560") ? (d) iSurgeon.surgeon$dispatch("983327560", new Object[]{this, Boolean.valueOf(z10)}) : this;
    }

    public final d k(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "672935305")) {
            return (d) iSurgeon.surgeon$dispatch("672935305", new Object[]{this, str});
        }
        if (str != null) {
            this.f17310a.f13198x = str;
        }
        return this;
    }

    public final List<Pair<String, String>> l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "852966210") ? (List) iSurgeon.surgeon$dispatch("852966210", new Object[]{this}) : this.f17311b;
    }

    public final d m(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-854655931")) {
            return (d) iSurgeon.surgeon$dispatch("-854655931", new Object[]{this, str});
        }
        if (str != null) {
            this.f17310a.A = str;
        }
        return this;
    }

    public final d n(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "745270853")) {
            return (d) iSurgeon.surgeon$dispatch("745270853", new Object[]{this, str});
        }
        if (str != null) {
            this.f17310a.f13199y = str;
        }
        return this;
    }

    public final d o(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1395448124")) {
            return (d) iSurgeon.surgeon$dispatch("-1395448124", new Object[]{this, Integer.valueOf(i10)});
        }
        this.f17316g = i10;
        this.f17310a.a("performanceStrategy4APM", String.valueOf(i10));
        return this;
    }

    public final d p(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1633245544")) {
            return (d) iSurgeon.surgeon$dispatch("1633245544", new Object[]{this, str});
        }
        if (str != null) {
            this.f17310a.f13196v = str;
        }
        return this;
    }

    public final d q(int[] iArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "930118396")) {
            return (d) iSurgeon.surgeon$dispatch("930118396", new Object[]{this, iArr});
        }
        this.f17313d = iArr;
        return this;
    }

    public final d r(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1065576465") ? (d) iSurgeon.surgeon$dispatch("-1065576465", new Object[]{this, str}) : this;
    }

    public final d s() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1254497823") ? (d) iSurgeon.surgeon$dispatch("1254497823", new Object[]{this, null}) : this;
    }

    public final d t() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-244163395")) {
            return (d) iSurgeon.surgeon$dispatch("-244163395", new Object[]{this, Boolean.FALSE});
        }
        this.f17310a.getClass();
        return this;
    }

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1728814028")) {
            return (String) iSurgeon.surgeon$dispatch("-1728814028", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("RequestParamModel{url='");
        sb2.append(this.f17314e);
        sb2.append("', asBitmap=");
        return androidx.recyclerview.widget.c.c(sb2, this.f17315f, '}');
    }

    public final d u(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1904287690")) {
            return (d) iSurgeon.surgeon$dispatch("-1904287690", new Object[]{this, str});
        }
        if (str != null) {
            this.f17310a.f13197w = str;
        }
        return this;
    }

    public final d v(List<Pair<String, String>> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-867173201")) {
            return (d) iSurgeon.surgeon$dispatch("-867173201", new Object[]{this, list});
        }
        if (list != null) {
            this.f17310a.c(list);
        }
        return this;
    }

    public final d w(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-850785322") ? (d) iSurgeon.surgeon$dispatch("-850785322", new Object[]{this, Integer.valueOf(i10)}) : this;
    }

    public final d x(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "78009535")) {
            return (d) iSurgeon.surgeon$dispatch("78009535", new Object[]{this, Integer.valueOf(i10)});
        }
        this.f17312c = i10;
        return this;
    }
}
