package com.aliexpress.component.ahe.ext;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public String a;

    @NotNull
    public String b;
    public boolean c;
    public boolean d;
    public long e;

    @NotNull
    public List<? extends lt.e.c> f;

    @Nullable
    public sb0.d g;

    @NotNull
    public List<? extends jt.c.InterfaceC0150c> h;

    @Nullable
    public sb0.b i;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final String a;
        public boolean b;
        public boolean c;

        @NotNull
        public final String d;

        @NotNull
        public final EmptyList e;

        @NotNull
        public final EmptyList f;
        public final long g;

        public a(@NotNull String str) {
            EmptyList emptyList = EmptyList.INSTANCE;
            this.e = emptyList;
            this.f = emptyList;
            this.g = TimeUnit.DAYS.toMillis(5L);
            if (TextUtils.isEmpty(str)) {
                this.a = "default_bizType";
            } else {
                this.a = str;
            }
            this.d = rb0.c.a.e(str);
        }

        @NotNull
        public final b a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-281980859")) {
                return (b) iSurgeon.surgeon$dispatch("-281980859", new Object[]{this});
            }
            String str = this.a;
            if (str == null) {
                str = "default_bizType";
            }
            b bVar = new b();
            bVar.a = str;
            ISurgeon iSurgeon2 = $surgeonFlag;
            bVar.b = InstrumentAPI.support(iSurgeon2, "1084483196") ? (String) iSurgeon2.surgeon$dispatch("1084483196", new Object[]{this}) : this.d;
            ISurgeon iSurgeon3 = $surgeonFlag;
            bVar.c = InstrumentAPI.support(iSurgeon3, "1449545638") ? ((Boolean) iSurgeon3.surgeon$dispatch("1449545638", new Object[]{this})).booleanValue() : this.b;
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-512620763")) {
                ((Boolean) iSurgeon4.surgeon$dispatch("-512620763", new Object[]{this})).getClass();
            }
            ISurgeon iSurgeon5 = $surgeonFlag;
            bVar.d = InstrumentAPI.support(iSurgeon5, "-1822351630") ? ((Boolean) iSurgeon5.surgeon$dispatch("-1822351630", new Object[]{this})).booleanValue() : this.c;
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "359962057")) {
                ((Long) iSurgeon6.surgeon$dispatch("359962057", new Object[]{this})).getClass();
            }
            ISurgeon iSurgeon7 = $surgeonFlag;
            bVar.e = InstrumentAPI.support(iSurgeon7, "651867781") ? ((Long) iSurgeon7.surgeon$dispatch("651867781", new Object[]{this})).longValue() : this.g;
            ISurgeon iSurgeon8 = $surgeonFlag;
            bVar.f = InstrumentAPI.support(iSurgeon8, "446627843") ? (List) iSurgeon8.surgeon$dispatch("446627843", new Object[]{this}) : this.e;
            ISurgeon iSurgeon9 = $surgeonFlag;
            bVar.g = InstrumentAPI.support(iSurgeon9, "854473428") ? (sb0.d) iSurgeon9.surgeon$dispatch("854473428", new Object[]{this}) : null;
            ISurgeon iSurgeon10 = $surgeonFlag;
            bVar.h = InstrumentAPI.support(iSurgeon10, "1281386547") ? (List) iSurgeon10.surgeon$dispatch("1281386547", new Object[]{this}) : this.f;
            ISurgeon iSurgeon11 = $surgeonFlag;
            bVar.i = InstrumentAPI.support(iSurgeon11, "2004401748") ? (sb0.b) iSurgeon11.surgeon$dispatch("2004401748", new Object[]{this}) : null;
            if (TextUtils.isEmpty(str)) {
                bVar.a = "default_bizType";
            }
            return bVar;
        }

        @NotNull
        public final a b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1353512991")) {
                return (a) iSurgeon.surgeon$dispatch("-1353512991", new Object[]{this, Boolean.TRUE});
            }
            this.b = true;
            return this;
        }

        @NotNull
        public final a c(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1669478005")) {
                return (a) iSurgeon.surgeon$dispatch("1669478005", new Object[]{this, Boolean.valueOf(z)});
            }
            this.c = z;
            return this;
        }

        @NotNull
        public final a d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "222610920") ? (a) iSurgeon.surgeon$dispatch("222610920", new Object[]{this, Boolean.TRUE}) : this;
        }

        @NotNull
        public final a e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1505450745") ? (a) iSurgeon.surgeon$dispatch("-1505450745", new Object[]{this, 5000L}) : this;
        }
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "303196973") ? (String) iSurgeon.surgeon$dispatch("303196973", new Object[]{this}) : this.a;
    }

    public final long b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1010561362") ? ((Long) iSurgeon.surgeon$dispatch("-1010561362", new Object[]{this})).longValue() : this.e;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2021698675") ? (String) iSurgeon.surgeon$dispatch("2021698675", new Object[]{this}) : this.b;
    }

    @Nullable
    public final sb0.d d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1513927157") ? (sb0.d) iSurgeon.surgeon$dispatch("-1513927157", new Object[]{this}) : this.g;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1385904783") ? ((Boolean) iSurgeon.surgeon$dispatch("1385904783", new Object[]{this})).booleanValue() : this.c;
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1818047511") ? ((Boolean) iSurgeon.surgeon$dispatch("-1818047511", new Object[]{this})).booleanValue() : this.d;
    }

    public final void g(@Nullable sb0.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "866269699")) {
            iSurgeon.surgeon$dispatch("866269699", new Object[]{this, dVar});
        } else {
            this.g = dVar;
        }
    }
}
