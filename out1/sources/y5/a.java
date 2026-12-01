package y5;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.ActivityChooserView;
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
    public int f17089f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f17084a = new LinkedHashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashSet f17085b = new LinkedHashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f17087d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f17088e = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f17086c = new int[10];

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
        this.f17084a.remove(Integer.valueOf(iIndexOf));
        this.f17085b.add(Integer.valueOf(iIndexOf));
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
        int i10 = iIndexOf + 1;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1453396678")) {
            return (Data) iSurgeon2.surgeon$dispatch("1453396678", new Object[]{this, Integer.valueOf(i10)});
        }
        while (true) {
            linkedHashSet = this.f17085b;
            if (!linkedHashSet.contains(Integer.valueOf(i10)) || i10 >= this.f17089f) {
                break;
            }
            i10++;
        }
        Data data2 = get(i10);
        if (data2 != null) {
            linkedHashSet.add(Integer.valueOf(i10));
            this.f17084a.add(Integer.valueOf(i10));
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
        LinkedHashSet linkedHashSet = this.f17085b;
        linkedHashSet.clear();
        linkedHashSet.addAll(this.f17084a);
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
        Integer num = (Integer) this.f17088e.get(Integer.valueOf(aVar.hashCode()));
        if (num == null || num.intValue() < 0 || num.intValue() > this.f17089f - 1) {
            return null;
        }
        int i10 = this.f17086c[num.intValue()];
        ISurgeon iSurgeon2 = $surgeonFlag;
        return Integer.valueOf(InstrumentAPI.support(iSurgeon2, "-1941721408") ? ((Integer) iSurgeon2.surgeon$dispatch("-1941721408", new Object[]{this, aVar, Integer.valueOf(i10)})).intValue() : (i10 / aVar.hashCode()) - 1);
    }

    @Override // x5.b
    public final List<Data> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1655004967")) {
            return (List) iSurgeon.surgeon$dispatch("1655004967", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f17085b.iterator();
        while (it.hasNext()) {
            Data data = get(((Integer) it.next()).intValue());
            if (data != null) {
                arrayList.add(data);
            }
        }
        return arrayList;
    }

    @Override // x5.b
    public final void f(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2014452727")) {
            iSurgeon.surgeon$dispatch("2014452727", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        if (i10 < 0 || i10 > this.f17089f - 1) {
            return;
        }
        LinkedHashSet linkedHashSet = this.f17085b;
        if (linkedHashSet.contains(Integer.valueOf(i10))) {
            return;
        }
        this.f17084a.add(Integer.valueOf(i10));
        linkedHashSet.add(Integer.valueOf(i10));
    }

    @Override // x5.b
    public final void g(int i10, @NonNull List<Data> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1265457194")) {
            iSurgeon.surgeon$dispatch("1265457194", new Object[]{this, Integer.valueOf(i10), list});
            return;
        }
        int size = list.size() + this.f17089f;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-286173100")) {
            iSurgeon2.surgeon$dispatch("-286173100", new Object[]{this, Integer.valueOf(size)});
        } else if (size - this.f17086c.length > 0) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1969821106")) {
                iSurgeon3.surgeon$dispatch("1969821106", new Object[]{this, Integer.valueOf(size)});
            } else {
                int length = this.f17086c.length;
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
                        iIntValue = size > 2147483639 ? ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED : 2147483639;
                    }
                }
                this.f17086c = Arrays.copyOf(this.f17086c, iIntValue);
            }
        }
        for (Data data : list) {
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "2121223410")) {
                iSurgeon5.surgeon$dispatch("2121223410", new Object[]{this, Integer.valueOf(i10), data});
            } else {
                this.f17087d.put(Integer.valueOf(i(i10, data)), data);
                this.f17088e.put(Integer.valueOf(data.hashCode()), Integer.valueOf(this.f17089f));
                int[] iArr = this.f17086c;
                int i11 = this.f17089f;
                this.f17089f = i11 + 1;
                iArr[i11] = i(i10, data);
            }
        }
    }

    @Override // x5.b
    public final Data get(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1933260831")) {
            return (Data) iSurgeon.surgeon$dispatch("1933260831", new Object[]{this, Integer.valueOf(i10)});
        }
        if (i10 < 0 || i10 > this.f17089f - 1) {
            return null;
        }
        return (Data) this.f17087d.get(Integer.valueOf(this.f17086c[i10]));
    }

    @Override // x5.b
    public final List<Data> h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-558521700")) {
            return (List) iSurgeon.surgeon$dispatch("-558521700", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 : this.f17086c) {
            Object obj = this.f17087d.get(Integer.valueOf(i10));
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final int i(int i10, Data data) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "419333966") ? ((Integer) iSurgeon.surgeon$dispatch("419333966", new Object[]{this, Integer.valueOf(i10), data})).intValue() : (i10 + 1) * data.hashCode();
    }

    @Override // x5.b
    public final int indexOf(@NonNull Data data) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1065143244")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1065143244", new Object[]{this, data})).intValue();
        }
        Integer num = (Integer) this.f17088e.get(Integer.valueOf(data.hashCode()));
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
        return this.f17089f == 0;
    }

    @Override // x5.b
    public final List<Data> peek() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-859260418")) {
            return (List) iSurgeon.surgeon$dispatch("-859260418", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f17084a.iterator();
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
            this.f17085b.clear();
            this.f17084a.clear();
        }
    }

    @Override // x5.b
    public final int size() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "213043382") ? ((Integer) iSurgeon.surgeon$dispatch("213043382", new Object[]{this})).intValue() : this.f17089f;
    }
}
