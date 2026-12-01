package com.aliexpress.android.aesearch.recommend.module.waterfall.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.collections.v;
import kotlin.jvm.internal.i;
import kotlin.ranges.h;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class KrComplianceUseCase {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/aliexpress/android/aesearch/recommend/module/waterfall/usecase/KrComplianceUseCase$RoundState;", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;I)V", "CONTINUE", "PAGE_LIMIT_REACHED", "SERVER_NO_MORE", "harness-ae-recommend_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum RoundState {
        CONTINUE,
        PAGE_LIMIT_REACHED,
        SERVER_NO_MORE
    }

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final ArrayList a;
        public final int b;

        public a(@NotNull ArrayList arrayList, int i) {
            this.a = arrayList;
            this.b = i;
        }

        @NotNull
        public final wx.a a(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1680944659") ? (wx.a) iSurgeon.surgeon$dispatch("1680944659", new Object[]{this, Integer.valueOf(i)}) : (wx.a) this.a.get(i);
        }

        public final int b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-276239113") ? ((Integer) iSurgeon.surgeon$dispatch("-276239113", new Object[]{this})).intValue() : this.a.size();
        }

        public final int c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-533265638") ? ((Integer) iSurgeon.surgeon$dispatch("-533265638", new Object[]{this})).intValue() : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1925493488")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1925493488", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof a) {
                    a aVar = (a) obj;
                    if (this.a.equals(aVar.a) && this.b == aVar.b) {
                    }
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-912039737") ? ((Integer) iSurgeon.surgeon$dispatch("-912039737", new Object[]{this})).intValue() : (this.a.hashCode() * 31) + this.b;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1550920221")) {
                return (String) iSurgeon.surgeon$dispatch("1550920221", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("AppendResult(floors=");
            sb.append(this.a);
            sb.append(", skeletonStartPosition=");
            return android.taobao.windvane.webview.c.a(sb, this.b, ')');
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final List<wx.a> a;
        public final int b;
        public final int c;

        public b(int i, int i2, @NotNull List list) {
            i.f(list, "newCells");
            this.a = list;
            this.b = i;
            this.c = i2;
        }

        @NotNull
        public final List<wx.a> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-72306273") ? (List) iSurgeon.surgeon$dispatch("-72306273", new Object[]{this}) : this.a;
        }

        public final int b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1494436222") ? ((Integer) iSurgeon.surgeon$dispatch("-1494436222", new Object[]{this})).intValue() : this.b;
        }

        public final int c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1947510426") ? ((Integer) iSurgeon.surgeon$dispatch("-1947510426", new Object[]{this})).intValue() : this.c;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "955229020")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("955229020", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return i.a(this.a, bVar.a) && this.b == bVar.b && this.c == bVar.c;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1987719405") ? ((Integer) iSurgeon.surgeon$dispatch("-1987719405", new Object[]{this})).intValue() : (((this.a.hashCode() * 31) + this.b) * 31) + this.c;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "659004753")) {
                return (String) iSurgeon.surgeon$dispatch("659004753", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("NewRoundResult(newCells=");
            sb.append(this.a);
            sb.append(", skeletonCount=");
            sb.append(this.b);
            sb.append(", skeletonStartPosition=");
            return android.taobao.windvane.webview.c.a(sb, this.c, ')');
        }
    }

    public static a a(KrComplianceUseCase krComplianceUseCase, List list) {
        int iIntValue;
        krComplianceUseCase.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-145729027")) {
            return (a) iSurgeon.surgeon$dispatch("-145729027", new Object[]{krComplianceUseCase, list, false});
        }
        i.f(list, "floors");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "33168511")) {
            iIntValue = ((Integer) iSurgeon2.surgeon$dispatch("33168511", new Object[]{krComplianceUseCase, list})).intValue();
        } else {
            List<wx.a> list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                iIntValue = 0;
            } else {
                int i = 0;
                for (wx.a aVar : list2) {
                    if (!(aVar instanceof dy.b) && !(aVar instanceof yy.b) && (i = i + 1) < 0) {
                        r.k();
                        throw null;
                    }
                }
                iIntValue = i;
            }
        }
        int i2 = 260 - iIntValue;
        if (i2 <= 0) {
            i2 = 0;
        }
        int size = list.size();
        ArrayList arrayList = new ArrayList(list.size() + i2);
        arrayList.addAll(list);
        for (int i3 = 0; i3 < i2; i3++) {
            arrayList.add(new dy.b());
        }
        return new a(arrayList, size);
    }

    @NotNull
    public final b b(@NotNull List<? extends wx.a> list, @NotNull List<? extends wx.a> list2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1458474481")) {
            return (b) iSurgeon.surgeon$dispatch("1458474481", new Object[]{this, list, list2});
        }
        i.f(list, "existingFloors");
        i.f(list2, "newCells");
        int size = 260 - list2.size();
        return new b(size >= 0 ? size : 0, list2.size() + list.size(), list2);
    }

    @NotNull
    public final void c(@NotNull ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2135332295")) {
        } else {
            i.f(arrayList, "floors");
            v.u(arrayList, new l<wx.a, Boolean>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.usecase.KrComplianceUseCase$clearRemainingSkeletons$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                public final Boolean invoke(@NotNull wx.a aVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-335386088")) {
                        return (Boolean) iSurgeon2.surgeon$dispatch("-335386088", new Object[]{this, aVar});
                    }
                    i.f(aVar, "it");
                    return Boolean.valueOf(aVar instanceof dy.b);
                }
            });
        }
    }

    @NotNull
    public final RoundState d(int i, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2138223425")) {
            return (RoundState) iSurgeon.surgeon$dispatch("2138223425", new Object[]{this, Integer.valueOf(i), Boolean.valueOf(z)});
        }
        if (i >= 13) {
            return RoundState.PAGE_LIMIT_REACHED;
        }
        return !z ? RoundState.SERVER_NO_MORE : RoundState.CONTINUE;
    }

    public final int e(@NotNull ArrayList arrayList, @NotNull List list, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "148225288")) {
            return ((Integer) iSurgeon.surgeon$dispatch("148225288", new Object[]{this, arrayList, list, Integer.valueOf(i)})).intValue();
        }
        i.f(arrayList, "floors");
        i.f(list, "newCells");
        int iB = h.b(i, 0, arrayList.size());
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            wx.a aVar = (wx.a) it.next();
            if (iB >= arrayList.size() || !(arrayList.get(iB) instanceof dy.b)) {
                arrayList2.add(aVar);
            } else {
                arrayList.set(iB, aVar);
                iB++;
            }
            i2++;
        }
        if (!arrayList2.isEmpty()) {
            arrayList.addAll(h.b(iB, 0, arrayList.size()), arrayList2);
        }
        return i2;
    }
}
