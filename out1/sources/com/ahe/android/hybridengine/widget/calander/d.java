package com.ahe.android.hybridengine.widget.calander;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public c A;
    public CalendarView.b B;

    @Nullable
    public Calendar C;

    @Nullable
    public Calendar D;
    public List<Pair<Calendar, Calendar>> E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5714d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5715e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5716f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f5717g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f5718h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f5719i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f5720j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f5721k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f5722l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f5723m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5724n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f5725o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f5726p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f5727q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f5728r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f5729s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f5730t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f5731u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f5732v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Calendar f5733w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f5734x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f5735y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public CalendarView.a f5736z;

    public d(Context context, @Nullable AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.O);
        int dimension = (int) typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
        this.f5718h = (int) typedArrayObtainStyledAttributes.getDimension(2, 0.0f);
        this.f5719i = (int) typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        if (dimension != 0) {
            this.f5718h = dimension;
            this.f5719i = dimension;
        }
        this.f5723m = typedArrayObtainStyledAttributes.getDimensionPixelSize(24, b.c(12.0f, context));
        this.f5732v = (int) typedArrayObtainStyledAttributes.getDimension(19, b.c(40.0f, context));
        this.f5722l = (int) typedArrayObtainStyledAttributes.getDimension(21, b.c(0.0f, context));
        this.f5734x = typedArrayObtainStyledAttributes.getBoolean(14, true);
        this.f5711a = typedArrayObtainStyledAttributes.getInt(13, 0);
        this.f5713c = typedArrayObtainStyledAttributes.getInt(15, 0);
        this.f5712b = typedArrayObtainStyledAttributes.getInt(22, 1);
        this.f5714d = typedArrayObtainStyledAttributes.getInt(16, 0);
        this.f5721k = typedArrayObtainStyledAttributes.getColor(18, -1);
        this.f5720j = typedArrayObtainStyledAttributes.getColor(20, 0);
        this.f5715e = typedArrayObtainStyledAttributes.getColor(23, -13421773);
        typedArrayObtainStyledAttributes.getColor(4, -65536);
        this.f5717g = typedArrayObtainStyledAttributes.getColor(17, -15658735);
        this.f5716f = typedArrayObtainStyledAttributes.getColor(5, -15658735);
        this.f5724n = typedArrayObtainStyledAttributes.getInt(10, 1971);
        this.f5725o = typedArrayObtainStyledAttributes.getInt(7, 2055);
        this.f5726p = typedArrayObtainStyledAttributes.getInt(12, 1);
        this.f5727q = typedArrayObtainStyledAttributes.getInt(9, 12);
        this.f5728r = typedArrayObtainStyledAttributes.getInt(11, 1);
        this.f5729s = typedArrayObtainStyledAttributes.getInt(8, -1);
        this.f5730t = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, b.c(16.0f, context));
        this.f5731u = (int) typedArrayObtainStyledAttributes.getDimension(0, b.c(56.0f, context));
        if (this.f5724n <= 1900) {
            this.f5724n = 1900;
        }
        if (this.f5725o >= 2099) {
            this.f5725o = 2099;
        }
        typedArrayObtainStyledAttributes.recycle();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1989879414")) {
            iSurgeon.surgeon$dispatch("-1989879414", new Object[]{this});
            return;
        }
        this.f5733w = new Calendar();
        Date date = new Date();
        this.f5733w.setYear(b.d("yyyy", date));
        this.f5733w.setMonth(b.d("MM", date));
        this.f5733w.setDay(b.d("dd", date));
        this.f5733w.setCurrentDay(true);
        int i10 = this.f5724n;
        int i11 = this.f5726p;
        int i12 = this.f5725o;
        int i13 = this.f5727q;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "939159423")) {
            iSurgeon2.surgeon$dispatch("939159423", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        this.f5724n = i10;
        this.f5726p = i11;
        this.f5725o = i12;
        this.f5727q = i13;
        if (i12 < this.f5733w.getYear()) {
            this.f5725o = this.f5733w.getYear();
        }
        if (this.f5729s == -1) {
            this.f5729s = b.f(this.f5725o, this.f5727q);
        }
        this.f5735y = (this.f5733w.getMonth() + ((this.f5733w.getYear() - this.f5724n) * 12)) - this.f5726p;
    }

    public final int A() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1481844939") ? ((Integer) iSurgeon.surgeon$dispatch("1481844939", new Object[]{this})).intValue() : this.f5723m;
    }

    public final boolean B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "555064946") ? ((Boolean) iSurgeon.surgeon$dispatch("555064946", new Object[]{this})).booleanValue() : this.f5734x;
    }

    public final void C(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "713521933")) {
            iSurgeon.surgeon$dispatch("713521933", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f5731u = i10;
        }
    }

    public final void D(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1153658033")) {
            iSurgeon.surgeon$dispatch("1153658033", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f5730t = i10;
        }
    }

    public final void E(List<Pair<Calendar, Calendar>> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1537756689")) {
            iSurgeon.surgeon$dispatch("-1537756689", new Object[]{this, list});
        } else {
            this.E = list;
        }
    }

    public final void F(int i10, int i11, int i12, int i13, int i14, int i15) {
        Calendar calendar = this.f5733w;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "590015519")) {
            iSurgeon.surgeon$dispatch("590015519", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15)});
            return;
        }
        this.f5724n = i10;
        this.f5726p = i11;
        this.f5728r = i12;
        this.f5725o = i13;
        this.f5727q = i14;
        this.f5729s = i15;
        if (i15 == -1) {
            this.f5729s = b.f(i13, i14);
        }
        this.f5735y = (calendar.getMonth() + ((calendar.getYear() - this.f5724n) * 12)) - this.f5726p;
    }

    public final void G(int i10, int i11, int i12, int i13, int i14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "303209181")) {
            iSurgeon.surgeon$dispatch("303209181", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
        } else {
            this.f5716f = i11;
        }
    }

    public final Calendar a() {
        Calendar calendar = this.f5733w;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "934862776")) {
            return (Calendar) iSurgeon.surgeon$dispatch("934862776", new Object[]{this});
        }
        Calendar calendar2 = new Calendar();
        calendar2.setYear(calendar.getYear());
        calendar2.setWeek(calendar.getWeek());
        calendar2.setMonth(calendar.getMonth());
        calendar2.setDay(calendar.getDay());
        calendar2.setCurrentDay(true);
        return calendar2;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-4187083") ? ((Integer) iSurgeon.surgeon$dispatch("-4187083", new Object[]{this})).intValue() : this.f5731u;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2012354665") ? ((Integer) iSurgeon.surgeon$dispatch("2012354665", new Object[]{this})).intValue() : this.f5718h;
    }

    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-899730844") ? ((Integer) iSurgeon.surgeon$dispatch("-899730844", new Object[]{this})).intValue() : this.f5719i;
    }

    public final Calendar e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2130469834") ? (Calendar) iSurgeon.surgeon$dispatch("2130469834", new Object[]{this}) : this.f5733w;
    }

    public final int f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-233767500") ? ((Integer) iSurgeon.surgeon$dispatch("-233767500", new Object[]{this})).intValue() : this.f5716f;
    }

    public final int g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1531555961") ? ((Integer) iSurgeon.surgeon$dispatch("1531555961", new Object[]{this})).intValue() : this.f5730t;
    }

    public final int h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "545019052") ? ((Integer) iSurgeon.surgeon$dispatch("545019052", new Object[]{this})).intValue() : this.f5711a;
    }

    public final List<Pair<Calendar, Calendar>> i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "965207061") ? (List) iSurgeon.surgeon$dispatch("965207061", new Object[]{this}) : this.E;
    }

    public final Calendar j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "799135062")) {
            return (Calendar) iSurgeon.surgeon$dispatch("799135062", new Object[]{this});
        }
        Calendar calendar = new Calendar();
        calendar.setYear(this.f5725o);
        calendar.setMonth(this.f5727q);
        calendar.setDay(this.f5729s);
        calendar.setCurrentDay(calendar.equals(this.f5733w));
        return calendar;
    }

    public final int k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "157920610") ? ((Integer) iSurgeon.surgeon$dispatch("157920610", new Object[]{this})).intValue() : this.f5725o;
    }

    public final int l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1816460750") ? ((Integer) iSurgeon.surgeon$dispatch("-1816460750", new Object[]{this})).intValue() : this.f5729s;
    }

    public final int m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "235595598") ? ((Integer) iSurgeon.surgeon$dispatch("235595598", new Object[]{this})).intValue() : this.f5727q;
    }

    public final Calendar n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1648524228")) {
            return (Calendar) iSurgeon.surgeon$dispatch("1648524228", new Object[]{this});
        }
        Calendar calendar = new Calendar();
        calendar.setYear(this.f5724n);
        calendar.setMonth(this.f5726p);
        calendar.setDay(this.f5728r);
        calendar.setCurrentDay(calendar.equals(this.f5733w));
        return calendar;
    }

    public final int o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1665047372") ? ((Integer) iSurgeon.surgeon$dispatch("-1665047372", new Object[]{this})).intValue() : this.f5724n;
    }

    public final int p() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "5845408") ? ((Integer) iSurgeon.surgeon$dispatch("5845408", new Object[]{this})).intValue() : this.f5728r;
    }

    public final int q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-874843332") ? ((Integer) iSurgeon.surgeon$dispatch("-874843332", new Object[]{this})).intValue() : this.f5726p;
    }

    public final int r() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "223742526") ? ((Integer) iSurgeon.surgeon$dispatch("223742526", new Object[]{this})).intValue() : this.f5713c;
    }

    public final int s() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-206232818") ? ((Integer) iSurgeon.surgeon$dispatch("-206232818", new Object[]{this})).intValue() : this.f5714d;
    }

    public final int t() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1448460104") ? ((Integer) iSurgeon.surgeon$dispatch("1448460104", new Object[]{this})).intValue() : this.f5717g;
    }

    public final int u() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-193430997") ? ((Integer) iSurgeon.surgeon$dispatch("-193430997", new Object[]{this})).intValue() : this.f5721k;
    }

    public final int v() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-868505283") ? ((Integer) iSurgeon.surgeon$dispatch("-868505283", new Object[]{this})).intValue() : this.f5732v;
    }

    public final int w() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-984168937") ? ((Integer) iSurgeon.surgeon$dispatch("-984168937", new Object[]{this})).intValue() : this.f5720j;
    }

    public final int x() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1058759657") ? ((Integer) iSurgeon.surgeon$dispatch("-1058759657", new Object[]{this})).intValue() : this.f5722l;
    }

    public final int y() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-939078027") ? ((Integer) iSurgeon.surgeon$dispatch("-939078027", new Object[]{this})).intValue() : this.f5712b;
    }

    public final int z() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1513043105") ? ((Integer) iSurgeon.surgeon$dispatch("1513043105", new Object[]{this})).intValue() : this.f5715e;
    }
}
