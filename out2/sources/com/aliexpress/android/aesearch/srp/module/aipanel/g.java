package com.aliexpress.android.aesearch.srp.module.aipanel;

import android.taobao.windvane.extra.uc.m;
import com.alibaba.aliexpresshd.home.ui.j;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z10.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class g {

    public static final class a extends g {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @NotNull
        public final i b;

        @NotNull
        public final Map<String, String> c;

        public a(@NotNull String str, @NotNull Map map, @NotNull i iVar) {
            kotlin.jvm.internal.i.f(iVar, "searchParams");
            kotlin.jvm.internal.i.f(map, "clickParams");
            this.a = str;
            this.b = iVar;
            this.c = map;
        }

        @NotNull
        public final Map<String, String> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1561745728") ? (Map) iSurgeon.surgeon$dispatch("-1561745728", new Object[]{this}) : this.c;
        }

        @NotNull
        public final i b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1694988169") ? (i) iSurgeon.surgeon$dispatch("1694988169", new Object[]{this}) : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1109726084")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1109726084", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.i.a(this.a, aVar.a) && kotlin.jvm.internal.i.a(this.b, aVar.b) && kotlin.jvm.internal.i.a(this.c, aVar.c);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "632327995") ? ((Integer) iSurgeon.surgeon$dispatch("632327995", new Object[]{this})).intValue() : this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1153446441")) {
                return (String) iSurgeon.surgeon$dispatch("1153446441", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("Deselected(term=");
            sb.append(this.a);
            sb.append(", searchParams=");
            sb.append(this.b);
            sb.append(", clickParams=");
            return m.b(sb, this.c, ')');
        }
    }

    public static final class b extends g {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @Nullable
        public final String b;

        @Nullable
        public final i c;

        @NotNull
        public final Map<String, String> d;

        @Nullable
        public final Map<String, String> e;

        public b(@NotNull String str, @Nullable String str2, @Nullable i iVar, @NotNull Map<String, String> map, @Nullable Map<String, String> map2) {
            kotlin.jvm.internal.i.f(map, "clickParams");
            this.a = str;
            this.b = str2;
            this.c = iVar;
            this.d = map;
            this.e = map2;
        }

        @NotNull
        public final Map<String, String> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1601732833") ? (Map) iSurgeon.surgeon$dispatch("1601732833", new Object[]{this}) : this.d;
        }

        @Nullable
        public final Map<String, String> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-244411784") ? (Map) iSurgeon.surgeon$dispatch("-244411784", new Object[]{this}) : this.e;
        }

        @Nullable
        public final i c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1550647850") ? (i) iSurgeon.surgeon$dispatch("1550647850", new Object[]{this}) : this.c;
        }

        @NotNull
        public final String d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1483077092") ? (String) iSurgeon.surgeon$dispatch("-1483077092", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1246747099")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1246747099", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return kotlin.jvm.internal.i.a(this.a, bVar.a) && kotlin.jvm.internal.i.a(this.b, bVar.b) && kotlin.jvm.internal.i.a(this.c, bVar.c) && kotlin.jvm.internal.i.a(this.d, bVar.d) && kotlin.jvm.internal.i.a(this.e, bVar.e);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-506526756")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-506526756", new Object[]{this})).intValue();
            }
            int iHashCode = this.a.hashCode() * 31;
            String str = this.b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            i iVar = this.c;
            int iB = j.b((iHashCode2 + (iVar == null ? 0 : iVar.hashCode())) * 31, 31, this.d);
            Map<String, String> map = this.e;
            return iB + (map != null ? map.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1117221800")) {
                return (String) iSurgeon.surgeon$dispatch("1117221800", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("Selected(term=");
            sb.append(this.a);
            sb.append(", previousTerm=");
            sb.append(this.b);
            sb.append(", searchParams=");
            sb.append(this.c);
            sb.append(", clickParams=");
            sb.append(this.d);
            sb.append(", previousClickParams=");
            return m.b(sb, this.e, ')');
        }
    }
}
