package gv;

import android.view.View;
import androidx.annotation.UiThread;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a f = new a();

    @NotNull
    public final ArrayList a = new ArrayList();

    @NotNull
    public final ArrayList b = new ArrayList();

    @NotNull
    public final ArrayList c = new ArrayList();

    @NotNull
    public final ArrayList d = new ArrayList();

    @NotNull
    public final ArrayList e = new ArrayList();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JvmStatic
        @UiThread
        @NotNull
        public final void a(@NotNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1495876069")) {
                return;
            }
            b bVarB = b(view);
            if (bVarB.a() == null) {
                bVarB.b(new a0());
            }
        }

        @JvmStatic
        @UiThread
        @NotNull
        public final b b(@NotNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "301336096")) {
                return (b) iSurgeon.surgeon$dispatch("301336096", new Object[]{this, view});
            }
            View rootView = view.getRootView();
            Object tag = rootView.getTag(2131365051);
            if (tag == null) {
                tag = new b();
                rootView.setTag(2131365051, tag);
            }
            return (b) tag;
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public a0 a;

        @Nullable
        public final a0 a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1929030571") ? (a0) iSurgeon.surgeon$dispatch("1929030571", new Object[]{this}) : this.a;
        }

        public final void b(@Nullable a0 a0Var) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "715803074")) {
                iSurgeon.surgeon$dispatch("715803074", new Object[]{this, a0Var});
            } else {
                this.a = a0Var;
            }
        }
    }

    public static final class c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public long a;

        @NotNull
        public final b0 a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-776896443")) {
                return (b0) iSurgeon.surgeon$dispatch("-776896443", new Object[]{this});
            }
            return null;
        }

        public final long b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1325016107")) {
                return ((Long) iSurgeon.surgeon$dispatch("-1325016107", new Object[]{this})).longValue();
            }
            return 0L;
        }

        public final long c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "775503221") ? ((Long) iSurgeon.surgeon$dispatch("775503221", new Object[]{this})).longValue() : this.a;
        }

        public final void d(long j) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-809139497")) {
                iSurgeon.surgeon$dispatch("-809139497", new Object[]{this, Long.valueOf(j)});
            } else {
                this.a = j;
            }
        }
    }

    public final void a(long j, long j2, List list, ArrayList arrayList) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "442791314")) {
            iSurgeon.surgeon$dispatch("442791314", new Object[]{this, Long.valueOf(j), Long.valueOf(j2), list, arrayList});
            return;
        }
        int size = arrayList.size() - 1;
        ArrayList arrayList2 = this.c;
        if (size >= 0) {
            while (true) {
                int i2 = size - 1;
                c cVar = (c) arrayList.get(size);
                if (cVar.c() > 0 && cVar.c() < j) {
                    d((c) arrayList.remove(size));
                } else if (cVar.b() < j2) {
                    arrayList2.add(cVar);
                    if (arrayList.equals(this.b) && cVar.c() == -1) {
                        cVar.d(j);
                    }
                }
                if (i2 < 0) {
                    break;
                } else {
                    size = i2;
                }
            }
        }
        if (arrayList2.size() > 0) {
            int size2 = arrayList2.size();
            ArrayList arrayList3 = this.d;
            if (size2 > 0) {
                int i3 = 0;
                while (true) {
                    int i4 = i3 + 1;
                    if (!arrayList3.contains(Integer.valueOf(i3))) {
                        c cVar2 = (c) arrayList2.get(i3);
                        int size3 = arrayList2.size();
                        if (i4 < size3) {
                            int i5 = i4;
                            while (true) {
                                int i6 = i5 + 1;
                                c cVar3 = (c) arrayList2.get(i5);
                                if (kotlin.jvm.internal.i.a(cVar2.a().a(), cVar3.a().a())) {
                                    if (cVar2.b() < cVar3.b()) {
                                        arrayList3.add(Integer.valueOf(i3));
                                    } else {
                                        arrayList3.add(Integer.valueOf(i5));
                                    }
                                }
                                if (i6 >= size3) {
                                    break;
                                } else {
                                    i5 = i6;
                                }
                            }
                        }
                    }
                    if (i4 >= size2) {
                        break;
                    } else {
                        i3 = i4;
                    }
                }
            }
            int size4 = arrayList3.size() - 1;
            if (size4 >= 0) {
                while (true) {
                    int i7 = size4 - 1;
                    arrayList2.remove(((Number) arrayList3.get(size4)).intValue());
                    if (i7 < 0) {
                        break;
                    } else {
                        size4 = i7;
                    }
                }
            }
            int size5 = arrayList2.size();
            if (size5 > 0) {
                while (true) {
                    int i8 = i + 1;
                    list.add(((c) arrayList2.get(i)).a());
                    if (i8 >= size5) {
                        break;
                    } else {
                        i = i8;
                    }
                }
            }
            arrayList2.clear();
            arrayList3.clear();
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1619452301")) {
            iSurgeon.surgeon$dispatch("-1619452301", new Object[]{this});
            return;
        }
        synchronized (this.b) {
            try {
                int size = this.b.size() - 1;
                if (size >= 0) {
                    while (true) {
                        int i = size - 1;
                        if (((c) this.b.get(size)).c() != -1) {
                            d((c) this.b.remove(size));
                        }
                        if (i < 0) {
                            break;
                        } else {
                            size = i;
                        }
                    }
                }
                kotlin.l lVar = kotlin.l.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(long j, long j2, @NotNull List<b0> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "429634334")) {
            iSurgeon.surgeon$dispatch("429634334", new Object[]{this, Long.valueOf(j), Long.valueOf(j2), list});
            return;
        }
        kotlin.jvm.internal.i.f(list, "frameStates");
        synchronized (this.b) {
            list.clear();
            a(j, j2, list, this.a);
            a(j, j2, list, this.b);
            kotlin.l lVar = kotlin.l.a;
        }
    }

    public final void d(@NotNull c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-95388278")) {
            iSurgeon.surgeon$dispatch("-95388278", new Object[]{this, cVar});
            return;
        }
        kotlin.jvm.internal.i.f(cVar, "stateData");
        synchronized (this.e) {
            try {
                this.e.add(cVar);
            } catch (OutOfMemoryError unused) {
                this.e.clear();
                this.e.add(cVar);
            }
        }
    }
}
