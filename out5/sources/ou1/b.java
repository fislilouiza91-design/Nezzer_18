package ou1;

import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import androidx.annotation.NonNull;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b implements nu1.c {
    public final Handler e;
    public final iu1.c g;
    public final ArrayList<nu1.d> a = new ArrayList<>();
    public final ArrayList<RunnableC0142b> b = new ArrayList<>();
    public final ArrayList<a> c = new ArrayList<>();
    public final ArrayList<Pair<a, nu1.d>> d = new ArrayList<>();
    public final int f = hashCode();

    public static class a {
        public final qu1.b a;
        public final ju1.e b;
        public final qu1.b c;

        public a(qu1.b bVar, ju1.e eVar, qu1.b bVar2) {
            this.a = bVar;
            this.b = eVar;
            this.c = bVar2;
        }
    }

    /* JADX INFO: renamed from: ou1.b$b, reason: collision with other inner class name */
    public static final class RunnableC0142b implements Runnable {
        public final nu1.d a;
        public final ArrayList<nu1.d> b;
        public final ArrayList<RunnableC0142b> c;

        public RunnableC0142b(nu1.d dVar, ArrayList<nu1.d> arrayList, ArrayList<RunnableC0142b> arrayList2) {
            this.a = dVar;
            this.b = arrayList;
            this.c = arrayList2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList<nu1.d> arrayList = this.b;
            nu1.d dVar = this.a;
            arrayList.remove(dVar);
            this.c.remove(this);
            dVar.c();
        }
    }

    public b(iu1.c cVar, Looper looper) {
        this.g = cVar;
        this.e = new Handler(looper);
    }

    public static int a(qu1.b bVar, ju1.e eVar, ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            a aVar = (a) ((Pair) arrayList.get(i)).first;
            if (aVar.b.equals(eVar) && aVar.a.equals(bVar)) {
                return i;
            }
        }
        return -1;
    }

    public static int h(qu1.b bVar, ju1.e eVar, ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            a aVar = (a) arrayList.get(i);
            if (aVar.b.equals(eVar) && aVar.a.equals(bVar)) {
                return i;
            }
        }
        return -1;
    }

    public final nu1.d b(nu1.a aVar, nu1.d dVar, boolean z) {
        if (dVar == null) {
            ArrayList<nu1.d> arrayList = this.a;
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    i2 = -1;
                    break;
                }
                if (arrayList.get(i2).a().equals(aVar)) {
                    break;
                }
                i2++;
            }
            if (i2 != -1) {
                dVar = arrayList.remove(i2);
                ArrayList<RunnableC0142b> arrayList2 = this.b;
                int size2 = arrayList2.size();
                while (true) {
                    if (i >= size2) {
                        i = -1;
                        break;
                    }
                    if (arrayList2.get(i).a.equals(dVar)) {
                        break;
                    }
                    i++;
                }
                if (i != -1) {
                    this.e.removeCallbacks(arrayList2.remove(i));
                }
            }
        }
        iu1.c cVar = this.g;
        if (dVar != null) {
            dVar.a(null);
            if (!z) {
                dVar.c();
            }
            if (dVar.d()) {
                dVar = aVar.a(cVar);
            }
        } else {
            dVar = aVar.a(cVar);
        }
        if (iu1.b.b(2)) {
            iu1.b.a(2, "ConnectionRecycler", this.f + " retrieve, connection:" + dVar.hashCode() + " keepAlive:" + z, null);
        }
        return dVar;
    }

    public final void c() {
        this.c.clear();
        ArrayList<RunnableC0142b> arrayList = this.b;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            this.e.removeCallbacks(arrayList.get(size));
        }
        arrayList.clear();
        ArrayList<Pair<a, nu1.d>> arrayList2 = this.d;
        int size2 = arrayList2.size();
        while (true) {
            size2--;
            if (size2 < 0) {
                break;
            }
            nu1.d dVar = (nu1.d) arrayList2.get(size2).second;
            dVar.a(null);
            dVar.c();
        }
        arrayList2.clear();
        ArrayList<nu1.d> arrayList3 = this.a;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            nu1.d dVar2 = arrayList3.get(size3);
            dVar2.a(null);
            dVar2.c();
        }
        arrayList3.clear();
        if (iu1.b.b(2)) {
            iu1.b.a(2, "ConnectionRecycler", com.alibaba.fastjson.serializer.b.c(this.f, " reset", new StringBuilder()), null);
        }
    }

    public final void d(nu1.d dVar) {
        nu1.a aVarA = dVar.a();
        ArrayList<a> arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (arrayList.get(i).b.a().equals(aVarA)) {
                break;
            } else {
                i++;
            }
        }
        int i2 = this.f;
        if (i == -1) {
            ArrayList<nu1.d> arrayList2 = this.a;
            arrayList2.add(dVar);
            ArrayList<RunnableC0142b> arrayList3 = this.b;
            RunnableC0142b runnableC0142b = new RunnableC0142b(dVar, arrayList2, arrayList3);
            this.e.postDelayed(runnableC0142b, 27000L);
            arrayList3.add(runnableC0142b);
            if (iu1.b.b(2)) {
                StringBuilder sbA = androidx.recyclerview.widget.a.a(i2, " rebind, start timeout connection:");
                sbA.append(dVar.hashCode());
                iu1.b.a(2, "ConnectionRecycler", sbA.toString(), null);
                return;
            }
            return;
        }
        a aVarRemove = arrayList.remove(i);
        this.d.add(new Pair<>(aVarRemove, dVar));
        qu1.b bVar = aVarRemove.c;
        qu1.b bVar2 = aVarRemove.a;
        ju1.e eVar = aVarRemove.b;
        bVar.n(bVar2, eVar, dVar);
        if (iu1.b.b(2)) {
            StringBuilder sbA2 = androidx.recyclerview.widget.a.a(i2, " rebind, onAvailable:");
            sbA2.append(bVar2.hashCode());
            sbA2.append(" request:");
            sbA2.append(eVar.hashCode());
            iu1.b.a(2, "ConnectionRecycler", sbA2.toString(), null);
        }
    }

    public final void e(@NonNull qu1.b bVar, @NonNull ju1.e eVar, @NonNull qu1.b bVar2) {
        boolean zB = iu1.b.b(2);
        int i = this.f;
        if (zB) {
            StringBuilder sbA = androidx.recyclerview.widget.a.a(i, " register start, session:");
            sbA.append(bVar.hashCode());
            sbA.append(" request:");
            sbA.append(eVar.hashCode());
            iu1.b.a(2, "ConnectionRecycler", sbA.toString(), null);
        }
        nu1.a aVarA = eVar.a();
        if (!aVarA.c) {
            nu1.d dVarA = aVarA.a(this.g);
            bVar2.n(bVar, eVar, dVarA);
            if (iu1.b.b(2)) {
                StringBuilder sbA2 = androidx.recyclerview.widget.a.a(i, " register, onAvailable short lived connection:");
                sbA2.append(dVarA.hashCode());
                sbA2.append(" request:");
                sbA2.append(eVar.hashCode());
                iu1.b.a(2, "ConnectionRecycler", sbA2.toString(), null);
                return;
            }
            return;
        }
        ArrayList<Pair<a, nu1.d>> arrayList = this.d;
        if (a(bVar, eVar, arrayList) != -1 && iu1.b.b(8)) {
            StringBuilder sbA3 = androidx.recyclerview.widget.a.a(i, " register, is bounding, request:");
            sbA3.append(eVar.hashCode());
            iu1.b.a(8, "ConnectionRecycler", sbA3.toString(), null);
        }
        ArrayList<a> arrayList2 = this.c;
        if (h(bVar, eVar, arrayList2) != -1 && iu1.b.b(8)) {
            StringBuilder sbA4 = androidx.recyclerview.widget.a.a(i, " register, is waiting, request:");
            sbA4.append(eVar.hashCode());
            iu1.b.a(8, "ConnectionRecycler", sbA4.toString(), null);
        }
        a aVar = new a(bVar, eVar, bVar2);
        if (3 > arrayList.size()) {
            int size = arrayList.size();
            int i2 = 0;
            int i3 = 2;
            while (true) {
                if (i2 >= size) {
                    nu1.d dVarB = b(aVarA, null, true);
                    arrayList.add(new Pair<>(aVar, dVarB));
                    bVar2.n(bVar, eVar, dVarB);
                    if (iu1.b.b(2)) {
                        StringBuilder sbA5 = androidx.recyclerview.widget.a.a(i, " register, onAvailable long lived connection:");
                        sbA5.append(dVarB.hashCode());
                        sbA5.append(" request:");
                        sbA5.append(eVar.hashCode());
                        iu1.b.a(2, "ConnectionRecycler", sbA5.toString(), null);
                        return;
                    }
                    return;
                }
                if (((a) arrayList.get(i2).first).b.a().equals(aVarA) && (i3 = i3 - 1) == 0) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        arrayList2.add(aVar);
        if (iu1.b.b(2)) {
            StringBuilder sbA6 = androidx.recyclerview.widget.a.a(i, " register, waiting request:");
            sbA6.append(eVar.hashCode());
            iu1.b.a(2, "ConnectionRecycler", sbA6.toString(), null);
        }
    }

    public final boolean f(@NonNull qu1.b bVar, @NonNull ju1.e eVar, @NonNull ju1.e eVar2, @NonNull qu1.b bVar2, boolean z) {
        boolean zB = iu1.b.b(2);
        int i = this.f;
        if (zB) {
            StringBuilder sbA = androidx.recyclerview.widget.a.a(i, " replace start, session:");
            sbA.append(bVar.hashCode());
            sbA.append(" request:");
            sbA.append(eVar.hashCode());
            sbA.append(" newRequest:");
            sbA.append(eVar2.hashCode());
            sbA.append(" keepAlive:");
            sbA.append(z);
            iu1.b.a(2, "ConnectionRecycler", sbA.toString(), null);
        }
        nu1.a aVarA = eVar.a();
        if (aVarA.equals(eVar2.a())) {
            if (aVarA.c) {
                ArrayList<a> arrayList = this.c;
                int iH = h(bVar, eVar, arrayList);
                if (iH != -1) {
                    arrayList.set(iH, new a(bVar, eVar2, bVar2));
                    if (iu1.b.b(2)) {
                        StringBuilder sbA2 = androidx.recyclerview.widget.a.a(i, " replace, waiting, request:");
                        sbA2.append(eVar.hashCode());
                        sbA2.append(" newRequest:");
                        sbA2.append(eVar2.hashCode());
                        iu1.b.a(2, "ConnectionRecycler", sbA2.toString(), null);
                        return true;
                    }
                } else {
                    ArrayList<Pair<a, nu1.d>> arrayList2 = this.d;
                    int iA = a(bVar, eVar, arrayList2);
                    if (iA == -1) {
                        if (!iu1.b.b(2)) {
                            return false;
                        }
                        StringBuilder sbA3 = androidx.recyclerview.widget.a.a(i, " replace failure, !bounding, request:");
                        sbA3.append(eVar.hashCode());
                        iu1.b.a(2, "ConnectionRecycler", sbA3.toString(), null);
                        return false;
                    }
                    nu1.d dVarB = b(aVarA, (nu1.d) arrayList2.get(iA).second, z);
                    arrayList2.set(iA, new Pair<>(new a(bVar, eVar2, bVar2), dVarB));
                    bVar2.n(bVar, eVar2, dVarB);
                    if (iu1.b.b(8)) {
                        StringBuilder sbA4 = androidx.recyclerview.widget.a.a(i, " replace, bounding, request:");
                        sbA4.append(eVar.hashCode());
                        sbA4.append(" newRequest:");
                        sbA4.append(eVar2.hashCode());
                        sbA4.append(" available connection:");
                        sbA4.append(dVarB.hashCode());
                        iu1.b.a(8, "ConnectionRecycler", sbA4.toString(), null);
                    }
                }
                return true;
            }
            if (iu1.b.b(2)) {
                iu1.b.a(2, "ConnectionRecycler", i + " replace:false, !isLongLived", null);
                return false;
            }
        } else if (iu1.b.b(2)) {
            StringBuilder sbA5 = androidx.recyclerview.widget.a.a(i, " replace:failure, false !=, request:");
            sbA5.append(eVar.hashCode());
            sbA5.append(" newRequest:");
            sbA5.append(eVar2.hashCode());
            iu1.b.a(2, "ConnectionRecycler", sbA5.toString(), null);
            return false;
        }
        return false;
    }

    public final boolean g(@NonNull qu1.b bVar, @NonNull ju1.e eVar, boolean z) {
        nu1.a aVarA = eVar.a();
        boolean zB = iu1.b.b(2);
        int i = this.f;
        if (zB) {
            StringBuilder sbA = androidx.recyclerview.widget.a.a(i, " unregister start, session:");
            sbA.append(bVar.hashCode());
            sbA.append(" request:");
            sbA.append(eVar.hashCode());
            iu1.b.a(2, "ConnectionRecycler", sbA.toString(), null);
        }
        if (aVarA.c) {
            ArrayList<a> arrayList = this.c;
            int iH = h(bVar, eVar, arrayList);
            if (iH != -1) {
                arrayList.remove(iH);
                if (iu1.b.b(2)) {
                    StringBuilder sbA2 = androidx.recyclerview.widget.a.a(i, " unregister, waiting, session:");
                    sbA2.append(bVar.hashCode());
                    sbA2.append(" request:");
                    sbA2.append(eVar.hashCode());
                    iu1.b.a(2, "ConnectionRecycler", sbA2.toString(), null);
                    return true;
                }
            } else {
                ArrayList<Pair<a, nu1.d>> arrayList2 = this.d;
                int iA = a(bVar, eVar, arrayList2);
                if (iA != -1) {
                    Pair<a, nu1.d> pairRemove = arrayList2.remove(iA);
                    nu1.d dVarB = b(((a) pairRemove.first).b.a(), (nu1.d) pairRemove.second, z);
                    d(dVarB);
                    if (iu1.b.b(2)) {
                        StringBuilder sbA3 = androidx.recyclerview.widget.a.a(i, " unregister, session:");
                        sbA3.append(bVar.hashCode());
                        sbA3.append(" request:");
                        sbA3.append(eVar.hashCode());
                        sbA3.append(" connection:");
                        sbA3.append(dVarB.hashCode());
                        iu1.b.a(2, "ConnectionRecycler", sbA3.toString(), null);
                    }
                }
            }
            return true;
        }
        if (iu1.b.b(2)) {
            StringBuilder sbA4 = androidx.recyclerview.widget.a.a(i, " unregister, !isLongLived, session:");
            sbA4.append(bVar.hashCode());
            sbA4.append(" request:");
            sbA4.append(eVar.hashCode());
            iu1.b.a(2, "ConnectionRecycler", sbA4.toString(), null);
            return false;
        }
        return false;
    }
}
