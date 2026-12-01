package com.aliexpress.component.ahe.view.ai;

import aa0.z0;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import bc0.j;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kotlin.l;
import o6.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0002\u001b\u001cB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0015\u001a\u00020\f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u000f¢\u0006\u0004\b\u0018\u0010\u0012J\u000f\u0010\u0019\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/aliexpress/component/ahe/view/ai/CountdownView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/ahe/android/hybridengine/widget/AHEWidgetNode;", "node", "Lkotlin/l;", "setWidgetNode", "(Lcom/ahe/android/hybridengine/widget/AHEWidgetNode;)V", "Lcom/aliexpress/component/ahe/view/ai/CountdownView$b;", "renderConfig", "render", "(Lcom/aliexpress/component/ahe/view/ai/CountdownView$b;)V", "Lkotlin/Function0;", "onComplete", "setOnComplete", "(Lkv1/a;)V", ManifestProperty.FetchType.CONFIG, "showEndText", "onDetachedFromWindow", "()V", "a", "b", "component_ahe_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CountdownView extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public com.aliexpress.component.ahe.view.ai.b a;

    @Nullable
    public b b;

    @NotNull
    public final LinkedHashMap c;

    @NotNull
    public final ArrayList d;
    public boolean e;

    @Nullable
    public TextView f;

    @Nullable
    public kv1.a<l> g;

    @Nullable
    public AHEWidgetNode h;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final int i;
        public final int j;
        public final int k;
        public final int l;
        public final int m;
        public final int n;

        @Nullable
        public final AHEWidgetNode.d o;
        public final int p;
        public final int q;
        public final int r;
        public final int s;
        public final int t;
        public final int u;
        public final int v;
        public final int w;

        @NotNull
        public final String x;

        public a() {
            this(0);
        }

        @Nullable
        public final AHEWidgetNode.d a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1899972841") ? (AHEWidgetNode.d) iSurgeon.surgeon$dispatch("1899972841", new Object[]{this}) : this.o;
        }

        public final int b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "293305269") ? ((Integer) iSurgeon.surgeon$dispatch("293305269", new Object[]{this})).intValue() : this.p;
        }

        public final int c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1856408682") ? ((Integer) iSurgeon.surgeon$dispatch("-1856408682", new Object[]{this})).intValue() : this.v;
        }

        public final int d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "426575219") ? ((Integer) iSurgeon.surgeon$dispatch("426575219", new Object[]{this})).intValue() : this.w;
        }

        public final int e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-240144973") ? ((Integer) iSurgeon.surgeon$dispatch("-240144973", new Object[]{this})).intValue() : this.s;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1123274242")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1123274242", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.a == aVar.a && this.b == aVar.b && this.c == aVar.c && this.d == aVar.d && this.e == aVar.e && this.f == aVar.f && this.g == aVar.g && this.h == aVar.h && this.i == aVar.i && this.j == aVar.j && this.k == aVar.k && this.l == aVar.l && this.m == aVar.m && this.n == aVar.n && i.a(this.o, aVar.o) && this.p == aVar.p && this.q == aVar.q && this.r == aVar.r && this.s == aVar.s && this.t == aVar.t && this.u == aVar.u && this.v == aVar.v && this.w == aVar.w && i.a(this.x, aVar.x);
        }

        public final int f() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1908378459") ? ((Integer) iSurgeon.surgeon$dispatch("-1908378459", new Object[]{this})).intValue() : this.r;
        }

        public final int g() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-685320056") ? ((Integer) iSurgeon.surgeon$dispatch("-685320056", new Object[]{this})).intValue() : this.t;
        }

        public final int h() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1924383039") ? ((Integer) iSurgeon.surgeon$dispatch("-1924383039", new Object[]{this})).intValue() : this.u;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-997194311")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-997194311", new Object[]{this})).intValue();
            }
            int i = ((((((((((((((((((((((((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31) + this.i) * 31) + this.j) * 31) + this.k) * 31) + this.l) * 31) + this.m) * 31) + this.n) * 31;
            AHEWidgetNode.d dVar = this.o;
            return this.x.hashCode() + ((((((((((((((((((i + (dVar != null ? dVar.hashCode() : 0)) * 31) + this.p) * 31) + this.q) * 31) + this.r) * 31) + this.s) * 31) + this.t) * 31) + this.u) * 31) + this.v) * 31) + this.w) * 31);
        }

        public final int i() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-998444944") ? ((Integer) iSurgeon.surgeon$dispatch("-998444944", new Object[]{this})).intValue() : this.q;
        }

        public final int j() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1533109529") ? ((Integer) iSurgeon.surgeon$dispatch("-1533109529", new Object[]{this})).intValue() : this.l;
        }

        @NotNull
        public final String k() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2116577504") ? (String) iSurgeon.surgeon$dispatch("-2116577504", new Object[]{this}) : this.x;
        }

        public final int l() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-281700490") ? ((Integer) iSurgeon.surgeon$dispatch("-281700490", new Object[]{this})).intValue() : this.k;
        }

        public final int m() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "763485663") ? ((Integer) iSurgeon.surgeon$dispatch("763485663", new Object[]{this})).intValue() : this.m;
        }

        public final int n() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "419123039") ? ((Integer) iSurgeon.surgeon$dispatch("419123039", new Object[]{this})).intValue() : this.b;
        }

        public final int o() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2071936845") ? ((Integer) iSurgeon.surgeon$dispatch("2071936845", new Object[]{this})).intValue() : this.j;
        }

        public final int p() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1163384817") ? ((Integer) iSurgeon.surgeon$dispatch("1163384817", new Object[]{this})).intValue() : this.h;
        }

        public final int q() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1447992356") ? ((Integer) iSurgeon.surgeon$dispatch("-1447992356", new Object[]{this})).intValue() : this.i;
        }

        public final int r() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "137474563") ? ((Integer) iSurgeon.surgeon$dispatch("137474563", new Object[]{this})).intValue() : this.g;
        }

        public final int s() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1285038066") ? ((Integer) iSurgeon.surgeon$dispatch("-1285038066", new Object[]{this})).intValue() : this.f;
        }

        public final int t() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1463569166") ? ((Integer) iSurgeon.surgeon$dispatch("-1463569166", new Object[]{this})).intValue() : this.d;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1573439339")) {
                return (String) iSurgeon.surgeon$dispatch("1573439339", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("ItemStyle(width=");
            sb.append(this.a);
            sb.append(", height=");
            sb.append(this.b);
            sb.append(", paddingTop=");
            sb.append(this.c);
            sb.append(", paddingLeft=");
            sb.append(this.d);
            sb.append(", paddingRight=");
            sb.append(this.e);
            sb.append(", paddingBottom=");
            sb.append(this.f);
            sb.append(", marginTop=");
            sb.append(this.g);
            sb.append(", marginLeft=");
            sb.append(this.h);
            sb.append(", marginRight=");
            sb.append(this.i);
            sb.append(", marginBottom=");
            sb.append(this.j);
            sb.append(", fontSize=");
            sb.append(this.k);
            sb.append(", color=");
            sb.append(this.l);
            sb.append(", fontWeight=");
            sb.append(this.m);
            sb.append(", textDecorationLine=");
            sb.append(this.n);
            sb.append(", background=");
            sb.append(this.o);
            sb.append(", backgroundColor=");
            sb.append(this.p);
            sb.append(", borderWidth=");
            sb.append(this.q);
            sb.append(", borderStyle=");
            sb.append(this.r);
            sb.append(", borderColor=");
            sb.append(this.s);
            sb.append(", borderTopLeftRadius=");
            sb.append(this.t);
            sb.append(", borderTopRightRadius=");
            sb.append(this.u);
            sb.append(", borderBottomLeftRadius=");
            sb.append(this.v);
            sb.append(", borderBottomRightRadius=");
            sb.append(this.w);
            sb.append(", fontFamily=");
            return z0.b(sb, this.x, ')');
        }

        public final int u() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1279187205") ? ((Integer) iSurgeon.surgeon$dispatch("-1279187205", new Object[]{this})).intValue() : this.e;
        }

        public final int v() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2025475870") ? ((Integer) iSurgeon.surgeon$dispatch("-2025475870", new Object[]{this})).intValue() : this.c;
        }

        public final int w() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "330295285") ? ((Integer) iSurgeon.surgeon$dispatch("330295285", new Object[]{this})).intValue() : this.n;
        }

        public final int x() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2003557796") ? ((Integer) iSurgeon.surgeon$dispatch("2003557796", new Object[]{this})).intValue() : this.a;
        }

        public /* synthetic */ a(int i) {
            this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0, 0, 0, 0, 0, 0, 0, 0, "regular");
        }

        public a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i11, int i12, int i13, int i14, int i15, @Nullable AHEWidgetNode.d dVar, int i16, int i17, int i18, int i19, int i21, int i22, int i23, int i24, @NotNull String str) {
            i.f(str, "fontFamily");
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
            this.e = i5;
            this.f = i6;
            this.g = i7;
            this.h = i8;
            this.i = i9;
            this.j = i11;
            this.k = i12;
            this.l = i13;
            this.m = i14;
            this.n = i15;
            this.o = dVar;
            this.p = i16;
            this.q = i17;
            this.r = i18;
            this.s = i19;
            this.t = i21;
            this.u = i22;
            this.v = i23;
            this.w = i24;
            this.x = str;
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final long a;
        public final long b;

        @Nullable
        public final String c;

        @NotNull
        public final a d;

        @NotNull
        public final a e;

        @NotNull
        public final a f;

        @Nullable
        public final String g;

        @Nullable
        public final String h;

        @Nullable
        public final Integer i;

        public static final class a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public long a;

            @NotNull
            public a d;

            @NotNull
            public a e;

            @NotNull
            public a f;

            @Nullable
            public String g;

            @Nullable
            public String h;
            public long b = -1;

            @Nullable
            public String c = "hh:mm:ss";
            public int i = 15;

            public a() {
                int i = 0;
                this.d = new a(i);
                this.e = new a(i);
                this.f = new a(i);
            }

            @NotNull
            public final b a() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "61376606") ? (b) iSurgeon.surgeon$dispatch("61376606", new Object[]{this}) : new b(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, Integer.valueOf(this.i));
            }

            @NotNull
            public final a b(long j) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1572481624")) {
                    return (a) iSurgeon.surgeon$dispatch("1572481624", new Object[]{this, Long.valueOf(j)});
                }
                this.b = j;
                return this;
            }

            @NotNull
            public final a c(@NotNull String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-595085405")) {
                    return (a) iSurgeon.surgeon$dispatch("-595085405", new Object[]{this, str});
                }
                i.f(str, "endText");
                this.h = str;
                return this;
            }

            @NotNull
            public final void d(@NotNull String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-156866938")) {
                } else {
                    i.f(str, "format");
                    this.c = str;
                }
            }

            @NotNull
            public final void e(@NotNull String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-165335010")) {
                } else {
                    i.f(str, "prefixText");
                    this.g = str;
                }
            }

            @NotNull
            public final void f(int i) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1429385955")) {
                } else {
                    this.i = i;
                }
            }

            @NotNull
            public final a g(long j) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "178665155")) {
                    return (a) iSurgeon.surgeon$dispatch("178665155", new Object[]{this, Long.valueOf(j)});
                }
                this.a = j;
                return this;
            }

            @NotNull
            public final a h(@NotNull a aVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1456118575")) {
                    return (a) iSurgeon.surgeon$dispatch("-1456118575", new Object[]{this, aVar});
                }
                i.f(aVar, "endStyle");
                this.f = aVar;
                return this;
            }

            @NotNull
            public final a i(@NotNull a aVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "2134999659")) {
                    return (a) iSurgeon.surgeon$dispatch("2134999659", new Object[]{this, aVar});
                }
                i.f(aVar, "itemStyle");
                this.d = aVar;
                return this;
            }

            @NotNull
            public final a j(@NotNull a aVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-992782064")) {
                    return (a) iSurgeon.surgeon$dispatch("-992782064", new Object[]{this, aVar});
                }
                i.f(aVar, "splitStyle");
                this.e = aVar;
                return this;
            }
        }

        public b(long j, long j2, @Nullable String str, @NotNull a aVar, @NotNull a aVar2, @NotNull a aVar3, @Nullable String str2, @Nullable String str3, @Nullable Integer num) {
            i.f(aVar, "itemStyle");
            i.f(aVar2, "splitStyle");
            i.f(aVar3, "endStyle");
            this.a = j;
            this.b = j2;
            this.c = str;
            this.d = aVar;
            this.e = aVar2;
            this.f = aVar3;
            this.g = str2;
            this.h = str3;
            this.i = num;
        }

        public final long a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "931252186") ? ((Long) iSurgeon.surgeon$dispatch("931252186", new Object[]{this})).longValue() : this.b;
        }

        @NotNull
        public final a b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1585265353") ? (a) iSurgeon.surgeon$dispatch("-1585265353", new Object[]{this}) : this.f;
        }

        @Nullable
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1175702945") ? (String) iSurgeon.surgeon$dispatch("1175702945", new Object[]{this}) : this.h;
        }

        @Nullable
        public final String d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1239418708") ? (String) iSurgeon.surgeon$dispatch("1239418708", new Object[]{this}) : this.c;
        }

        @NotNull
        public final a e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1523250917") ? (a) iSurgeon.surgeon$dispatch("-1523250917", new Object[]{this}) : this.d;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1714896850")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1714896850", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.a == bVar.a && this.b == bVar.b && i.a(this.c, bVar.c) && i.a(this.d, bVar.d) && i.a(this.e, bVar.e) && i.a(this.f, bVar.f) && i.a(this.g, bVar.g) && i.a(this.h, bVar.h) && i.a(this.i, bVar.i);
        }

        @Nullable
        public final String f() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-698317508") ? (String) iSurgeon.surgeon$dispatch("-698317508", new Object[]{this}) : this.g;
        }

        @Nullable
        public final Integer g() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1925087363") ? (Integer) iSurgeon.surgeon$dispatch("-1925087363", new Object[]{this}) : this.i;
        }

        @NotNull
        public final a h() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2006409768") ? (a) iSurgeon.surgeon$dispatch("-2006409768", new Object[]{this}) : this.e;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "940644233")) {
                return ((Integer) iSurgeon.surgeon$dispatch("940644233", new Object[]{this})).intValue();
            }
            long j = this.a;
            long j2 = this.b;
            int i = ((((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
            String str = this.c;
            int iHashCode = (this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((i + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31)) * 31;
            String str2 = this.g;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.h;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Integer num = this.i;
            return iHashCode3 + (num != null ? num.hashCode() : 0);
        }

        public final long i() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "528636197") ? ((Long) iSurgeon.surgeon$dispatch("528636197", new Object[]{this})).longValue() : this.a;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1561096293")) {
                return (String) iSurgeon.surgeon$dispatch("-1561096293", new Object[]{this});
            }
            return "RenderConfig(timestamp=" + this.a + ", currentTimestamp=" + this.b + ", format=" + ((Object) this.c) + ", itemStyle=" + this.d + ", splitStyle=" + this.e + ", endStyle=" + this.f + ", prefixText=" + ((Object) this.g) + ", endText=" + ((Object) this.h) + ", splitDays=" + this.i + ')';
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CountdownView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        i.f(context, "context");
    }

    public static final void access$updateTimeDisplay(CountdownView countdownView, long j) {
        countdownView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1180742015")) {
            iSurgeon.surgeon$dispatch("-1180742015", new Object[]{countdownView, Long.valueOf(j)});
            return;
        }
        long j2 = j / ((long) SecExceptionCode.SEC_ERROR_ATLAS_ENC);
        long j3 = 86400;
        long j4 = j2 / j3;
        long j5 = 3600;
        long j6 = (j2 % j3) / j5;
        long j7 = 60;
        long j8 = (j2 % j5) / j7;
        long j9 = j2 % j7;
        LinkedHashMap linkedHashMap = countdownView.c;
        TextView textView = (TextView) linkedHashMap.get("dd");
        if (textView != null) {
            textView.setText(String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(j4)}, 1)));
        }
        TextView textView2 = (TextView) linkedHashMap.get("hh");
        if (textView2 != null) {
            textView2.setText(String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(j6)}, 1)));
        }
        TextView textView3 = (TextView) linkedHashMap.get("mm");
        if (textView3 != null) {
            textView3.setText(String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(j8)}, 1)));
        }
        TextView textView4 = (TextView) linkedHashMap.get("ss");
        if (textView4 == null) {
            return;
        }
        textView4.setText(String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(j9)}, 1)));
    }

    public void _$_clearFindViewByIdCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1127569136")) {
            iSurgeon.surgeon$dispatch("1127569136", new Object[]{this});
        }
    }

    public final void a(String str, a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1941848139")) {
            iSurgeon.surgeon$dispatch("-1941848139", new Object[]{this, str, aVar});
            return;
        }
        TextView textView = new TextView(getContext());
        textView.setIncludeFontPadding(false);
        textView.setText("00");
        b(textView, aVar);
        this.c.put(str, textView);
        addView(textView);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void b(TextView textView, a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1280506182")) {
            iSurgeon.surgeon$dispatch("-1280506182", new Object[]{this, textView, aVar});
            return;
        }
        if (aVar.l() > 0) {
            textView.setTextSize(0, aVar.l());
        } else {
            textView.setTextSize(1, 15.0f);
        }
        int iJ = aVar.j();
        int iE = AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR;
        textView.setTextColor(iJ != 0 ? aVar.j() : AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR);
        int iW = aVar.w();
        if (iW == 0) {
            textView.setPaintFlags(textView.getPaintFlags() & (-25));
        } else if (iW != 1) {
            textView.setPaintFlags(textView.getPaintFlags() | 16);
        } else {
            textView.setPaintFlags(textView.getPaintFlags() | 8);
        }
        textView.setPadding(aVar.t(), aVar.v(), aVar.u(), aVar.s());
        if (aVar.a() != null || aVar.b() != 0 || aVar.i() > 0 || aVar.g() > 0 || aVar.h() > 0 || aVar.c() > 0 || aVar.d() > 0) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            if (aVar.a() != null) {
                if (aVar.a().a() == 0) {
                    gradientDrawable.setOrientation(aVar.a().c());
                    gradientDrawable.setColors(aVar.a().b());
                }
            } else if (aVar.b() != 0) {
                gradientDrawable.setColor(aVar.b());
            }
            gradientDrawable.setCornerRadii(new float[]{aVar.g(), aVar.g(), aVar.h(), aVar.h(), aVar.d(), aVar.d(), aVar.c(), aVar.c()});
            int i = aVar.i();
            float fB = d.b(6.0f, AHEngine.p());
            float fB2 = d.b(4.0f, AHEngine.p());
            if (i > 0) {
                if (aVar.e() != 0) {
                    iE = aVar.e();
                }
                gradientDrawable.setStroke(i, iE);
                if (aVar.f() == 1) {
                    gradientDrawable.setStroke(i, iE, fB, fB2);
                }
            }
            textView.setBackground(gradientDrawable);
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(aVar.x() > 0 ? aVar.x() : -2, aVar.n() > 0 ? aVar.n() : -2);
        layoutParams.setMargins(aVar.p(), aVar.r(), aVar.q(), aVar.o());
        textView.setLayoutParams(layoutParams);
        textView.setGravity(17);
        if (aVar.k().length() > 0) {
            j jVar = j.a;
            Context context = getContext();
            i.e(context, "context");
            textView.setTypeface(jVar.a(context, aVar.m(), aVar.k()));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1334265456")) {
            iSurgeon.surgeon$dispatch("1334265456", new Object[]{this});
            return;
        }
        super.onDetachedFromWindow();
        com.aliexpress.component.ahe.view.ai.b bVar = this.a;
        if (bVar == null) {
            return;
        }
        bVar.cancel();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0048  */
    /* JADX WARN: Code duplicated, block: B:153:0x02ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:0x029b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:0x0289 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x0293 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x02a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x02ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x02d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:0x02c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x0272 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x02b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x02b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x026e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x026a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x02b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x015f  */
    /* JADX WARN: Code duplicated, block: B:68:0x0179  */
    /* JADX WARN: Code duplicated, block: B:70:0x017c  */
    /* JADX WARN: Code duplicated, block: B:72:0x018e  */
    /* JADX WARN: Code duplicated, block: B:73:0x019a  */
    /* JADX WARN: Code duplicated, block: B:76:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:79:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:83:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:85:0x021d  */
    /* JADX WARN: Code duplicated, block: B:87:0x0223  */
    /* JADX WARN: Code duplicated, block: B:89:0x0229  */
    /* JADX WARN: Code duplicated, block: B:93:0x0248  */
    /* JADX WARN: Code duplicated, block: B:97:0x025c  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void render(@NotNull b renderConfig) {
        boolean zBooleanValue;
        String strF;
        boolean z;
        ISurgeon iSurgeon;
        String strD;
        ArrayList<String> arrayList;
        StringBuilder sb;
        int length;
        int i;
        long j;
        int iHashCode;
        a aVarH;
        ISurgeon iSurgeon2;
        char cCharAt;
        String strF2;
        a aVarE;
        ISurgeon iSurgeon3;
        boolean zBooleanValue2;
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "111255559")) {
            iSurgeon4.surgeon$dispatch("111255559", new Object[]{this, renderConfig});
            return;
        }
        i.f(renderConfig, "renderConfig");
        this.b = renderConfig;
        ISurgeon iSurgeon5 = $surgeonFlag;
        long j2 = -1;
        if (InstrumentAPI.support(iSurgeon5, "289809691")) {
            zBooleanValue = ((Boolean) iSurgeon5.surgeon$dispatch("289809691", new Object[]{this, renderConfig})).booleanValue();
        } else if (renderConfig.g() != null) {
            long jI = (renderConfig.i() - (renderConfig.a() == -1 ? pm0.b.c() : renderConfig.a())) / ((long) 86400000);
            Integer numG = renderConfig.g();
            if (jI > (numG == null ? null : Long.valueOf(numG.intValue())).longValue()) {
                zBooleanValue = true;
            } else {
                zBooleanValue = false;
            }
        } else {
            zBooleanValue = false;
        }
        if (zBooleanValue) {
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "-1532446326")) {
                iSurgeon6.surgeon$dispatch("-1532446326", new Object[]{this, renderConfig});
                return;
            }
            TextView textView = new TextView(getContext());
            textView.setIncludeFontPadding(false);
            textView.setText(pm0.b.a(getContext(), renderConfig.i()));
            b(textView, renderConfig.e());
            addView(textView);
            return;
        }
        boolean z2 = this.e;
        LinkedHashMap linkedHashMap = this.c;
        ArrayList arrayList2 = this.d;
        if (z2) {
            ISurgeon iSurgeon7 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon7, "-1773706550")) {
                zBooleanValue2 = ((Boolean) iSurgeon7.surgeon$dispatch("-1773706550", new Object[]{this, renderConfig})).booleanValue();
            } else {
                b bVar = this.b;
                zBooleanValue2 = (bVar != null && i.a(bVar.d(), renderConfig.d()) && i.a(bVar.f(), renderConfig.f())) ? false : true;
            }
            if (zBooleanValue2) {
                removeAllViews();
                linkedHashMap.clear();
                arrayList2.clear();
                this.f = null;
                strF = renderConfig.f();
                if (strF != null || strF.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    strF2 = renderConfig.f();
                    aVarE = renderConfig.e();
                    iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-2093669945")) {
                        iSurgeon3.surgeon$dispatch("-2093669945", new Object[]{this, strF2, aVarE});
                    } else {
                        TextView textView2 = new TextView(getContext());
                        textView2.setIncludeFontPadding(false);
                        textView2.setText(strF2);
                        b(textView2, aVarE);
                        this.f = textView2;
                        addView(textView2);
                    }
                }
                iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "681275554")) {
                    iSurgeon.surgeon$dispatch("681275554", new Object[]{this, renderConfig});
                    j = -1;
                } else {
                    strD = renderConfig.d();
                    if (strD == null) {
                        strD = "hh:mm:ss";
                    }
                    arrayList = new ArrayList();
                    sb = new StringBuilder();
                    length = strD.length();
                    i = 0;
                    while (i < length) {
                        cCharAt = strD.charAt(i);
                        i++;
                        long j3 = j2;
                        if (r.g(new Character[]{'d', 'h', 'm', 's'}).contains(Character.valueOf(cCharAt))) {
                            sb.append(cCharAt);
                        } else {
                            if (sb.length() > 0) {
                                String string = sb.toString();
                                i.e(string, "currentPart.toString()");
                                arrayList.add(string);
                                sb = new StringBuilder();
                            }
                            arrayList.add(String.valueOf(cCharAt));
                        }
                        j2 = j3;
                    }
                    j = j2;
                    if (sb.length() > 0) {
                        String string2 = sb.toString();
                        i.e(string2, "currentPart.toString()");
                        arrayList.add(string2);
                    }
                    for (String str : arrayList) {
                        iHashCode = str.hashCode();
                        if (iHashCode != 3200) {
                            if (iHashCode != 3328) {
                                if (iHashCode != 3488) {
                                    if (iHashCode == 3680 && str.equals("ss")) {
                                        a("ss", renderConfig.e());
                                    } else {
                                        aVarH = renderConfig.h();
                                        iSurgeon2 = $surgeonFlag;
                                        if (InstrumentAPI.support(iSurgeon2, "-1959626067")) {
                                            iSurgeon2.surgeon$dispatch("-1959626067", new Object[]{this, str, aVarH});
                                        } else {
                                            TextView textView3 = new TextView(getContext());
                                            textView3.setIncludeFontPadding(false);
                                            textView3.setText(str);
                                            b(textView3, aVarH);
                                            arrayList2.add(textView3);
                                            addView(textView3);
                                        }
                                    }
                                } else if (str.equals("mm")) {
                                    a("mm", renderConfig.e());
                                } else {
                                    aVarH = renderConfig.h();
                                    iSurgeon2 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon2, "-1959626067")) {
                                        iSurgeon2.surgeon$dispatch("-1959626067", new Object[]{this, str, aVarH});
                                    } else {
                                        TextView textView4 = new TextView(getContext());
                                        textView4.setIncludeFontPadding(false);
                                        textView4.setText(str);
                                        b(textView4, aVarH);
                                        arrayList2.add(textView4);
                                        addView(textView4);
                                    }
                                }
                            } else if (str.equals("hh")) {
                                a("hh", renderConfig.e());
                            } else {
                                aVarH = renderConfig.h();
                                iSurgeon2 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon2, "-1959626067")) {
                                    iSurgeon2.surgeon$dispatch("-1959626067", new Object[]{this, str, aVarH});
                                } else {
                                    TextView textView5 = new TextView(getContext());
                                    textView5.setIncludeFontPadding(false);
                                    textView5.setText(str);
                                    b(textView5, aVarH);
                                    arrayList2.add(textView5);
                                    addView(textView5);
                                }
                            }
                        } else if (str.equals("dd")) {
                            a("dd", renderConfig.e());
                        } else {
                            aVarH = renderConfig.h();
                            iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "-1959626067")) {
                                iSurgeon2.surgeon$dispatch("-1959626067", new Object[]{this, str, aVarH});
                            } else {
                                TextView textView6 = new TextView(getContext());
                                textView6.setIncludeFontPadding(false);
                                textView6.setText(str);
                                b(textView6, aVarH);
                                arrayList2.add(textView6);
                                addView(textView6);
                            }
                        }
                    }
                }
                this.e = true;
            } else {
                ISurgeon iSurgeon8 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon8, "-368144259")) {
                    iSurgeon8.surgeon$dispatch("-368144259", new Object[]{this, renderConfig});
                } else {
                    TextView textView7 = this.f;
                    if (textView7 != null) {
                        b(textView7, renderConfig.e());
                    }
                    Iterator it = linkedHashMap.values().iterator();
                    while (it.hasNext()) {
                        b((TextView) it.next(), renderConfig.e());
                    }
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        b((TextView) it2.next(), renderConfig.h());
                    }
                }
                j = -1;
            }
        } else {
            removeAllViews();
            linkedHashMap.clear();
            arrayList2.clear();
            this.f = null;
            strF = renderConfig.f();
            if (strF != null) {
                z = true;
            } else {
                z = true;
            }
            if (!z) {
                strF2 = renderConfig.f();
                aVarE = renderConfig.e();
                iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-2093669945")) {
                    iSurgeon3.surgeon$dispatch("-2093669945", new Object[]{this, strF2, aVarE});
                } else {
                    TextView textView8 = new TextView(getContext());
                    textView8.setIncludeFontPadding(false);
                    textView8.setText(strF2);
                    b(textView8, aVarE);
                    this.f = textView8;
                    addView(textView8);
                }
            }
            iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "681275554")) {
                iSurgeon.surgeon$dispatch("681275554", new Object[]{this, renderConfig});
                j = -1;
            } else {
                strD = renderConfig.d();
                if (strD == null) {
                    strD = "hh:mm:ss";
                }
                arrayList = new ArrayList();
                sb = new StringBuilder();
                length = strD.length();
                i = 0;
                while (i < length) {
                    cCharAt = strD.charAt(i);
                    i++;
                    long j4 = j2;
                    if (r.g(new Character[]{'d', 'h', 'm', 's'}).contains(Character.valueOf(cCharAt))) {
                        sb.append(cCharAt);
                    } else {
                        if (sb.length() > 0) {
                            String string3 = sb.toString();
                            i.e(string3, "currentPart.toString()");
                            arrayList.add(string3);
                            sb = new StringBuilder();
                        }
                        arrayList.add(String.valueOf(cCharAt));
                    }
                    j2 = j4;
                }
                j = j2;
                if (sb.length() > 0) {
                    String string4 = sb.toString();
                    i.e(string4, "currentPart.toString()");
                    arrayList.add(string4);
                }
                while (r6.hasNext()) {
                    iHashCode = str.hashCode();
                    if (iHashCode != 3200) {
                        if (iHashCode != 3328) {
                            if (iHashCode != 3488) {
                                if (iHashCode == 3680) {
                                    a("ss", renderConfig.e());
                                }
                                aVarH = renderConfig.h();
                                iSurgeon2 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon2, "-1959626067")) {
                                    iSurgeon2.surgeon$dispatch("-1959626067", new Object[]{this, str, aVarH});
                                } else {
                                    TextView textView9 = new TextView(getContext());
                                    textView9.setIncludeFontPadding(false);
                                    textView9.setText(str);
                                    b(textView9, aVarH);
                                    arrayList2.add(textView9);
                                    addView(textView9);
                                }
                            } else if (str.equals("mm")) {
                                aVarH = renderConfig.h();
                                iSurgeon2 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon2, "-1959626067")) {
                                    iSurgeon2.surgeon$dispatch("-1959626067", new Object[]{this, str, aVarH});
                                } else {
                                    TextView textView10 = new TextView(getContext());
                                    textView10.setIncludeFontPadding(false);
                                    textView10.setText(str);
                                    b(textView10, aVarH);
                                    arrayList2.add(textView10);
                                    addView(textView10);
                                }
                            } else {
                                a("mm", renderConfig.e());
                            }
                        } else if (str.equals("hh")) {
                            aVarH = renderConfig.h();
                            iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "-1959626067")) {
                                iSurgeon2.surgeon$dispatch("-1959626067", new Object[]{this, str, aVarH});
                            } else {
                                TextView textView11 = new TextView(getContext());
                                textView11.setIncludeFontPadding(false);
                                textView11.setText(str);
                                b(textView11, aVarH);
                                arrayList2.add(textView11);
                                addView(textView11);
                            }
                        } else {
                            a("hh", renderConfig.e());
                        }
                    } else if (str.equals("dd")) {
                        aVarH = renderConfig.h();
                        iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-1959626067")) {
                            iSurgeon2.surgeon$dispatch("-1959626067", new Object[]{this, str, aVarH});
                        } else {
                            TextView textView12 = new TextView(getContext());
                            textView12.setIncludeFontPadding(false);
                            textView12.setText(str);
                            b(textView12, aVarH);
                            arrayList2.add(textView12);
                            addView(textView12);
                        }
                    } else {
                        a("dd", renderConfig.e());
                    }
                }
            }
            this.e = true;
        }
        ISurgeon iSurgeon9 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon9, "-379172896")) {
            iSurgeon9.surgeon$dispatch("-379172896", new Object[]{this, renderConfig});
            return;
        }
        com.aliexpress.component.ahe.view.ai.b bVar2 = this.a;
        if (bVar2 != null) {
            bVar2.cancel();
        }
        long jI2 = renderConfig.i() - (renderConfig.a() == j ? pm0.b.c() : renderConfig.a());
        if (jI2 > 0) {
            com.aliexpress.component.ahe.view.ai.b bVar3 = new com.aliexpress.component.ahe.view.ai.b(this, jI2);
            this.a = bVar3;
            bVar3.start();
        } else {
            showEndText(renderConfig);
            kv1.a<l> aVar = this.g;
            if (aVar == null) {
                return;
            }
            aVar.invoke();
        }
    }

    public final void setOnComplete(@NotNull kv1.a<l> onComplete) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1702648132")) {
            iSurgeon.surgeon$dispatch("-1702648132", new Object[]{this, onComplete});
        } else {
            i.f(onComplete, "onComplete");
            this.g = onComplete;
        }
    }

    public final void setWidgetNode(@Nullable AHEWidgetNode node) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1420933233")) {
            iSurgeon.surgeon$dispatch("-1420933233", new Object[]{this, node});
        } else {
            this.h = node;
        }
    }

    public final void showEndText(@NotNull b config) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1413960552")) {
            iSurgeon.surgeon$dispatch("1413960552", new Object[]{this, config});
            return;
        }
        i.f(config, ManifestProperty.FetchType.CONFIG);
        String strC = config.c();
        if (strC == null || strC.length() == 0) {
            return;
        }
        removeAllViews();
        TextView textView = new TextView(getContext());
        textView.setIncludeFontPadding(false);
        textView.setText(config.c());
        b(textView, config.b());
        addView(textView);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CountdownView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        i.f(context, "context");
    }

    public /* synthetic */ CountdownView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CountdownView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i.f(context, "context");
        this.c = new LinkedHashMap();
        this.d = new ArrayList();
        setOrientation(0);
        setGravity(16);
    }
}
