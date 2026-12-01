package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;
import com.ahe.jscore.sdk.render.common.Constants;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.aranger.exception.ErrorCodes;
import com.taobao.metrickit.event.EventCenter;
import com.taobao.phenix.cache.disk.DiskCachePriority;
import com.uc.crashsdk.export.CrashStatKey;
import com.uc.webview.export.extension.UCCore;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import org.xmlpull.v1.XmlPullParserException;
import q0.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f2060d = {0, 4, 8};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final SparseIntArray f2061e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap<String, ConstraintAttribute> f2062a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2063b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap<Integer, a> f2064c = new HashMap<>();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2065a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d f2066b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final c f2067c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final C0023b f2068d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final e f2069e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public HashMap<String, ConstraintAttribute> f2070f;

        public a() {
            d dVar = new d();
            dVar.f2116a = false;
            dVar.f2117b = 0;
            dVar.f2118c = 0;
            dVar.f2119d = 1.0f;
            dVar.f2120e = Float.NaN;
            this.f2066b = dVar;
            c cVar = new c();
            cVar.f2109a = false;
            cVar.f2110b = -1;
            cVar.f2111c = null;
            cVar.f2112d = -1;
            cVar.f2113e = 0;
            cVar.f2114f = Float.NaN;
            cVar.f2115g = Float.NaN;
            this.f2067c = cVar;
            C0023b c0023b = new C0023b();
            c0023b.f2072a = false;
            c0023b.f2074b = false;
            c0023b.f2080e = -1;
            c0023b.f2082f = -1;
            c0023b.f2084g = -1.0f;
            c0023b.f2086h = -1;
            c0023b.f2088i = -1;
            c0023b.f2090j = -1;
            c0023b.f2092k = -1;
            c0023b.f2093l = -1;
            c0023b.f2094m = -1;
            c0023b.f2095n = -1;
            c0023b.f2096o = -1;
            c0023b.f2097p = -1;
            c0023b.f2098q = -1;
            c0023b.f2099r = -1;
            c0023b.f2100s = -1;
            c0023b.f2101t = -1;
            c0023b.f2102u = 0.5f;
            c0023b.f2103v = 0.5f;
            c0023b.f2104w = null;
            c0023b.f2105x = -1;
            c0023b.f2106y = 0;
            c0023b.f2107z = 0.0f;
            c0023b.A = -1;
            c0023b.B = -1;
            c0023b.C = -1;
            c0023b.D = -1;
            c0023b.E = -1;
            c0023b.F = -1;
            c0023b.G = -1;
            c0023b.H = -1;
            c0023b.I = -1;
            c0023b.J = -1;
            c0023b.K = -1;
            c0023b.L = -1;
            c0023b.M = -1;
            c0023b.N = -1;
            c0023b.O = -1;
            c0023b.P = -1.0f;
            c0023b.Q = -1.0f;
            c0023b.R = 0;
            c0023b.S = 0;
            c0023b.T = 0;
            c0023b.U = 0;
            c0023b.V = -1;
            c0023b.W = -1;
            c0023b.X = -1;
            c0023b.Y = -1;
            c0023b.Z = 1.0f;
            c0023b.f2073a0 = 1.0f;
            c0023b.f2075b0 = -1;
            c0023b.f2077c0 = 0;
            c0023b.f2079d0 = -1;
            c0023b.f2087h0 = false;
            c0023b.f2089i0 = false;
            c0023b.f2091j0 = true;
            this.f2068d = c0023b;
            e eVar = new e();
            eVar.f2122a = false;
            eVar.f2123b = 0.0f;
            eVar.f2124c = 0.0f;
            eVar.f2125d = 0.0f;
            eVar.f2126e = 1.0f;
            eVar.f2127f = 1.0f;
            eVar.f2128g = Float.NaN;
            eVar.f2129h = Float.NaN;
            eVar.f2130i = 0.0f;
            eVar.f2131j = 0.0f;
            eVar.f2132k = 0.0f;
            eVar.f2133l = false;
            eVar.f2134m = 0.0f;
            this.f2069e = eVar;
            this.f2070f = new HashMap<>();
        }

        public final void a(ConstraintLayout.LayoutParams layoutParams) {
            C0023b c0023b = this.f2068d;
            layoutParams.f1985d = c0023b.f2086h;
            layoutParams.f1987e = c0023b.f2088i;
            layoutParams.f1989f = c0023b.f2090j;
            layoutParams.f1991g = c0023b.f2092k;
            layoutParams.f1993h = c0023b.f2093l;
            layoutParams.f1995i = c0023b.f2094m;
            layoutParams.f1997j = c0023b.f2095n;
            layoutParams.f1999k = c0023b.f2096o;
            layoutParams.f2001l = c0023b.f2097p;
            layoutParams.f2006p = c0023b.f2098q;
            layoutParams.f2007q = c0023b.f2099r;
            layoutParams.f2008r = c0023b.f2100s;
            layoutParams.f2009s = c0023b.f2101t;
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = c0023b.D;
            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = c0023b.E;
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = c0023b.F;
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = c0023b.G;
            layoutParams.f2014x = c0023b.O;
            layoutParams.f2015y = c0023b.N;
            layoutParams.f2011u = c0023b.K;
            layoutParams.f2013w = c0023b.M;
            layoutParams.f2016z = c0023b.f2102u;
            layoutParams.A = c0023b.f2103v;
            layoutParams.f2003m = c0023b.f2105x;
            layoutParams.f2004n = c0023b.f2106y;
            layoutParams.f2005o = c0023b.f2107z;
            layoutParams.B = c0023b.f2104w;
            layoutParams.P = c0023b.A;
            layoutParams.Q = c0023b.B;
            layoutParams.E = c0023b.P;
            layoutParams.D = c0023b.Q;
            layoutParams.G = c0023b.S;
            layoutParams.F = c0023b.R;
            layoutParams.S = c0023b.f2087h0;
            layoutParams.T = c0023b.f2089i0;
            layoutParams.H = c0023b.T;
            layoutParams.I = c0023b.U;
            layoutParams.L = c0023b.V;
            layoutParams.M = c0023b.W;
            layoutParams.J = c0023b.X;
            layoutParams.K = c0023b.Y;
            layoutParams.N = c0023b.Z;
            layoutParams.O = c0023b.f2073a0;
            layoutParams.R = c0023b.C;
            layoutParams.f1983c = c0023b.f2084g;
            layoutParams.f1979a = c0023b.f2080e;
            layoutParams.f1981b = c0023b.f2082f;
            ((ViewGroup.MarginLayoutParams) layoutParams).width = c0023b.f2076c;
            ((ViewGroup.MarginLayoutParams) layoutParams).height = c0023b.f2078d;
            String str = c0023b.f2085g0;
            if (str != null) {
                layoutParams.U = str;
            }
            layoutParams.setMarginStart(c0023b.I);
            layoutParams.setMarginEnd(c0023b.H);
            layoutParams.a();
        }

        public final void b(int i12, ConstraintLayout.LayoutParams layoutParams) {
            this.f2065a = i12;
            int i13 = layoutParams.f1985d;
            C0023b c0023b = this.f2068d;
            c0023b.f2086h = i13;
            c0023b.f2088i = layoutParams.f1987e;
            c0023b.f2090j = layoutParams.f1989f;
            c0023b.f2092k = layoutParams.f1991g;
            c0023b.f2093l = layoutParams.f1993h;
            c0023b.f2094m = layoutParams.f1995i;
            c0023b.f2095n = layoutParams.f1997j;
            c0023b.f2096o = layoutParams.f1999k;
            c0023b.f2097p = layoutParams.f2001l;
            c0023b.f2098q = layoutParams.f2006p;
            c0023b.f2099r = layoutParams.f2007q;
            c0023b.f2100s = layoutParams.f2008r;
            c0023b.f2101t = layoutParams.f2009s;
            c0023b.f2102u = layoutParams.f2016z;
            c0023b.f2103v = layoutParams.A;
            c0023b.f2104w = layoutParams.B;
            c0023b.f2105x = layoutParams.f2003m;
            c0023b.f2106y = layoutParams.f2004n;
            c0023b.f2107z = layoutParams.f2005o;
            c0023b.A = layoutParams.P;
            c0023b.B = layoutParams.Q;
            c0023b.C = layoutParams.R;
            c0023b.f2084g = layoutParams.f1983c;
            c0023b.f2080e = layoutParams.f1979a;
            c0023b.f2082f = layoutParams.f1981b;
            c0023b.f2076c = ((ViewGroup.MarginLayoutParams) layoutParams).width;
            c0023b.f2078d = ((ViewGroup.MarginLayoutParams) layoutParams).height;
            c0023b.D = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            c0023b.E = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            c0023b.F = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
            c0023b.G = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            c0023b.P = layoutParams.E;
            c0023b.Q = layoutParams.D;
            c0023b.S = layoutParams.G;
            c0023b.R = layoutParams.F;
            c0023b.f2087h0 = layoutParams.S;
            c0023b.f2089i0 = layoutParams.T;
            c0023b.T = layoutParams.H;
            c0023b.U = layoutParams.I;
            c0023b.V = layoutParams.L;
            c0023b.W = layoutParams.M;
            c0023b.X = layoutParams.J;
            c0023b.Y = layoutParams.K;
            c0023b.Z = layoutParams.N;
            c0023b.f2073a0 = layoutParams.O;
            c0023b.f2085g0 = layoutParams.U;
            c0023b.K = layoutParams.f2011u;
            c0023b.M = layoutParams.f2013w;
            c0023b.J = layoutParams.f2010t;
            c0023b.L = layoutParams.f2012v;
            c0023b.O = layoutParams.f2014x;
            c0023b.N = layoutParams.f2015y;
            c0023b.H = layoutParams.getMarginEnd();
            c0023b.I = layoutParams.getMarginStart();
        }

        public final void c(int i12, Constraints.LayoutParams layoutParams) {
            b(i12, layoutParams);
            this.f2066b.f2119d = layoutParams.f2027m0;
            float f12 = layoutParams.f2030p0;
            e eVar = this.f2069e;
            eVar.f2123b = f12;
            eVar.f2124c = layoutParams.f2031q0;
            eVar.f2125d = layoutParams.f2032r0;
            eVar.f2126e = layoutParams.f2033s0;
            eVar.f2127f = layoutParams.f2034t0;
            eVar.f2128g = layoutParams.f2035u0;
            eVar.f2129h = layoutParams.f2036v0;
            eVar.f2130i = layoutParams.f2037w0;
            eVar.f2131j = layoutParams.f2038x0;
            eVar.f2132k = layoutParams.f2039y0;
            eVar.f2134m = layoutParams.f2029o0;
            eVar.f2133l = layoutParams.f2028n0;
        }

        public final Object clone() throws CloneNotSupportedException {
            a aVar = new a();
            aVar.f2068d.a(this.f2068d);
            aVar.f2067c.a(this.f2067c);
            d dVar = aVar.f2066b;
            d dVar2 = this.f2066b;
            dVar.f2116a = dVar2.f2116a;
            dVar.f2117b = dVar2.f2117b;
            dVar.f2119d = dVar2.f2119d;
            dVar.f2120e = dVar2.f2120e;
            dVar.f2118c = dVar2.f2118c;
            aVar.f2069e.a(this.f2069e);
            aVar.f2065a = this.f2065a;
            return aVar;
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.b$b, reason: collision with other inner class name */
    public static class C0023b {

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        public static final SparseIntArray f2071k0;
        public int A;
        public int B;
        public int C;
        public int D;
        public int E;
        public int F;
        public int G;
        public int H;
        public int I;
        public int J;
        public int K;
        public int L;
        public int M;
        public int N;
        public int O;
        public float P;
        public float Q;
        public int R;
        public int S;
        public int T;
        public int U;
        public int V;
        public int W;
        public int X;
        public int Y;
        public float Z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f2072a;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public float f2073a0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f2074b;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public int f2075b0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2076c;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public int f2077c0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f2078d;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        public int f2079d0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f2080e;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        public int[] f2081e0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f2082f;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public String f2083f0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f2084g;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public String f2085g0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f2086h;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public boolean f2087h0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f2088i;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public boolean f2089i0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f2090j;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public boolean f2091j0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f2092k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f2093l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f2094m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f2095n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f2096o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f2097p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f2098q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f2099r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f2100s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f2101t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public float f2102u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public float f2103v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public String f2104w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f2105x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f2106y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public float f2107z;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f2071k0 = sparseIntArray;
            sparseIntArray.append(39, 24);
            sparseIntArray.append(40, 25);
            sparseIntArray.append(42, 28);
            sparseIntArray.append(43, 29);
            sparseIntArray.append(48, 35);
            sparseIntArray.append(47, 34);
            sparseIntArray.append(21, 4);
            sparseIntArray.append(20, 3);
            sparseIntArray.append(18, 1);
            sparseIntArray.append(56, 6);
            sparseIntArray.append(57, 7);
            sparseIntArray.append(28, 17);
            sparseIntArray.append(29, 18);
            sparseIntArray.append(30, 19);
            sparseIntArray.append(0, 26);
            sparseIntArray.append(44, 31);
            sparseIntArray.append(45, 32);
            sparseIntArray.append(27, 10);
            sparseIntArray.append(26, 9);
            sparseIntArray.append(60, 13);
            sparseIntArray.append(63, 16);
            sparseIntArray.append(61, 14);
            sparseIntArray.append(58, 11);
            sparseIntArray.append(62, 15);
            sparseIntArray.append(59, 12);
            sparseIntArray.append(51, 38);
            sparseIntArray.append(37, 37);
            sparseIntArray.append(36, 39);
            sparseIntArray.append(50, 40);
            sparseIntArray.append(35, 20);
            sparseIntArray.append(49, 36);
            sparseIntArray.append(25, 5);
            sparseIntArray.append(38, 76);
            sparseIntArray.append(46, 76);
            sparseIntArray.append(41, 76);
            sparseIntArray.append(19, 76);
            sparseIntArray.append(17, 76);
            sparseIntArray.append(3, 23);
            sparseIntArray.append(5, 27);
            sparseIntArray.append(7, 30);
            sparseIntArray.append(8, 8);
            sparseIntArray.append(4, 33);
            sparseIntArray.append(6, 2);
            sparseIntArray.append(1, 22);
            sparseIntArray.append(2, 21);
            sparseIntArray.append(22, 61);
            sparseIntArray.append(24, 62);
            sparseIntArray.append(23, 63);
            sparseIntArray.append(55, 69);
            sparseIntArray.append(34, 70);
            sparseIntArray.append(12, 71);
            sparseIntArray.append(10, 72);
            sparseIntArray.append(11, 73);
            sparseIntArray.append(13, 74);
            sparseIntArray.append(9, 75);
        }

        public final void a(C0023b c0023b) {
            this.f2072a = c0023b.f2072a;
            this.f2076c = c0023b.f2076c;
            this.f2074b = c0023b.f2074b;
            this.f2078d = c0023b.f2078d;
            this.f2080e = c0023b.f2080e;
            this.f2082f = c0023b.f2082f;
            this.f2084g = c0023b.f2084g;
            this.f2086h = c0023b.f2086h;
            this.f2088i = c0023b.f2088i;
            this.f2090j = c0023b.f2090j;
            this.f2092k = c0023b.f2092k;
            this.f2093l = c0023b.f2093l;
            this.f2094m = c0023b.f2094m;
            this.f2095n = c0023b.f2095n;
            this.f2096o = c0023b.f2096o;
            this.f2097p = c0023b.f2097p;
            this.f2098q = c0023b.f2098q;
            this.f2099r = c0023b.f2099r;
            this.f2100s = c0023b.f2100s;
            this.f2101t = c0023b.f2101t;
            this.f2102u = c0023b.f2102u;
            this.f2103v = c0023b.f2103v;
            this.f2104w = c0023b.f2104w;
            this.f2105x = c0023b.f2105x;
            this.f2106y = c0023b.f2106y;
            this.f2107z = c0023b.f2107z;
            this.A = c0023b.A;
            this.B = c0023b.B;
            this.C = c0023b.C;
            this.D = c0023b.D;
            this.E = c0023b.E;
            this.F = c0023b.F;
            this.G = c0023b.G;
            this.H = c0023b.H;
            this.I = c0023b.I;
            this.J = c0023b.J;
            this.K = c0023b.K;
            this.L = c0023b.L;
            this.M = c0023b.M;
            this.N = c0023b.N;
            this.O = c0023b.O;
            this.P = c0023b.P;
            this.Q = c0023b.Q;
            this.R = c0023b.R;
            this.S = c0023b.S;
            this.T = c0023b.T;
            this.U = c0023b.U;
            this.V = c0023b.V;
            this.W = c0023b.W;
            this.X = c0023b.X;
            this.Y = c0023b.Y;
            this.Z = c0023b.Z;
            this.f2073a0 = c0023b.f2073a0;
            this.f2075b0 = c0023b.f2075b0;
            this.f2077c0 = c0023b.f2077c0;
            this.f2079d0 = c0023b.f2079d0;
            this.f2085g0 = c0023b.f2085g0;
            int[] iArr = c0023b.f2081e0;
            if (iArr != null) {
                this.f2081e0 = Arrays.copyOf(iArr, iArr.length);
            } else {
                this.f2081e0 = null;
            }
            this.f2083f0 = c0023b.f2083f0;
            this.f2087h0 = c0023b.f2087h0;
            this.f2089i0 = c0023b.f2089i0;
            this.f2091j0 = c0023b.f2091j0;
        }

        public final void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.S1);
            this.f2074b = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i12 = 0; i12 < indexCount; i12++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i12);
                SparseIntArray sparseIntArray = f2071k0;
                int i13 = sparseIntArray.get(index);
                if (i13 == 80) {
                    this.f2087h0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f2087h0);
                } else if (i13 != 81) {
                    switch (i13) {
                        case 1:
                            this.f2097p = b.l(typedArrayObtainStyledAttributes, index, this.f2097p);
                            break;
                        case 2:
                            this.G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.G);
                            break;
                        case 3:
                            this.f2096o = b.l(typedArrayObtainStyledAttributes, index, this.f2096o);
                            break;
                        case 4:
                            this.f2095n = b.l(typedArrayObtainStyledAttributes, index, this.f2095n);
                            break;
                        case 5:
                            this.f2104w = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 6:
                            this.A = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.A);
                            break;
                        case 7:
                            this.B = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.B);
                            break;
                        case 8:
                            this.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.H);
                            break;
                        case 9:
                            this.f2101t = b.l(typedArrayObtainStyledAttributes, index, this.f2101t);
                            break;
                        case 10:
                            this.f2100s = b.l(typedArrayObtainStyledAttributes, index, this.f2100s);
                            break;
                        case 11:
                            this.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.M);
                            break;
                        case 12:
                            this.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.N);
                            break;
                        case 13:
                            this.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.J);
                            break;
                        case 14:
                            this.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.L);
                            break;
                        case 15:
                            this.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.O);
                            break;
                        case 16:
                            this.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.K);
                            break;
                        case 17:
                            this.f2080e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f2080e);
                            break;
                        case 18:
                            this.f2082f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f2082f);
                            break;
                        case 19:
                            this.f2084g = typedArrayObtainStyledAttributes.getFloat(index, this.f2084g);
                            break;
                        case 20:
                            this.f2102u = typedArrayObtainStyledAttributes.getFloat(index, this.f2102u);
                            break;
                        case 21:
                            this.f2078d = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f2078d);
                            break;
                        case 22:
                            this.f2076c = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f2076c);
                            break;
                        case 23:
                            this.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.D);
                            break;
                        case 24:
                            this.f2086h = b.l(typedArrayObtainStyledAttributes, index, this.f2086h);
                            break;
                        case 25:
                            this.f2088i = b.l(typedArrayObtainStyledAttributes, index, this.f2088i);
                            break;
                        case 26:
                            this.C = typedArrayObtainStyledAttributes.getInt(index, this.C);
                            break;
                        case 27:
                            this.E = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.E);
                            break;
                        case 28:
                            this.f2090j = b.l(typedArrayObtainStyledAttributes, index, this.f2090j);
                            break;
                        case 29:
                            this.f2092k = b.l(typedArrayObtainStyledAttributes, index, this.f2092k);
                            break;
                        case 30:
                            this.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.I);
                            break;
                        case 31:
                            this.f2098q = b.l(typedArrayObtainStyledAttributes, index, this.f2098q);
                            break;
                        case 32:
                            this.f2099r = b.l(typedArrayObtainStyledAttributes, index, this.f2099r);
                            break;
                        case 33:
                            this.F = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.F);
                            break;
                        case 34:
                            this.f2094m = b.l(typedArrayObtainStyledAttributes, index, this.f2094m);
                            break;
                        case ErrorCodes.TOO_MANY_MATCHING_METHODS_FOR_GETTING_INSTANCE /* 35 */:
                            this.f2093l = b.l(typedArrayObtainStyledAttributes, index, this.f2093l);
                            break;
                        case 36:
                            this.f2103v = typedArrayObtainStyledAttributes.getFloat(index, this.f2103v);
                            break;
                        case 37:
                            this.Q = typedArrayObtainStyledAttributes.getFloat(index, this.Q);
                            break;
                        case ErrorCodes.METHOD_GET_INSTANCE_NOT_STATIC /* 38 */:
                            this.P = typedArrayObtainStyledAttributes.getFloat(index, this.P);
                            break;
                        case 39:
                            this.R = typedArrayObtainStyledAttributes.getInt(index, this.R);
                            break;
                        case 40:
                            this.S = typedArrayObtainStyledAttributes.getInt(index, this.S);
                            break;
                        default:
                            switch (i13) {
                                case 54:
                                    this.T = typedArrayObtainStyledAttributes.getInt(index, this.T);
                                    break;
                                case CrashStatKey.UNEXP_PERMISSION_CHANGE_TIMES /* 55 */:
                                    this.U = typedArrayObtainStyledAttributes.getInt(index, this.U);
                                    break;
                                case CrashStatKey.UNEXP_USER_REQUESTED_TIMES /* 56 */:
                                    this.V = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.V);
                                    break;
                                case CrashStatKey.UNEXP_USER_STOPPED_TIMES /* 57 */:
                                    this.W = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.W);
                                    break;
                                case 58:
                                    this.X = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.X);
                                    break;
                                case EventCenter.EVENT_HONOR_STABILITY_ANR /* 59 */:
                                    this.Y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.Y);
                                    break;
                                default:
                                    switch (i13) {
                                        case EventCenter.EVENT_HONOR_KILLED /* 61 */:
                                            this.f2105x = b.l(typedArrayObtainStyledAttributes, index, this.f2105x);
                                            break;
                                        case 62:
                                            this.f2106y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f2106y);
                                            break;
                                        case UCCore.DELETE_CORE_POLICY_ALL /* 63 */:
                                            this.f2107z = typedArrayObtainStyledAttributes.getFloat(index, this.f2107z);
                                            break;
                                        default:
                                            switch (i13) {
                                                case 69:
                                                    this.Z = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                                    break;
                                                case r.FROM_UC_WEBVIEW /* 70 */:
                                                    this.f2073a0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                                    break;
                                                case r.FROM_UC_WEBVIEW_E /* 71 */:
                                                    break;
                                                case r.FROM_UC_WEBVIEW_PAGECACHE /* 72 */:
                                                    this.f2075b0 = typedArrayObtainStyledAttributes.getInt(index, this.f2075b0);
                                                    break;
                                                case 73:
                                                    this.f2077c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f2077c0);
                                                    break;
                                                case 74:
                                                    this.f2083f0 = typedArrayObtainStyledAttributes.getString(index);
                                                    break;
                                                case v0.b.MEDIUM_LIMITED_MAX_APP_NUM /* 75 */:
                                                    this.f2091j0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f2091j0);
                                                    break;
                                                case 76:
                                                    Integer.toHexString(index);
                                                    sparseIntArray.get(index);
                                                    break;
                                                case 77:
                                                    this.f2085g0 = typedArrayObtainStyledAttributes.getString(index);
                                                    break;
                                                default:
                                                    Integer.toHexString(index);
                                                    sparseIntArray.get(index);
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                } else {
                    this.f2089i0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f2089i0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static class c {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final SparseIntArray f2108h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f2109a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2110b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f2111c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f2112d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f2113e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f2114f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f2115g;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f2108h = sparseIntArray;
            sparseIntArray.append(2, 1);
            sparseIntArray.append(4, 2);
            sparseIntArray.append(5, 3);
            sparseIntArray.append(1, 4);
            sparseIntArray.append(0, 5);
            sparseIntArray.append(3, 6);
        }

        public final void a(c cVar) {
            this.f2109a = cVar.f2109a;
            this.f2110b = cVar.f2110b;
            this.f2111c = cVar.f2111c;
            this.f2112d = cVar.f2112d;
            this.f2113e = cVar.f2113e;
            this.f2115g = cVar.f2115g;
            this.f2114f = cVar.f2114f;
        }

        public final void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.A2);
            this.f2109a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i12 = 0; i12 < indexCount; i12++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i12);
                switch (f2108h.get(index)) {
                    case 1:
                        this.f2115g = typedArrayObtainStyledAttributes.getFloat(index, this.f2115g);
                        break;
                    case 2:
                        this.f2112d = typedArrayObtainStyledAttributes.getInt(index, this.f2112d);
                        break;
                    case 3:
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            this.f2111c = typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            this.f2111c = j1.c.f56835c[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        this.f2113e = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f2110b = b.l(typedArrayObtainStyledAttributes, index, this.f2110b);
                        break;
                    case 6:
                        this.f2114f = typedArrayObtainStyledAttributes.getFloat(index, this.f2114f);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f2116a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2117b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2118c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f2119d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f2120e;

        public final void a(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.R2);
            this.f2116a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i12 = 0; i12 < indexCount; i12++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i12);
                if (index == 1) {
                    this.f2119d = typedArrayObtainStyledAttributes.getFloat(index, this.f2119d);
                } else if (index == 0) {
                    int i13 = typedArrayObtainStyledAttributes.getInt(index, this.f2117b);
                    this.f2117b = i13;
                    this.f2117b = b.f2060d[i13];
                } else if (index == 4) {
                    this.f2118c = typedArrayObtainStyledAttributes.getInt(index, this.f2118c);
                } else if (index == 3) {
                    this.f2120e = typedArrayObtainStyledAttributes.getFloat(index, this.f2120e);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static class e {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final SparseIntArray f2121n;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f2122a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f2123b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f2124c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f2125d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f2126e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f2127f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f2128g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f2129h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f2130i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f2131j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f2132k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f2133l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public float f2134m;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f2121n = sparseIntArray;
            sparseIntArray.append(6, 1);
            sparseIntArray.append(7, 2);
            sparseIntArray.append(8, 3);
            sparseIntArray.append(4, 4);
            sparseIntArray.append(5, 5);
            sparseIntArray.append(0, 6);
            sparseIntArray.append(1, 7);
            sparseIntArray.append(2, 8);
            sparseIntArray.append(3, 9);
            sparseIntArray.append(9, 10);
            sparseIntArray.append(10, 11);
        }

        public final void a(e eVar) {
            this.f2122a = eVar.f2122a;
            this.f2123b = eVar.f2123b;
            this.f2124c = eVar.f2124c;
            this.f2125d = eVar.f2125d;
            this.f2126e = eVar.f2126e;
            this.f2127f = eVar.f2127f;
            this.f2128g = eVar.f2128g;
            this.f2129h = eVar.f2129h;
            this.f2130i = eVar.f2130i;
            this.f2131j = eVar.f2131j;
            this.f2132k = eVar.f2132k;
            this.f2133l = eVar.f2133l;
            this.f2134m = eVar.f2134m;
        }

        public final void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.R3);
            this.f2122a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i12 = 0; i12 < indexCount; i12++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i12);
                switch (f2121n.get(index)) {
                    case 1:
                        this.f2123b = typedArrayObtainStyledAttributes.getFloat(index, this.f2123b);
                        break;
                    case 2:
                        this.f2124c = typedArrayObtainStyledAttributes.getFloat(index, this.f2124c);
                        break;
                    case 3:
                        this.f2125d = typedArrayObtainStyledAttributes.getFloat(index, this.f2125d);
                        break;
                    case 4:
                        this.f2126e = typedArrayObtainStyledAttributes.getFloat(index, this.f2126e);
                        break;
                    case 5:
                        this.f2127f = typedArrayObtainStyledAttributes.getFloat(index, this.f2127f);
                        break;
                    case 6:
                        this.f2128g = typedArrayObtainStyledAttributes.getDimension(index, this.f2128g);
                        break;
                    case 7:
                        this.f2129h = typedArrayObtainStyledAttributes.getDimension(index, this.f2129h);
                        break;
                    case 8:
                        this.f2130i = typedArrayObtainStyledAttributes.getDimension(index, this.f2130i);
                        break;
                    case 9:
                        this.f2131j = typedArrayObtainStyledAttributes.getDimension(index, this.f2131j);
                        break;
                    case 10:
                        this.f2132k = typedArrayObtainStyledAttributes.getDimension(index, this.f2132k);
                        break;
                    case 11:
                        this.f2133l = true;
                        this.f2134m = typedArrayObtainStyledAttributes.getDimension(index, this.f2134m);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f2061e = sparseIntArray;
        sparseIntArray.append(77, 25);
        sparseIntArray.append(78, 26);
        sparseIntArray.append(80, 29);
        sparseIntArray.append(81, 30);
        sparseIntArray.append(87, 36);
        sparseIntArray.append(86, 35);
        sparseIntArray.append(59, 4);
        sparseIntArray.append(58, 3);
        sparseIntArray.append(56, 1);
        sparseIntArray.append(95, 6);
        sparseIntArray.append(96, 7);
        sparseIntArray.append(66, 17);
        sparseIntArray.append(67, 18);
        sparseIntArray.append(68, 19);
        sparseIntArray.append(0, 27);
        sparseIntArray.append(82, 32);
        sparseIntArray.append(83, 33);
        sparseIntArray.append(65, 10);
        sparseIntArray.append(64, 9);
        sparseIntArray.append(99, 13);
        sparseIntArray.append(102, 16);
        sparseIntArray.append(100, 14);
        sparseIntArray.append(97, 11);
        sparseIntArray.append(101, 15);
        sparseIntArray.append(98, 12);
        sparseIntArray.append(90, 40);
        sparseIntArray.append(75, 39);
        sparseIntArray.append(74, 41);
        sparseIntArray.append(89, 42);
        sparseIntArray.append(73, 20);
        sparseIntArray.append(88, 37);
        sparseIntArray.append(63, 5);
        sparseIntArray.append(76, 82);
        sparseIntArray.append(85, 82);
        sparseIntArray.append(79, 82);
        sparseIntArray.append(57, 82);
        sparseIntArray.append(55, 82);
        sparseIntArray.append(5, 24);
        sparseIntArray.append(7, 28);
        sparseIntArray.append(23, 31);
        sparseIntArray.append(24, 8);
        sparseIntArray.append(6, 34);
        sparseIntArray.append(8, 2);
        sparseIntArray.append(3, 23);
        sparseIntArray.append(4, 21);
        sparseIntArray.append(2, 22);
        sparseIntArray.append(13, 43);
        sparseIntArray.append(26, 44);
        sparseIntArray.append(21, 45);
        sparseIntArray.append(22, 46);
        sparseIntArray.append(20, 60);
        sparseIntArray.append(18, 47);
        sparseIntArray.append(19, 48);
        sparseIntArray.append(14, 49);
        sparseIntArray.append(15, 50);
        sparseIntArray.append(16, 51);
        sparseIntArray.append(17, 52);
        sparseIntArray.append(25, 53);
        sparseIntArray.append(91, 54);
        sparseIntArray.append(69, 55);
        sparseIntArray.append(92, 56);
        sparseIntArray.append(70, 57);
        sparseIntArray.append(93, 58);
        sparseIntArray.append(71, 59);
        sparseIntArray.append(60, 61);
        sparseIntArray.append(62, 62);
        sparseIntArray.append(61, 63);
        sparseIntArray.append(27, 64);
        sparseIntArray.append(107, 65);
        sparseIntArray.append(34, 66);
        sparseIntArray.append(108, 67);
        sparseIntArray.append(104, 79);
        sparseIntArray.append(1, 38);
        sparseIntArray.append(103, 68);
        sparseIntArray.append(94, 69);
        sparseIntArray.append(72, 70);
        sparseIntArray.append(31, 71);
        sparseIntArray.append(29, 72);
        sparseIntArray.append(30, 73);
        sparseIntArray.append(32, 74);
        sparseIntArray.append(28, 75);
        sparseIntArray.append(105, 76);
        sparseIntArray.append(84, 77);
        sparseIntArray.append(109, 78);
        sparseIntArray.append(54, 80);
        sparseIntArray.append(53, 81);
    }

    public static int[] f(Barrier barrier, String str) {
        int iIntValue;
        Object designInformation;
        String[] strArrSplit = str.split(",");
        Context context = barrier.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i12 = 0;
        int i13 = 0;
        while (i12 < strArrSplit.length) {
            String strTrim = strArrSplit[i12].trim();
            try {
                iIntValue = androidx.constraintlayout.widget.d.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && barrier.isInEditMode() && (barrier.getParent() instanceof ConstraintLayout) && (designInformation = ((ConstraintLayout) barrier.getParent()).getDesignInformation(0, strTrim)) != null && (designInformation instanceof Integer)) {
                iIntValue = ((Integer) designInformation).intValue();
            }
            iArr[i13] = iIntValue;
            i12++;
            i13++;
        }
        return i13 != strArrSplit.length ? Arrays.copyOf(iArr, i13) : iArr;
    }

    public static a g(Context context, AttributeSet attributeSet) {
        a aVar = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.f25015f0);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i12 = 0; i12 < indexCount; i12++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i12);
            d dVar = aVar.f2066b;
            c cVar = aVar.f2067c;
            e eVar = aVar.f2069e;
            C0023b c0023b = aVar.f2068d;
            if (index != 1 && 23 != index && 24 != index) {
                cVar.f2109a = true;
                c0023b.f2074b = true;
                dVar.f2116a = true;
                eVar.f2122a = true;
            }
            SparseIntArray sparseIntArray = f2061e;
            switch (sparseIntArray.get(index)) {
                case 1:
                    c0023b.f2097p = l(typedArrayObtainStyledAttributes, index, c0023b.f2097p);
                    break;
                case 2:
                    c0023b.G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0023b.G);
                    break;
                case 3:
                    c0023b.f2096o = l(typedArrayObtainStyledAttributes, index, c0023b.f2096o);
                    break;
                case 4:
                    c0023b.f2095n = l(typedArrayObtainStyledAttributes, index, c0023b.f2095n);
                    break;
                case 5:
                    c0023b.f2104w = typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 6:
                    c0023b.A = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0023b.A);
                    break;
                case 7:
                    c0023b.B = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0023b.B);
                    break;
                case 8:
                    c0023b.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0023b.H);
                    break;
                case 9:
                    c0023b.f2101t = l(typedArrayObtainStyledAttributes, index, c0023b.f2101t);
                    break;
                case 10:
                    c0023b.f2100s = l(typedArrayObtainStyledAttributes, index, c0023b.f2100s);
                    break;
                case 11:
                    c0023b.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0023b.M);
                    break;
                case 12:
                    c0023b.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0023b.N);
                    break;
                case 13:
                    c0023b.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0023b.J);
                    break;
                case 14:
                    c0023b.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0023b.L);
                    break;
                case 15:
                    c0023b.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0023b.O);
                    break;
                case 16:
                    c0023b.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0023b.K);
                    break;
                case 17:
                    c0023b.f2080e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0023b.f2080e);
                    break;
                case 18:
                    c0023b.f2082f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0023b.f2082f);
                    break;
                case 19:
                    c0023b.f2084g = typedArrayObtainStyledAttributes.getFloat(index, c0023b.f2084g);
                    break;
                case 20:
                    c0023b.f2102u = typedArrayObtainStyledAttributes.getFloat(index, c0023b.f2102u);
                    break;
                case 21:
                    c0023b.f2078d = typedArrayObtainStyledAttributes.getLayoutDimension(index, c0023b.f2078d);
                    break;
                case 22:
                    int i13 = typedArrayObtainStyledAttributes.getInt(index, dVar.f2117b);
                    dVar.f2117b = i13;
                    dVar.f2117b = f2060d[i13];
                    break;
                case 23:
                    c0023b.f2076c = typedArrayObtainStyledAttributes.getLayoutDimension(index, c0023b.f2076c);
                    break;
                case 24:
                    c0023b.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0023b.D);
                    break;
                case 25:
                    c0023b.f2086h = l(typedArrayObtainStyledAttributes, index, c0023b.f2086h);
                    break;
                case 26:
                    c0023b.f2088i = l(typedArrayObtainStyledAttributes, index, c0023b.f2088i);
                    break;
                case 27:
                    c0023b.C = typedArrayObtainStyledAttributes.getInt(index, c0023b.C);
                    break;
                case 28:
                    c0023b.E = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0023b.E);
                    break;
                case 29:
                    c0023b.f2090j = l(typedArrayObtainStyledAttributes, index, c0023b.f2090j);
                    break;
                case 30:
                    c0023b.f2092k = l(typedArrayObtainStyledAttributes, index, c0023b.f2092k);
                    break;
                case 31:
                    c0023b.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0023b.I);
                    break;
                case 32:
                    c0023b.f2098q = l(typedArrayObtainStyledAttributes, index, c0023b.f2098q);
                    break;
                case 33:
                    c0023b.f2099r = l(typedArrayObtainStyledAttributes, index, c0023b.f2099r);
                    break;
                case 34:
                    c0023b.F = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0023b.F);
                    break;
                case ErrorCodes.TOO_MANY_MATCHING_METHODS_FOR_GETTING_INSTANCE /* 35 */:
                    c0023b.f2094m = l(typedArrayObtainStyledAttributes, index, c0023b.f2094m);
                    break;
                case 36:
                    c0023b.f2093l = l(typedArrayObtainStyledAttributes, index, c0023b.f2093l);
                    break;
                case 37:
                    c0023b.f2103v = typedArrayObtainStyledAttributes.getFloat(index, c0023b.f2103v);
                    break;
                case ErrorCodes.METHOD_GET_INSTANCE_NOT_STATIC /* 38 */:
                    aVar.f2065a = typedArrayObtainStyledAttributes.getResourceId(index, aVar.f2065a);
                    break;
                case 39:
                    c0023b.Q = typedArrayObtainStyledAttributes.getFloat(index, c0023b.Q);
                    break;
                case 40:
                    c0023b.P = typedArrayObtainStyledAttributes.getFloat(index, c0023b.P);
                    break;
                case 41:
                    c0023b.R = typedArrayObtainStyledAttributes.getInt(index, c0023b.R);
                    break;
                case 42:
                    c0023b.S = typedArrayObtainStyledAttributes.getInt(index, c0023b.S);
                    break;
                case CrashStatKey.ANR_BG_CRASH_TIMES /* 43 */:
                    dVar.f2119d = typedArrayObtainStyledAttributes.getFloat(index, dVar.f2119d);
                    break;
                case 44:
                    eVar.f2133l = true;
                    eVar.f2134m = typedArrayObtainStyledAttributes.getDimension(index, eVar.f2134m);
                    break;
                case CrashStatKey.ANR_FAKE_BG_TIMES /* 45 */:
                    eVar.f2124c = typedArrayObtainStyledAttributes.getFloat(index, eVar.f2124c);
                    break;
                case CrashStatKey.UNEXP_CRASH_JAVA_TIMES /* 46 */:
                    eVar.f2125d = typedArrayObtainStyledAttributes.getFloat(index, eVar.f2125d);
                    break;
                case CrashStatKey.UNEXP_CRASH_NATIVE_TIMES /* 47 */:
                    eVar.f2126e = typedArrayObtainStyledAttributes.getFloat(index, eVar.f2126e);
                    break;
                case 48:
                    eVar.f2127f = typedArrayObtainStyledAttributes.getFloat(index, eVar.f2127f);
                    break;
                case CrashStatKey.UNEXP_EXCESSIVE_RESOURCE_USAGE_TIMES /* 49 */:
                    eVar.f2128g = typedArrayObtainStyledAttributes.getDimension(index, eVar.f2128g);
                    break;
                case 50:
                    eVar.f2129h = typedArrayObtainStyledAttributes.getDimension(index, eVar.f2129h);
                    break;
                case 51:
                    eVar.f2130i = typedArrayObtainStyledAttributes.getDimension(index, eVar.f2130i);
                    break;
                case 52:
                    eVar.f2131j = typedArrayObtainStyledAttributes.getDimension(index, eVar.f2131j);
                    break;
                case 53:
                    eVar.f2132k = typedArrayObtainStyledAttributes.getDimension(index, eVar.f2132k);
                    break;
                case 54:
                    c0023b.T = typedArrayObtainStyledAttributes.getInt(index, c0023b.T);
                    break;
                case CrashStatKey.UNEXP_PERMISSION_CHANGE_TIMES /* 55 */:
                    c0023b.U = typedArrayObtainStyledAttributes.getInt(index, c0023b.U);
                    break;
                case CrashStatKey.UNEXP_USER_REQUESTED_TIMES /* 56 */:
                    c0023b.V = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0023b.V);
                    break;
                case CrashStatKey.UNEXP_USER_STOPPED_TIMES /* 57 */:
                    c0023b.W = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0023b.W);
                    break;
                case 58:
                    c0023b.X = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0023b.X);
                    break;
                case EventCenter.EVENT_HONOR_STABILITY_ANR /* 59 */:
                    c0023b.Y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0023b.Y);
                    break;
                case 60:
                    eVar.f2123b = typedArrayObtainStyledAttributes.getFloat(index, eVar.f2123b);
                    break;
                case EventCenter.EVENT_HONOR_KILLED /* 61 */:
                    c0023b.f2105x = l(typedArrayObtainStyledAttributes, index, c0023b.f2105x);
                    break;
                case 62:
                    c0023b.f2106y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0023b.f2106y);
                    break;
                case UCCore.DELETE_CORE_POLICY_ALL /* 63 */:
                    c0023b.f2107z = typedArrayObtainStyledAttributes.getFloat(index, c0023b.f2107z);
                    break;
                case 64:
                    cVar.f2110b = l(typedArrayObtainStyledAttributes, index, cVar.f2110b);
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        cVar.f2111c = typedArrayObtainStyledAttributes.getString(index);
                    } else {
                        cVar.f2111c = j1.c.f56835c[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                    }
                    break;
                case 66:
                    cVar.f2113e = typedArrayObtainStyledAttributes.getInt(index, 0);
                    break;
                case 67:
                    cVar.f2115g = typedArrayObtainStyledAttributes.getFloat(index, cVar.f2115g);
                    break;
                case DiskCachePriority.TOP_USED_4 /* 68 */:
                    dVar.f2120e = typedArrayObtainStyledAttributes.getFloat(index, dVar.f2120e);
                    break;
                case 69:
                    c0023b.Z = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                    break;
                case r.FROM_UC_WEBVIEW /* 70 */:
                    c0023b.f2073a0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                    break;
                case r.FROM_UC_WEBVIEW_E /* 71 */:
                    break;
                case r.FROM_UC_WEBVIEW_PAGECACHE /* 72 */:
                    c0023b.f2075b0 = typedArrayObtainStyledAttributes.getInt(index, c0023b.f2075b0);
                    break;
                case 73:
                    c0023b.f2077c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0023b.f2077c0);
                    break;
                case 74:
                    c0023b.f2083f0 = typedArrayObtainStyledAttributes.getString(index);
                    break;
                case v0.b.MEDIUM_LIMITED_MAX_APP_NUM /* 75 */:
                    c0023b.f2091j0 = typedArrayObtainStyledAttributes.getBoolean(index, c0023b.f2091j0);
                    break;
                case 76:
                    cVar.f2112d = typedArrayObtainStyledAttributes.getInt(index, cVar.f2112d);
                    break;
                case 77:
                    c0023b.f2085g0 = typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 78:
                    dVar.f2118c = typedArrayObtainStyledAttributes.getInt(index, dVar.f2118c);
                    break;
                case 79:
                    cVar.f2114f = typedArrayObtainStyledAttributes.getFloat(index, cVar.f2114f);
                    break;
                case 80:
                    c0023b.f2087h0 = typedArrayObtainStyledAttributes.getBoolean(index, c0023b.f2087h0);
                    break;
                case EventCenter.EVENT_CPU_LOAD /* 81 */:
                    c0023b.f2089i0 = typedArrayObtainStyledAttributes.getBoolean(index, c0023b.f2089i0);
                    break;
                case 82:
                    Integer.toHexString(index);
                    sparseIntArray.get(index);
                    break;
                default:
                    Integer.toHexString(index);
                    sparseIntArray.get(index);
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    public static int l(TypedArray typedArray, int i12, int i13) {
        int resourceId = typedArray.getResourceId(i12, i13);
        return resourceId == -1 ? typedArray.getInt(i12, -1) : resourceId;
    }

    public static String n(int i12) {
        switch (i12) {
            case 1:
                return Constants.Event.PARAM_DIRECTION_LEFT;
            case 2:
                return Constants.Event.PARAM_DIRECTION_RIGHT;
            case 3:
                return ProtocolConst.VAL_CORNER_TYPE_TOP;
            case 4:
                return ProtocolConst.VAL_CORNER_TYPE_BOTTOM;
            case 5:
                return "baseline";
            case 6:
                return "start";
            case 7:
                return "end";
            default:
                return "undefined";
        }
    }

    public final void a(MotionLayout motionLayout) {
        int childCount = motionLayout.getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = motionLayout.getChildAt(i12);
            int id = childAt.getId();
            HashMap<Integer, a> map = this.f2064c;
            if (!map.containsKey(Integer.valueOf(id))) {
                androidx.constraintlayout.motion.widget.a.c(childAt);
            } else {
                if (this.f2063b && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (map.containsKey(Integer.valueOf(id))) {
                    ConstraintAttribute.f(childAt, map.get(Integer.valueOf(id)).f2070f);
                }
            }
        }
    }

    public final void b(ConstraintLayout constraintLayout) {
        c(constraintLayout);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    public final void c(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        HashMap<Integer, a> map = this.f2064c;
        HashSet<Integer> hashSet = new HashSet(map.keySet());
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = constraintLayout.getChildAt(i12);
            int id = childAt.getId();
            if (!map.containsKey(Integer.valueOf(id))) {
                androidx.constraintlayout.motion.widget.a.c(childAt);
            } else {
                if (this.f2063b && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1 && map.containsKey(Integer.valueOf(id))) {
                    hashSet.remove(Integer.valueOf(id));
                    a aVar = map.get(Integer.valueOf(id));
                    if (childAt instanceof Barrier) {
                        aVar.f2068d.f2079d0 = 1;
                    }
                    int i13 = aVar.f2068d.f2079d0;
                    if (i13 != -1 && i13 == 1) {
                        Barrier barrier = (Barrier) childAt;
                        barrier.setId(id);
                        C0023b c0023b = aVar.f2068d;
                        barrier.setType(c0023b.f2075b0);
                        barrier.setMargin(c0023b.f2077c0);
                        barrier.setAllowsGoneWidget(c0023b.f2091j0);
                        int[] iArr = c0023b.f2081e0;
                        if (iArr != null) {
                            barrier.setReferencedIds(iArr);
                        } else {
                            String str = c0023b.f2083f0;
                            if (str != null) {
                                int[] iArrF = f(barrier, str);
                                c0023b.f2081e0 = iArrF;
                                barrier.setReferencedIds(iArrF);
                            }
                        }
                    }
                    ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
                    layoutParams.a();
                    aVar.a(layoutParams);
                    ConstraintAttribute.f(childAt, aVar.f2070f);
                    childAt.setLayoutParams(layoutParams);
                    d dVar = aVar.f2066b;
                    if (dVar.f2118c == 0) {
                        childAt.setVisibility(dVar.f2117b);
                    }
                    childAt.setAlpha(dVar.f2119d);
                    e eVar = aVar.f2069e;
                    childAt.setRotation(eVar.f2123b);
                    childAt.setRotationX(eVar.f2124c);
                    childAt.setRotationY(eVar.f2125d);
                    childAt.setScaleX(eVar.f2126e);
                    childAt.setScaleY(eVar.f2127f);
                    if (!Float.isNaN(eVar.f2128g)) {
                        childAt.setPivotX(eVar.f2128g);
                    }
                    if (!Float.isNaN(eVar.f2129h)) {
                        childAt.setPivotY(eVar.f2129h);
                    }
                    childAt.setTranslationX(eVar.f2130i);
                    childAt.setTranslationY(eVar.f2131j);
                    childAt.setTranslationZ(eVar.f2132k);
                    if (eVar.f2133l) {
                        childAt.setElevation(eVar.f2134m);
                    }
                }
            }
        }
        for (Integer num : hashSet) {
            a aVar2 = map.get(num);
            C0023b c0023b2 = aVar2.f2068d;
            int i14 = c0023b2.f2079d0;
            if (i14 != -1 && i14 == 1) {
                Barrier barrier2 = new Barrier(constraintLayout.getContext());
                barrier2.setId(num.intValue());
                int[] iArr2 = c0023b2.f2081e0;
                if (iArr2 != null) {
                    barrier2.setReferencedIds(iArr2);
                } else {
                    String str2 = c0023b2.f2083f0;
                    if (str2 != null) {
                        int[] iArrF2 = f(barrier2, str2);
                        c0023b2.f2081e0 = iArrF2;
                        barrier2.setReferencedIds(iArrF2);
                    }
                }
                barrier2.setType(c0023b2.f2075b0);
                barrier2.setMargin(c0023b2.f2077c0);
                ConstraintLayout.LayoutParams layoutParamsGenerateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                barrier2.validateParams();
                aVar2.a(layoutParamsGenerateDefaultLayoutParams);
                constraintLayout.addView(barrier2, layoutParamsGenerateDefaultLayoutParams);
            }
            if (c0023b2.f2072a) {
                View guideline = new Guideline(constraintLayout.getContext());
                guideline.setId(num.intValue());
                ConstraintLayout.LayoutParams layoutParamsGenerateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                aVar2.a(layoutParamsGenerateDefaultLayoutParams2);
                constraintLayout.addView(guideline, layoutParamsGenerateDefaultLayoutParams2);
            }
        }
    }

    public final void d(ConstraintLayout constraintLayout) {
        int i12;
        b bVar = this;
        int childCount = constraintLayout.getChildCount();
        HashMap<Integer, a> map = bVar.f2064c;
        map.clear();
        int i13 = 0;
        while (i13 < childCount) {
            View childAt = constraintLayout.getChildAt(i13);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
            int id = childAt.getId();
            if (bVar.f2063b && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!map.containsKey(Integer.valueOf(id))) {
                map.put(Integer.valueOf(id), new a());
            }
            a aVar = map.get(Integer.valueOf(id));
            HashMap<String, ConstraintAttribute> map2 = bVar.f2062a;
            HashMap<String, ConstraintAttribute> map3 = new HashMap<>();
            Class<?> cls = childAt.getClass();
            for (String str : map2.keySet()) {
                ConstraintAttribute constraintAttribute = map2.get(str);
                try {
                    if (str.equals("BackgroundColor")) {
                        map3.put(str, new ConstraintAttribute(constraintAttribute, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor())));
                        i12 = childCount;
                    } else {
                        i12 = childCount;
                        try {
                            map3.put(str, new ConstraintAttribute(constraintAttribute, cls.getMethod("getMap" + str, new Class[0]).invoke(childAt, new Object[0])));
                        } catch (IllegalAccessException e12) {
                            e = e12;
                            e.printStackTrace();
                        } catch (NoSuchMethodException e13) {
                            e = e13;
                            e.printStackTrace();
                        } catch (InvocationTargetException e14) {
                            e = e14;
                            e.printStackTrace();
                        }
                    }
                } catch (IllegalAccessException e15) {
                    e = e15;
                    i12 = childCount;
                } catch (NoSuchMethodException e16) {
                    e = e16;
                    i12 = childCount;
                } catch (InvocationTargetException e17) {
                    e = e17;
                    i12 = childCount;
                }
                childCount = i12;
            }
            int i14 = childCount;
            aVar.f2070f = map3;
            aVar.b(id, layoutParams);
            int visibility = childAt.getVisibility();
            d dVar = aVar.f2066b;
            dVar.f2117b = visibility;
            dVar.f2119d = childAt.getAlpha();
            float rotation = childAt.getRotation();
            e eVar = aVar.f2069e;
            eVar.f2123b = rotation;
            eVar.f2124c = childAt.getRotationX();
            eVar.f2125d = childAt.getRotationY();
            eVar.f2126e = childAt.getScaleX();
            eVar.f2127f = childAt.getScaleY();
            float pivotX = childAt.getPivotX();
            float pivotY = childAt.getPivotY();
            if (pivotX != 0.0d || pivotY != 0.0d) {
                eVar.f2128g = pivotX;
                eVar.f2129h = pivotY;
            }
            eVar.f2130i = childAt.getTranslationX();
            eVar.f2131j = childAt.getTranslationY();
            eVar.f2132k = childAt.getTranslationZ();
            if (eVar.f2133l) {
                eVar.f2134m = childAt.getElevation();
            }
            if (childAt instanceof Barrier) {
                Barrier barrier = (Barrier) childAt;
                boolean zAllowsGoneWidget = barrier.allowsGoneWidget();
                C0023b c0023b = aVar.f2068d;
                c0023b.f2091j0 = zAllowsGoneWidget;
                c0023b.f2081e0 = barrier.getReferencedIds();
                c0023b.f2075b0 = barrier.getType();
                c0023b.f2077c0 = barrier.getMargin();
            }
            i13++;
            bVar = this;
            childCount = i14;
        }
    }

    public final void e(int i12, int i13) {
        HashMap<Integer, a> map = this.f2064c;
        if (!map.containsKey(2131364379)) {
            map.put(2131364379, new a());
        }
        a aVar = map.get(2131364379);
        switch (i12) {
            case 1:
                if (i13 == 1) {
                    C0023b c0023b = aVar.f2068d;
                    c0023b.f2086h = 0;
                    c0023b.f2088i = -1;
                    return;
                } else if (i13 == 2) {
                    C0023b c0023b2 = aVar.f2068d;
                    c0023b2.f2088i = 0;
                    c0023b2.f2086h = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("left to " + n(i13) + " undefined");
                }
            case 2:
                if (i13 == 1) {
                    C0023b c0023b3 = aVar.f2068d;
                    c0023b3.f2090j = 0;
                    c0023b3.f2092k = -1;
                    return;
                } else if (i13 == 2) {
                    C0023b c0023b4 = aVar.f2068d;
                    c0023b4.f2092k = 0;
                    c0023b4.f2090j = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + n(i13) + " undefined");
                }
            case 3:
                if (i13 == 3) {
                    C0023b c0023b5 = aVar.f2068d;
                    c0023b5.f2093l = 0;
                    c0023b5.f2094m = -1;
                    c0023b5.f2097p = -1;
                    return;
                }
                if (i13 != 4) {
                    throw new IllegalArgumentException("right to " + n(i13) + " undefined");
                }
                C0023b c0023b6 = aVar.f2068d;
                c0023b6.f2094m = 0;
                c0023b6.f2093l = -1;
                c0023b6.f2097p = -1;
                return;
            case 4:
                if (i13 == 4) {
                    C0023b c0023b7 = aVar.f2068d;
                    c0023b7.f2096o = 0;
                    c0023b7.f2095n = -1;
                    c0023b7.f2097p = -1;
                    return;
                }
                if (i13 != 3) {
                    throw new IllegalArgumentException("right to " + n(i13) + " undefined");
                }
                C0023b c0023b8 = aVar.f2068d;
                c0023b8.f2095n = 0;
                c0023b8.f2096o = -1;
                c0023b8.f2097p = -1;
                return;
            case 5:
                if (i13 != 5) {
                    throw new IllegalArgumentException("right to " + n(i13) + " undefined");
                }
                C0023b c0023b9 = aVar.f2068d;
                c0023b9.f2097p = 0;
                c0023b9.f2096o = -1;
                c0023b9.f2095n = -1;
                c0023b9.f2093l = -1;
                c0023b9.f2094m = -1;
                return;
            case 6:
                if (i13 == 6) {
                    C0023b c0023b10 = aVar.f2068d;
                    c0023b10.f2099r = 0;
                    c0023b10.f2098q = -1;
                    return;
                } else if (i13 == 7) {
                    C0023b c0023b11 = aVar.f2068d;
                    c0023b11.f2098q = 0;
                    c0023b11.f2099r = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + n(i13) + " undefined");
                }
            case 7:
                if (i13 == 7) {
                    C0023b c0023b12 = aVar.f2068d;
                    c0023b12.f2101t = 0;
                    c0023b12.f2100s = -1;
                    return;
                } else if (i13 == 6) {
                    C0023b c0023b13 = aVar.f2068d;
                    c0023b13.f2100s = 0;
                    c0023b13.f2101t = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + n(i13) + " undefined");
                }
            default:
                throw new IllegalArgumentException(n(i12) + " to " + n(i13) + " unknown");
        }
    }

    public final a h(int i12) {
        HashMap<Integer, a> map = this.f2064c;
        if (!map.containsKey(Integer.valueOf(i12))) {
            map.put(Integer.valueOf(i12), new a());
        }
        return map.get(Integer.valueOf(i12));
    }

    public final a i(int i12) {
        HashMap<Integer, a> map = this.f2064c;
        if (map.containsKey(Integer.valueOf(i12))) {
            return map.get(Integer.valueOf(i12));
        }
        return null;
    }

    public final void j(int i12, Context context) {
        XmlResourceParser xml = context.getResources().getXml(i12);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    a aVarG = g(context, Xml.asAttributeSet(xml));
                    if (name.equalsIgnoreCase("Guideline")) {
                        aVarG.f2068d.f2072a = true;
                    }
                    this.f2064c.put(Integer.valueOf(aVarG.f2065a), aVarG);
                }
            }
        } catch (IOException e12) {
            e12.printStackTrace();
        } catch (XmlPullParserException e13) {
            e13.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0096  */
    public final void k(Context context, XmlResourceParser xmlResourceParser) {
        try {
            int eventType = xmlResourceParser.getEventType();
            a aVarG = null;
            while (eventType != 1) {
                if (eventType != 0) {
                    if (eventType == 2) {
                        switch (xmlResourceParser.getName()) {
                            case "Constraint":
                                aVarG = g(context, Xml.asAttributeSet(xmlResourceParser));
                                break;
                            case "Guideline":
                                aVarG = g(context, Xml.asAttributeSet(xmlResourceParser));
                                C0023b c0023b = aVarG.f2068d;
                                c0023b.f2072a = true;
                                c0023b.f2074b = true;
                                break;
                            case "Barrier":
                                aVarG = g(context, Xml.asAttributeSet(xmlResourceParser));
                                aVarG.f2068d.f2079d0 = 1;
                                break;
                            case "PropertySet":
                                if (aVarG == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                                aVarG.f2066b.a(context, Xml.asAttributeSet(xmlResourceParser));
                                break;
                                break;
                            case "Transform":
                                if (aVarG == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                                aVarG.f2069e.b(context, Xml.asAttributeSet(xmlResourceParser));
                                break;
                                break;
                            case "Layout":
                                if (aVarG == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                                aVarG.f2068d.b(context, Xml.asAttributeSet(xmlResourceParser));
                                break;
                                break;
                            case "Motion":
                                if (aVarG == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                                aVarG.f2067c.b(context, Xml.asAttributeSet(xmlResourceParser));
                                break;
                                break;
                            case "CustomAttribute":
                                if (aVarG == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                                ConstraintAttribute.e(context, xmlResourceParser, aVarG.f2070f);
                                break;
                                break;
                        }
                    } else if (eventType != 3) {
                        continue;
                    } else {
                        String name = xmlResourceParser.getName();
                        if ("ConstraintSet".equals(name)) {
                            return;
                        }
                        if (name.equalsIgnoreCase("Constraint")) {
                            this.f2064c.put(Integer.valueOf(aVarG.f2065a), aVarG);
                            aVarG = null;
                        }
                    }
                } else {
                    xmlResourceParser.getName();
                }
                eventType = xmlResourceParser.next();
            }
        } catch (IOException e12) {
            e12.printStackTrace();
        } catch (XmlPullParserException e13) {
            e13.printStackTrace();
        }
    }

    public final void m(int i12) {
        h(2131364379).f2068d.F = i12;
    }
}
