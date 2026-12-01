package com.aliexpress.anc.adapter.multitype;

import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ct.b a;

    @Nullable
    public et.b d;

    @NotNull
    public final MutableTypes b = new MutableTypes(0);

    @NotNull
    public final MutableTypes c = new MutableTypes(0);

    @NotNull
    public com.aliexpress.anc.adapter.multitype.a e = new a();

    public static final class a implements com.aliexpress.anc.adapter.multitype.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.aliexpress.anc.adapter.multitype.a
        public final boolean q(@NotNull String str, @NotNull dt.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1202974266")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1202974266", new Object[]{this, str, aVar})).booleanValue();
            }
            i.f(str, "viewTypeId");
            i.f(aVar, "item");
            return true;
        }
    }

    public e(@NotNull ct.b bVar) {
        this.a = bVar;
    }

    public static int f(e eVar, Class cls, String str, int i, int i2) {
        if ((i2 & 1) != 0) {
            cls = null;
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        eVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1028469905")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1028469905", new Object[]{eVar, cls, str, Integer.valueOf(i)})).intValue();
        }
        et.b bVar = eVar.d;
        if (bVar != null) {
            if (cls != null) {
                return bVar.d(i, cls);
            }
            if (str != null) {
                return bVar.e(i, str);
            }
        }
        return i;
    }

    public final void a(@NotNull ex0.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-995501842")) {
            iSurgeon.surgeon$dispatch("-995501842", new Object[]{this, bVar});
        } else {
            i.f(bVar, "interceptor");
            this.e = bVar;
        }
    }

    public final int b(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1891033034")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1891033034", new Object[]{this, Integer.valueOf(i)})).intValue();
        }
        et.b bVar = this.d;
        return bVar == null ? i : bVar.a(i, this.b);
    }

    @NotNull
    public final c<Object, RecyclerView.ViewHolder> c(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2004744542") ? (c) iSurgeon.surgeon$dispatch("2004744542", new Object[]{this, Integer.valueOf(i)}) : this.b.d(b(i)).b();
    }

    @NotNull
    public final c<Object, RecyclerView.ViewHolder> d(@NotNull RecyclerView.ViewHolder viewHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "424200979")) {
            return (c) iSurgeon.surgeon$dispatch("424200979", new Object[]{this, viewHolder});
        }
        i.f(viewHolder, "holder");
        return c(viewHolder.getItemViewType());
    }

    public final int e(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1382910668") ? ((Integer) iSurgeon.surgeon$dispatch("1382910668", new Object[]{this, Integer.valueOf(i)})).intValue() : this.b.d(b(i)).c();
    }

    public final int g(int i, @NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1276815111")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1276815111", new Object[]{this, Integer.valueOf(i), obj})).intValue();
        }
        i.f(obj, "item");
        MutableTypes mutableTypes = this.b;
        int iA = mutableTypes.a(obj.getClass());
        if (iA != -1) {
            return f(this, obj.getClass(), null, iA, 2);
        }
        if (obj instanceof dt.a) {
            dt.a aVar = (dt.a) obj;
            String viewTypeId = aVar.getViewTypeId();
            boolean zQ = this.e.q(viewTypeId, aVar);
            MutableTypes mutableTypes2 = this.c;
            if (zQ) {
                int iB = mutableTypes.b(viewTypeId);
                if (iB != -1) {
                    return f(this, null, aVar.getViewTypeId(), iB, 1);
                }
                int iC = mutableTypes2.c() - 1;
                if (iC >= 0) {
                    while (true) {
                        int i2 = iC - 1;
                        c cVarB = mutableTypes2.d(iC).b();
                        int subViewType = cVarB.getSubViewType(obj);
                        if (subViewType <= 0) {
                            if (i2 < 0) {
                                break;
                            }
                            iC = i2;
                        } else {
                            mutableTypes.g(new f(null, cVarB, new b(), viewTypeId, subViewType));
                            return f(this, null, aVar.getViewTypeId(), mutableTypes.c() - 1, 1);
                        }
                    }
                }
            } else {
                int iC2 = mutableTypes2.c() - 1;
                if (iC2 >= 0) {
                    while (true) {
                        int i3 = iC2 - 1;
                        c cVarB2 = mutableTypes2.d(iC2).b();
                        int subViewType2 = cVarB2.getSubViewType(obj);
                        if (subViewType2 > 0) {
                            int iF = mutableTypes.f(cVarB2, viewTypeId);
                            if (iF >= 0) {
                                return f(this, null, aVar.getViewTypeId(), iF, 1);
                            }
                            mutableTypes.g(new f(null, cVarB2, new b(), viewTypeId, subViewType2));
                            return f(this, null, aVar.getViewTypeId(), mutableTypes.c() - 1, 1);
                        }
                        if (i3 >= 0) {
                            iC2 = i3;
                        }
                    }
                }
            }
        }
        throw new DelegateNotFoundException(obj.getClass());
    }

    public final <T> void h(@NotNull f<T> fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "46673378")) {
            iSurgeon.surgeon$dispatch("46673378", new Object[]{this, fVar});
        } else {
            this.b.g(fVar);
            fVar.b().set_adapter$anc_recyclerview_release(this.a);
        }
    }

    public final <T> void i(@NotNull Class<T> cls, @NotNull c<T, ?> cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-764340540")) {
            iSurgeon.surgeon$dispatch("-764340540", new Object[]{this, cls, cVar});
            return;
        }
        i.f(cls, "clazz");
        i.f(cVar, "delegate");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1860612575")) {
            iSurgeon2.surgeon$dispatch("1860612575", new Object[]{this, cls});
        } else {
            this.b.i(cls);
        }
        h(new f<>(cls, cVar, new b(), null, 24, 0));
    }

    public final <T> void j(@NotNull String str, @Nullable Class<T> cls, @NotNull c<T, ?> cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "986439758")) {
            iSurgeon.surgeon$dispatch("986439758", new Object[]{this, str, cls, cVar});
            return;
        }
        i.f(str, "viewTypeId");
        i.f(cVar, "delegate");
        h(new f<>(null, cVar, new b(), str, 16, 0));
    }

    public final <T> void k(@NotNull Class<T> cls, @NotNull c<T, ?> cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1763104360")) {
            iSurgeon.surgeon$dispatch("-1763104360", new Object[]{this, cls, cVar});
        } else {
            i.f(cVar, "delegate");
            this.c.g(new f<>(cls, cVar, new b(), null, 24, 0));
        }
    }

    public final void l(@Nullable et.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2054740886")) {
            iSurgeon.surgeon$dispatch("2054740886", new Object[]{this, bVar});
        } else {
            this.d = bVar;
        }
    }

    public final <T> void m(@NotNull c<T, ?> cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-744223854")) {
            iSurgeon.surgeon$dispatch("-744223854", new Object[]{this, cVar});
        } else {
            i.f(cVar, "delegate");
            this.c.h(cVar);
        }
    }
}
