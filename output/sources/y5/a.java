package y5;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a<Data> implements x5.b<Data> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f73777f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f73772a = new LinkedHashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashSet f73773b = new LinkedHashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f73775d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f73776e = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f73774c = new int[10];

    @Override // x5.b
    public final void a(Data data) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-787209439")) {
            iSurgeon.surgeon$dispatch("-787209439", new Object[]{this, data});
            return;
        }
        int iIndexOf = indexOf(data);
        if (iIndexOf < 0) {
            return;
        }
        this.f73772a.remove(Integer.valueOf(iIndexOf));
        this.f73773b.add(Integer.valueOf(iIndexOf));
    }

    @Override // x5.b
    public final Data b(@NonNull Data data) {
        LinkedHashSet linkedHashSet;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "839797028")) {
            return (Data) iSurgeon.surgeon$dispatch("839797028", new Object[]{this, data});
        }
        int iIndexOf = indexOf(data);
        if (iIndexOf < 0) {
            return null;
        }
        int i12 = iIndexOf + 1;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1453396678")) {
            return (Data) iSurgeon2.surgeon$dispatch("1453396678", new Object[]{this, Integer.valueOf(i12)});
        }
        while (true) {
            linkedHashSet = this.f73773b;
            if (!linkedHashSet.contains(Integer.valueOf(i12)) || i12 >= this.f73777f) {
                break;
            }
            i12++;
        }
        Data data2 = get(i12);
        if (data2 != null) {
            linkedHashSet.add(Integer.valueOf(i12));
            this.f73772a.add(Integer.valueOf(i12));
        }
        return data2;
    }

    @Override // x5.b
    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "185890253")) {
            iSurgeon.surgeon$dispatch("185890253", new Object[]{this});
            return;
        }
        LinkedHashSet linkedHashSet = this.f73773b;
        linkedHashSet.clear();
        linkedHashSet.addAll(this.f73772a);
    }

    @Override // x5.b
    public final boolean contains(@NonNull Data data) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1984166139")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1984166139", new Object[]{this, data})).booleanValue();
        }
        return indexOf(data) > -1;
    }

    @Override // x5.b
    public final Integer d(z5.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-74167277")) {
            return (Integer) iSurgeon.surgeon$dispatch("-74167277", new Object[]{this, aVar});
        }
        Integer num = (Integer) this.f73776e.get(Integer.valueOf(aVar.hashCode()));
        if (num == null || num.intValue() < 0 || num.intValue() > this.f73777f - 1) {
            return null;
        }
        int i12 = this.f73774c[num.intValue()];
        ISurgeon iSurgeon2 = $surgeonFlag;
        return Integer.valueOf(InstrumentAPI.support(iSurgeon2, "-1941721408") ? ((Integer) iSurgeon2.surgeon$dispatch("-1941721408", new Object[]{this, aVar, Integer.valueOf(i12)})).intValue() : (i12 / aVar.hashCode()) - 1);
    }

    @Override // x5.b
    public final List<Data> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1655004967")) {
            return (List) iSurgeon.surgeon$dispatch("1655004967", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f73773b.iterator();
        while (it.hasNext()) {
            Data data = get(((Integer) it.next()).intValue());
            if (data != null) {
                arrayList.add(data);
            }
        }
        return arrayList;
    }

    @Override // x5.b
    public final void f(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2014452727")) {
            iSurgeon.surgeon$dispatch("2014452727", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        if (i12 < 0 || i12 > this.f73777f - 1) {
            return;
        }
        LinkedHashSet linkedHashSet = this.f73773b;
        if (linkedHashSet.contains(Integer.valueOf(i12))) {
            return;
        }
        this.f73772a.add(Integer.valueOf(i12));
        linkedHashSet.add(Integer.valueOf(i12));
    }

    @Override // x5.b
    public final void g(int i12, @NonNull List<Data> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1265457194")) {
            iSurgeon.surgeon$dispatch("1265457194", new Object[]{this, Integer.valueOf(i12), list});
            return;
        }
        int size = list.size() + this.f73777f;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-286173100")) {
            iSurgeon2.surgeon$dispatch("-286173100", new Object[]{this, Integer.valueOf(size)});
        } else if (size - this.f73774c.length > 0) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1969821106")) {
                iSurgeon3.surgeon$dispatch("1969821106", new Object[]{this, Integer.valueOf(size)});
            } else {
                int length = this.f73774c.length;
                int iIntValue = length + (length >> 1);
                if (iIntValue - size < 0) {
                    iIntValue = size;
                }
                if (iIntValue - 2147483639 > 0) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "1539713047")) {
                        iIntValue = ((Integer) iSurgeon4.surgeon$dispatch("1539713047", new Object[]{Integer.valueOf(size)})).intValue();
                    } else {
                        if (size < 0) {
                            throw new OutOfMemoryError();
                        }
                        iIntValue = size > 2147483639 ? Integer.MAX_VALUE : 2147483639;
                    }
                }
                this.f73774c = Arrays.copyOf(this.f73774c, iIntValue);
            }
        }
        for (Data data : list) {
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "2121223410")) {
                iSurgeon5.surgeon$dispatch("2121223410", new Object[]{this, Integer.valueOf(i12), data});
            } else {
                this.f73775d.put(Integer.valueOf(i(i12, data)), data);
                this.f73776e.put(Integer.valueOf(data.hashCode()), Integer.valueOf(this.f73777f));
                int[] iArr = this.f73774c;
                int i13 = this.f73777f;
                this.f73777f = i13 + 1;
                iArr[i13] = i(i12, data);
            }
        }
    }

    @Override // x5.b
    public final Data get(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1933260831")) {
            return (Data) iSurgeon.surgeon$dispatch("1933260831", new Object[]{this, Integer.valueOf(i12)});
        }
        if (i12 < 0 || i12 > this.f73777f - 1) {
            return null;
        }
        return (Data) this.f73775d.get(Integer.valueOf(this.f73774c[i12]));
    }

    @Override // x5.b
    public final List<Data> h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-558521700")) {
            return (List) iSurgeon.surgeon$dispatch("-558521700", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList();
        for (int i12 : this.f73774c) {
            Object obj = this.f73775d.get(Integer.valueOf(i12));
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final int i(int i12, Data data) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "419333966") ? ((Integer) iSurgeon.surgeon$dispatch("419333966", new Object[]{this, Integer.valueOf(i12), data})).intValue() : (i12 + 1) * data.hashCode();
    }

    @Override // x5.b
    public final int indexOf(@NonNull Data data) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1065143244")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1065143244", new Object[]{this, data})).intValue();
        }
        Integer num = (Integer) this.f73776e.get(Integer.valueOf(data.hashCode()));
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // x5.b
    public final boolean isEmpty() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1648317689")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1648317689", new Object[]{this})).booleanValue();
        }
        return this.f73777f == 0;
    }

    @Override // x5.b
    public final List<Data> peek() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-859260418")) {
            return (List) iSurgeon.surgeon$dispatch("-859260418", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f73772a.iterator();
        while (it.hasNext()) {
            Data data = get(((Integer) it.next()).intValue());
            if (data != null) {
                arrayList.add(data);
            }
        }
        return arrayList;
    }

    @Override // x5.b
    public final void reset() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1113377975")) {
            iSurgeon.surgeon$dispatch("1113377975", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1147073624")) {
            iSurgeon2.surgeon$dispatch("-1147073624", new Object[]{this, null});
        } else {
            this.f73773b.clear();
            this.f73772a.clear();
        }
    }

    @Override // x5.b
    public final int size() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "213043382") ? ((Integer) iSurgeon.surgeon$dispatch("213043382", new Object[]{this})).intValue() : this.f73777f;
    }
}
