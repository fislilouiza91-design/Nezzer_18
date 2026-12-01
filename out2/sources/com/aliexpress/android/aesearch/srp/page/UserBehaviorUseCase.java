package com.aliexpress.android.aesearch.srp.page;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.s;
import kotlin.collections.y;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class UserBehaviorUseCase {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a<c> a = new a<>(40);

    @NotNull
    public static final a<c> b = new a<>(20);

    @NotNull
    public static final a<b> c = new a<>(10);

    public static final class a<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final int a;

        @NotNull
        public final ArrayDeque<T> b;

        public a(int i) {
            this.a = i;
            this.b = new ArrayDeque<>(i);
        }

        public final synchronized void a(T t) {
            synchronized (this) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "923744502")) {
                    iSurgeon.surgeon$dispatch("923744502", new Object[]{this, t});
                    return;
                }
                if (this.b.size() >= this.a) {
                    int size = this.b.size();
                    if (1 <= size) {
                        size = 1;
                    }
                    for (int i = 0; i < size; i++) {
                        this.b.pollFirst();
                    }
                }
                this.b.addLast(t);
            }
        }

        @NotNull
        public final synchronized List<T> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "8807516")) {
                return (List) iSurgeon.surgeon$dispatch("8807516", new Object[]{this});
            }
            return y.i0(this.b);
        }

        public final synchronized void c(@NotNull UserBehaviorUseCase$updateP4pClickStatus$1 userBehaviorUseCase$updateP4pClickStatus$1, @NotNull UserBehaviorUseCase$updateP4pClickStatus$2 userBehaviorUseCase$updateP4pClickStatus$2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-70982903")) {
                iSurgeon.surgeon$dispatch("-70982903", new Object[]{this, userBehaviorUseCase$updateP4pClickStatus$1, userBehaviorUseCase$updateP4pClickStatus$2});
                return;
            }
            kotlin.jvm.internal.i.f(userBehaviorUseCase$updateP4pClickStatus$2, "transform");
            Iterator<T> it = this.b.iterator();
            kotlin.jvm.internal.i.e(it, "deque.iterator()");
            ArrayDeque arrayDeque = new ArrayDeque(this.b.size());
            while (it.hasNext()) {
                T next = it.next();
                if (((Boolean) userBehaviorUseCase$updateP4pClickStatus$1.invoke(next)).booleanValue()) {
                    next = (T) userBehaviorUseCase$updateP4pClickStatus$2.invoke(next);
                }
                arrayDeque.addLast(next);
            }
            this.b.clear();
            Iterator it2 = arrayDeque.iterator();
            while (it2.hasNext()) {
                this.b.addLast((T) it2.next());
            }
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;
        public final long b;
        public final int c;
        public final boolean d;

        public b(@NotNull String str, long j, int i, boolean z) {
            kotlin.jvm.internal.i.f(str, "productId");
            this.a = str;
            this.b = j;
            this.c = i;
            this.d = z;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public static b a(b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            boolean zSupport = InstrumentAPI.support(iSurgeon, "-221152563");
            String str = bVar.a;
            long j = bVar.b;
            int i = bVar.c;
            if (zSupport) {
                return (b) iSurgeon.surgeon$dispatch("-221152563", new Object[]{bVar, str, Long.valueOf(j), Integer.valueOf(i), true});
            }
            kotlin.jvm.internal.i.f(str, "productId");
            return new b(str, j, i, true);
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1958623746") ? (String) iSurgeon.surgeon$dispatch("-1958623746", new Object[]{this}) : this.a;
        }

        public final boolean c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-121378822") ? ((Boolean) iSurgeon.surgeon$dispatch("-121378822", new Object[]{this})).booleanValue() : this.d;
        }

        @NotNull
        public final String d() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1231019380")) {
                return (String) iSurgeon.surgeon$dispatch("-1231019380", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder();
            sb.append(this.a);
            sb.append(',');
            sb.append(this.b);
            sb.append(',');
            sb.append(this.c);
            sb.append(',');
            sb.append(this.d ? "1" : "0");
            return sb.toString();
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "385643479")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("385643479", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof b) {
                    b bVar = (b) obj;
                    if (kotlin.jvm.internal.i.a(this.a, bVar.a) && this.b == bVar.b && this.c == bVar.c && this.d == bVar.d) {
                    }
                }
                return false;
            }
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0 */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r1v8, types: [int] */
        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-989792882")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-989792882", new Object[]{this})).intValue();
            }
            int iHashCode = this.a.hashCode() * 31;
            long j = this.b;
            int i = (((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.c) * 31;
            boolean z = this.d;
            return i + (z ? 1 : z);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "181722166")) {
                return (String) iSurgeon.surgeon$dispatch("181722166", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("P4pProductItem(productId=");
            sb.append(this.a);
            sb.append(", timestamp=");
            sb.append(this.b);
            sb.append(", pageIndex=");
            sb.append(this.c);
            sb.append(", isClick=");
            return androidx.recyclerview.widget.c.c(sb, this.d, ')');
        }
    }

    public static final class c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;
        public final long b;
        public final int c;

        public c(int i, long j, @NotNull String str) {
            kotlin.jvm.internal.i.f(str, "productId");
            this.a = str;
            this.b = j;
            this.c = i;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "393905114") ? (String) iSurgeon.surgeon$dispatch("393905114", new Object[]{this}) : this.a;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2009567792")) {
                return (String) iSurgeon.surgeon$dispatch("2009567792", new Object[]{this});
            }
            return this.a + ',' + this.b + ',' + this.c;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1841527931")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1841527931", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return kotlin.jvm.internal.i.a(this.a, cVar.a) && this.b == cVar.b && this.c == cVar.c;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "311805490")) {
                return ((Integer) iSurgeon.surgeon$dispatch("311805490", new Object[]{this})).intValue();
            }
            int iHashCode = this.a.hashCode() * 31;
            long j = this.b;
            return ((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.c;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1930500078")) {
                return (String) iSurgeon.surgeon$dispatch("-1930500078", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("ProductItem(productId=");
            sb.append(this.a);
            sb.append(", timestamp=");
            sb.append(this.b);
            sb.append(", pageIndex=");
            return android.taobao.windvane.webview.c.a(sb, this.c, ')');
        }
    }

    @NotNull
    public final Map<String, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1830044589")) {
            return (Map) iSurgeon.surgeon$dispatch("-1830044589", new Object[]{this});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strN = y.N(a.b(), ";", (String) null, (String) null, new l<c, CharSequence>() { // from class: com.aliexpress.android.aesearch.srp.page.UserBehaviorUseCase$buildParams$exposureStr$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final CharSequence invoke(@NotNull UserBehaviorUseCase.c cVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1441891432")) {
                    return (CharSequence) iSurgeon2.surgeon$dispatch("-1441891432", new Object[]{this, cVar});
                }
                kotlin.jvm.internal.i.f(cVar, "it");
                return cVar.b();
            }
        }, 30);
        if (strN.length() > 0) {
            linkedHashMap.put("prePageExposureProducts", strN);
        }
        String strN2 = y.N(b.b(), ";", (String) null, (String) null, new l<c, CharSequence>() { // from class: com.aliexpress.android.aesearch.srp.page.UserBehaviorUseCase$buildParams$clickStr$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final CharSequence invoke(@NotNull UserBehaviorUseCase.c cVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-885516025")) {
                    return (CharSequence) iSurgeon2.surgeon$dispatch("-885516025", new Object[]{this, cVar});
                }
                kotlin.jvm.internal.i.f(cVar, "it");
                return cVar.b();
            }
        }, 30);
        if (strN2.length() > 0) {
            linkedHashMap.put("prePageClickProducts", strN2);
        }
        String strN3 = y.N(c.b(), ";", (String) null, (String) null, new l<b, CharSequence>() { // from class: com.aliexpress.android.aesearch.srp.page.UserBehaviorUseCase$buildParams$p4pStr$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final CharSequence invoke(@NotNull UserBehaviorUseCase.b bVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1163535385")) {
                    return (CharSequence) iSurgeon2.surgeon$dispatch("1163535385", new Object[]{this, bVar});
                }
                kotlin.jvm.internal.i.f(bVar, "it");
                return bVar.d();
            }
        }, 30);
        if (strN3.length() > 0) {
            linkedHashMap.put("prePageP4pProducts", strN3);
        }
        return linkedHashMap;
    }

    @NotNull
    public final Set<String> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1142338067")) {
            return (Set) iSurgeon.surgeon$dispatch("-1142338067", new Object[]{this});
        }
        List<c> listB = b.b();
        ArrayList arrayList = new ArrayList(s.m(listB));
        Iterator<T> it = listB.iterator();
        while (it.hasNext()) {
            arrayList.add(((c) it.next()).a());
        }
        return y.m0(arrayList);
    }

    /* JADX WARN: Type inference failed for: r11v2, types: [com.aliexpress.android.aesearch.srp.page.UserBehaviorUseCase$updateP4pClickStatus$1] */
    public final void c(int i, @NotNull String str, boolean z) {
        final String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "342018")) {
            iSurgeon.surgeon$dispatch("342018", new Object[]{this, str, Integer.valueOf(i), Boolean.valueOf(z)});
            return;
        }
        kotlin.jvm.internal.i.f(str, "productId");
        b.a(new c(i, System.currentTimeMillis(), str));
        a<b> aVar = c;
        if (z) {
            str2 = str;
            aVar.a(new b(str2, System.currentTimeMillis(), i, true));
        } else {
            str2 = str;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-597468917")) {
            iSurgeon2.surgeon$dispatch("-597468917", new Object[]{this, str2});
        } else {
            aVar.c(new l<b, Boolean>() { // from class: com.aliexpress.android.aesearch.srp.page.UserBehaviorUseCase$updateP4pClickStatus$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @NotNull
                public final Boolean invoke(@NotNull UserBehaviorUseCase.b bVar) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-1436120512")) {
                        return (Boolean) iSurgeon3.surgeon$dispatch("-1436120512", new Object[]{this, bVar});
                    }
                    kotlin.jvm.internal.i.f(bVar, "it");
                    return Boolean.valueOf(kotlin.jvm.internal.i.a(bVar.b(), str2) && !bVar.c());
                }
            }, UserBehaviorUseCase$updateP4pClickStatus$2.INSTANCE);
        }
    }

    public final void d(int i, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-462211003")) {
            iSurgeon.surgeon$dispatch("-462211003", new Object[]{this, str, Integer.valueOf(i)});
        } else {
            a.a(new c(i, System.currentTimeMillis(), str));
        }
    }

    public final void e(int i, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "836725021")) {
            iSurgeon.surgeon$dispatch("836725021", new Object[]{this, str, Integer.valueOf(i)});
        } else {
            c.a(new b(str, System.currentTimeMillis(), i, false));
        }
    }
}
