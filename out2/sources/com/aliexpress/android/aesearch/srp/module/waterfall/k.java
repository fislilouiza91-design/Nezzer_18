package com.aliexpress.android.aesearch.srp.module.waterfall;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class k {

    public static final class a extends k {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final List<wx.a> a;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull List<? extends wx.a> list) {
            kotlin.jvm.internal.i.f(list, "cells");
            this.a = list;
        }

        @NotNull
        public final List<wx.a> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "480636289") ? (List) iSurgeon.surgeon$dispatch("480636289", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1423830466")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1423830466", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && kotlin.jvm.internal.i.a(this.a, ((a) obj).a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "942777721") ? ((Integer) iSurgeon.surgeon$dispatch("942777721", new Object[]{this})).intValue() : this.a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1994219605") ? (String) iSurgeon.surgeon$dispatch("-1994219605", new Object[]{this}) : d20.c.a(new StringBuilder("AppendCells(cells="), this.a, ')');
        }
    }

    public static final class b extends k {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final t00.a a;

        @NotNull
        public final String b;

        public b(@NotNull t00.a aVar, @NotNull String str) {
            this.a = aVar;
            this.b = str;
        }

        public static b a(b bVar, String str) {
            t00.a aVar = bVar.a;
            bVar.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1871538967")) {
                return (b) iSurgeon.surgeon$dispatch("1871538967", new Object[]{bVar, aVar, str});
            }
            kotlin.jvm.internal.i.f(aVar, "directModel");
            kotlin.jvm.internal.i.f(str, "keyword");
            return new b(aVar, str);
        }

        @NotNull
        public final t00.a b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "851465163") ? (t00.a) iSurgeon.surgeon$dispatch("851465163", new Object[]{this}) : this.a;
        }

        @NotNull
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-674010630") ? (String) iSurgeon.surgeon$dispatch("-674010630", new Object[]{this}) : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-77274822")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-77274822", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return kotlin.jvm.internal.i.a(this.a, bVar.a) && kotlin.jvm.internal.i.a(this.b, bVar.b);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "121538801") ? ((Integer) iSurgeon.surgeon$dispatch("121538801", new Object[]{this})).intValue() : this.b.hashCode() + (this.a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1283843277")) {
                return (String) iSurgeon.surgeon$dispatch("-1283843277", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("DirectJump(directModel=");
            sb.append(this.a);
            sb.append(", keyword=");
            return z0.b(sb, this.b, ')');
        }
    }

    public static final class d extends k {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final a20.b a;

        public d(@NotNull a20.b bVar) {
            kotlin.jvm.internal.i.f(bVar, "error");
            this.a = bVar;
        }

        @NotNull
        public final a20.b a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2076967528") ? (a20.b) iSurgeon.surgeon$dispatch("2076967528", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2072510951")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("2072510951", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && kotlin.jvm.internal.i.a(this.a, ((d) obj).a);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-603282530") ? ((Integer) iSurgeon.surgeon$dispatch("-603282530", new Object[]{this})).intValue() : this.a.hashCode();
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "935006246")) {
                return (String) iSurgeon.surgeon$dispatch("935006246", new Object[]{this});
            }
            return "RenderError(error=" + this.a + ')';
        }
    }

    public static final class e extends k {
    }

    public static final class c extends k {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final List<wx.a> a;

        @NotNull
        public final List<wx.a> b;

        @NotNull
        public final LinkedHashMap<String, wx.a> c;

        @NotNull
        public final LoadMoreAction d;
        public final boolean e;
        public final boolean f;

        @Nullable
        public final fy.a g;

        @NotNull
        public final LinkedHashMap<String, wx.b> h;

        /* JADX WARN: Multi-variable type inference failed */
        public c(@NotNull List<? extends wx.a> list, @NotNull List<? extends wx.a> list2, @NotNull LinkedHashMap<String, wx.a> linkedHashMap, @NotNull LoadMoreAction loadMoreAction, boolean z, boolean z2, @Nullable fy.a aVar, @NotNull LinkedHashMap<String, wx.b> linkedHashMap2) {
            kotlin.jvm.internal.i.f(list, "cells");
            kotlin.jvm.internal.i.f(list2, "listHeaderCells");
            kotlin.jvm.internal.i.f(linkedHashMap, "floorModels");
            kotlin.jvm.internal.i.f(loadMoreAction, "loadMoreAction");
            kotlin.jvm.internal.i.f(linkedHashMap2, "extraFloorModels");
            this.a = list;
            this.b = list2;
            this.c = linkedHashMap;
            this.d = loadMoreAction;
            this.e = z;
            this.f = z2;
            this.g = aVar;
            this.h = linkedHashMap2;
        }

        public static c a(c cVar) {
            List<wx.a> list = cVar.a;
            List<wx.a> list2 = cVar.b;
            LinkedHashMap<String, wx.a> linkedHashMap = cVar.c;
            LoadMoreAction loadMoreAction = cVar.d;
            boolean z = cVar.e;
            fy.a aVar = cVar.g;
            LinkedHashMap<String, wx.b> linkedHashMap2 = cVar.h;
            cVar.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2009117983")) {
                return (c) iSurgeon.surgeon$dispatch("2009117983", new Object[]{cVar, list, list2, linkedHashMap, loadMoreAction, Boolean.valueOf(z), true, aVar, linkedHashMap2});
            }
            kotlin.jvm.internal.i.f(list, "cells");
            kotlin.jvm.internal.i.f(list2, "listHeaderCells");
            kotlin.jvm.internal.i.f(linkedHashMap, "floorModels");
            kotlin.jvm.internal.i.f(loadMoreAction, "loadMoreAction");
            kotlin.jvm.internal.i.f(linkedHashMap2, "extraFloorModels");
            return new c((List<? extends wx.a>) list, (List<? extends wx.a>) list2, linkedHashMap, loadMoreAction, z, true, aVar, linkedHashMap2);
        }

        @NotNull
        public final List<wx.a> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-124811726") ? (List) iSurgeon.surgeon$dispatch("-124811726", new Object[]{this}) : this.a;
        }

        @NotNull
        public final LinkedHashMap<String, wx.b> c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "9304282") ? (LinkedHashMap) iSurgeon.surgeon$dispatch("9304282", new Object[]{this}) : this.h;
        }

        @NotNull
        public final LinkedHashMap<String, wx.a> d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1834338412") ? (LinkedHashMap) iSurgeon.surgeon$dispatch("1834338412", new Object[]{this}) : this.c;
        }

        @NotNull
        public final List<wx.a> e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-986908121") ? (List) iSurgeon.surgeon$dispatch("-986908121", new Object[]{this}) : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-165188815")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-165188815", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof c) {
                    c cVar = (c) obj;
                    if (kotlin.jvm.internal.i.a(this.a, cVar.a) && kotlin.jvm.internal.i.a(this.b, cVar.b) && kotlin.jvm.internal.i.a(this.c, cVar.c) && this.d == cVar.d && this.e == cVar.e && this.f == cVar.f && kotlin.jvm.internal.i.a(this.g, cVar.g) && kotlin.jvm.internal.i.a(this.h, cVar.h)) {
                    }
                }
                return false;
            }
            return true;
        }

        @NotNull
        public final LoadMoreAction f() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1616358565") ? (LoadMoreAction) iSurgeon.surgeon$dispatch("1616358565", new Object[]{this}) : this.d;
        }

        @Nullable
        public final fy.a g() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-675488297") ? (fy.a) iSurgeon.surgeon$dispatch("-675488297", new Object[]{this}) : this.g;
        }

        public final boolean h() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2010436951") ? ((Boolean) iSurgeon.surgeon$dispatch("-2010436951", new Object[]{this})).booleanValue() : this.e;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r4v10 */
        /* JADX WARN: Type inference failed for: r4v7, types: [int] */
        /* JADX WARN: Type inference failed for: r4v9 */
        public final int hashCode() {
            ?? r4;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1448484632")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1448484632", new Object[]{this})).intValue();
            }
            int iHashCode = (this.d.hashCode() + ((this.c.hashCode() + android.taobao.windvane.embed.a.b(this.a.hashCode() * 31, 31, this.b)) * 31)) * 31;
            boolean z = this.e;
            if (z) {
                r4 = z;
                r4 = 1;
            }
            r4 = z;
            int i = (iHashCode + r4) * 31;
            boolean z2 = this.f;
            int i2 = (i + (z2 ? 1 : z2)) * 31;
            fy.a aVar = this.g;
            return this.h.hashCode() + ((i2 + (aVar != null ? aVar.hashCode() : 0)) * 31);
        }

        public final boolean i() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1724287338") ? ((Boolean) iSurgeon.surgeon$dispatch("1724287338", new Object[]{this})).booleanValue() : this.f;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "285790236")) {
                return (String) iSurgeon.surgeon$dispatch("285790236", new Object[]{this});
            }
            return "RenderData(cells=" + this.a + ", listHeaderCells=" + this.b + ", floorModels=" + this.c + ", loadMoreAction=" + this.d + ", isFirstPage=" + this.e + ", isStream=" + this.f + ", pageData=" + this.g + ", extraFloorModels=" + this.h + ')';
        }

        public c(List list, List list2, LinkedHashMap linkedHashMap, LoadMoreAction loadMoreAction, boolean z, fy.a aVar, LinkedHashMap linkedHashMap2, int i) {
            this((List<? extends wx.a>) list, (List<? extends wx.a>) ((i & 2) != 0 ? EmptyList.INSTANCE : list2), (LinkedHashMap<String, wx.a>) linkedHashMap, loadMoreAction, z, false, aVar, (LinkedHashMap<String, wx.b>) ((i & 128) != 0 ? new LinkedHashMap() : linkedHashMap2));
        }
    }
}
