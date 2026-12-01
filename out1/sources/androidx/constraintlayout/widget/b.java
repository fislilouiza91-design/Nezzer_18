package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.taobao.windvane.jsbridge.utils.StatusBarUtils;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.constraintlayout.motion.widget.MotionLayout;
import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.aliexpresshd.data.model.AgooPushMessageRecallInfo;
import com.alibaba.fastjson.parser.JSONToken;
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
    public static final int[] f1532d = {0, 4, 8};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final SparseIntArray f1533e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap<String, ConstraintAttribute> f1534a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1535b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap<Integer, a> f1536c = new HashMap<>();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1537a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d f1538b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final c f1539c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final C0012b f1540d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final e f1541e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public HashMap<String, ConstraintAttribute> f1542f;

        public a() {
            d dVar = new d();
            dVar.f1588a = false;
            dVar.f1589b = 0;
            dVar.f1590c = 0;
            dVar.f1591d = 1.0f;
            dVar.f1592e = Float.NaN;
            this.f1538b = dVar;
            c cVar = new c();
            cVar.f1581a = false;
            cVar.f1582b = -1;
            cVar.f1583c = null;
            cVar.f1584d = -1;
            cVar.f1585e = 0;
            cVar.f1586f = Float.NaN;
            cVar.f1587g = Float.NaN;
            this.f1539c = cVar;
            C0012b c0012b = new C0012b();
            c0012b.f1544a = false;
            c0012b.f1546b = false;
            c0012b.f1552e = -1;
            c0012b.f1554f = -1;
            c0012b.f1556g = -1.0f;
            c0012b.f1558h = -1;
            c0012b.f1560i = -1;
            c0012b.f1562j = -1;
            c0012b.f1564k = -1;
            c0012b.f1565l = -1;
            c0012b.f1566m = -1;
            c0012b.f1567n = -1;
            c0012b.f1568o = -1;
            c0012b.f1569p = -1;
            c0012b.f1570q = -1;
            c0012b.f1571r = -1;
            c0012b.f1572s = -1;
            c0012b.f1573t = -1;
            c0012b.f1574u = 0.5f;
            c0012b.f1575v = 0.5f;
            c0012b.f1576w = null;
            c0012b.f1577x = -1;
            c0012b.f1578y = 0;
            c0012b.f1579z = 0.0f;
            c0012b.A = -1;
            c0012b.B = -1;
            c0012b.C = -1;
            c0012b.D = -1;
            c0012b.E = -1;
            c0012b.F = -1;
            c0012b.G = -1;
            c0012b.H = -1;
            c0012b.I = -1;
            c0012b.J = -1;
            c0012b.K = -1;
            c0012b.L = -1;
            c0012b.M = -1;
            c0012b.N = -1;
            c0012b.O = -1;
            c0012b.P = -1.0f;
            c0012b.Q = -1.0f;
            c0012b.R = 0;
            c0012b.S = 0;
            c0012b.T = 0;
            c0012b.U = 0;
            c0012b.V = -1;
            c0012b.W = -1;
            c0012b.X = -1;
            c0012b.Y = -1;
            c0012b.Z = 1.0f;
            c0012b.f1545a0 = 1.0f;
            c0012b.f1547b0 = -1;
            c0012b.f1549c0 = 0;
            c0012b.f1551d0 = -1;
            c0012b.f1559h0 = false;
            c0012b.f1561i0 = false;
            c0012b.f1563j0 = true;
            this.f1540d = c0012b;
            e eVar = new e();
            eVar.f1594a = false;
            eVar.f1595b = 0.0f;
            eVar.f1596c = 0.0f;
            eVar.f1597d = 0.0f;
            eVar.f1598e = 1.0f;
            eVar.f1599f = 1.0f;
            eVar.f1600g = Float.NaN;
            eVar.f1601h = Float.NaN;
            eVar.f1602i = 0.0f;
            eVar.f1603j = 0.0f;
            eVar.f1604k = 0.0f;
            eVar.f1605l = false;
            eVar.f1606m = 0.0f;
            this.f1541e = eVar;
            this.f1542f = new HashMap<>();
        }

        public final void a(ConstraintLayout.LayoutParams layoutParams) {
            C0012b c0012b = this.f1540d;
            layoutParams.f1457d = c0012b.f1558h;
            layoutParams.f1459e = c0012b.f1560i;
            layoutParams.f1461f = c0012b.f1562j;
            layoutParams.f1463g = c0012b.f1564k;
            layoutParams.f1465h = c0012b.f1565l;
            layoutParams.f1467i = c0012b.f1566m;
            layoutParams.f1469j = c0012b.f1567n;
            layoutParams.f1471k = c0012b.f1568o;
            layoutParams.f1473l = c0012b.f1569p;
            layoutParams.f1478p = c0012b.f1570q;
            layoutParams.f1479q = c0012b.f1571r;
            layoutParams.f1480r = c0012b.f1572s;
            layoutParams.f1481s = c0012b.f1573t;
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = c0012b.D;
            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = c0012b.E;
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = c0012b.F;
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = c0012b.G;
            layoutParams.f1486x = c0012b.O;
            layoutParams.f1487y = c0012b.N;
            layoutParams.f1483u = c0012b.K;
            layoutParams.f1485w = c0012b.M;
            layoutParams.f1488z = c0012b.f1574u;
            layoutParams.A = c0012b.f1575v;
            layoutParams.f1475m = c0012b.f1577x;
            layoutParams.f1476n = c0012b.f1578y;
            layoutParams.f1477o = c0012b.f1579z;
            layoutParams.B = c0012b.f1576w;
            layoutParams.P = c0012b.A;
            layoutParams.Q = c0012b.B;
            layoutParams.E = c0012b.P;
            layoutParams.D = c0012b.Q;
            layoutParams.G = c0012b.S;
            layoutParams.F = c0012b.R;
            layoutParams.S = c0012b.f1559h0;
            layoutParams.T = c0012b.f1561i0;
            layoutParams.H = c0012b.T;
            layoutParams.I = c0012b.U;
            layoutParams.L = c0012b.V;
            layoutParams.M = c0012b.W;
            layoutParams.J = c0012b.X;
            layoutParams.K = c0012b.Y;
            layoutParams.N = c0012b.Z;
            layoutParams.O = c0012b.f1545a0;
            layoutParams.R = c0012b.C;
            layoutParams.f1455c = c0012b.f1556g;
            layoutParams.f1451a = c0012b.f1552e;
            layoutParams.f1453b = c0012b.f1554f;
            ((ViewGroup.MarginLayoutParams) layoutParams).width = c0012b.f1548c;
            ((ViewGroup.MarginLayoutParams) layoutParams).height = c0012b.f1550d;
            String str = c0012b.f1557g0;
            if (str != null) {
                layoutParams.U = str;
            }
            layoutParams.setMarginStart(c0012b.I);
            layoutParams.setMarginEnd(c0012b.H);
            layoutParams.a();
        }

        public final void b(int i10, ConstraintLayout.LayoutParams layoutParams) {
            this.f1537a = i10;
            int i11 = layoutParams.f1457d;
            C0012b c0012b = this.f1540d;
            c0012b.f1558h = i11;
            c0012b.f1560i = layoutParams.f1459e;
            c0012b.f1562j = layoutParams.f1461f;
            c0012b.f1564k = layoutParams.f1463g;
            c0012b.f1565l = layoutParams.f1465h;
            c0012b.f1566m = layoutParams.f1467i;
            c0012b.f1567n = layoutParams.f1469j;
            c0012b.f1568o = layoutParams.f1471k;
            c0012b.f1569p = layoutParams.f1473l;
            c0012b.f1570q = layoutParams.f1478p;
            c0012b.f1571r = layoutParams.f1479q;
            c0012b.f1572s = layoutParams.f1480r;
            c0012b.f1573t = layoutParams.f1481s;
            c0012b.f1574u = layoutParams.f1488z;
            c0012b.f1575v = layoutParams.A;
            c0012b.f1576w = layoutParams.B;
            c0012b.f1577x = layoutParams.f1475m;
            c0012b.f1578y = layoutParams.f1476n;
            c0012b.f1579z = layoutParams.f1477o;
            c0012b.A = layoutParams.P;
            c0012b.B = layoutParams.Q;
            c0012b.C = layoutParams.R;
            c0012b.f1556g = layoutParams.f1455c;
            c0012b.f1552e = layoutParams.f1451a;
            c0012b.f1554f = layoutParams.f1453b;
            c0012b.f1548c = ((ViewGroup.MarginLayoutParams) layoutParams).width;
            c0012b.f1550d = ((ViewGroup.MarginLayoutParams) layoutParams).height;
            c0012b.D = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            c0012b.E = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            c0012b.F = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
            c0012b.G = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            c0012b.P = layoutParams.E;
            c0012b.Q = layoutParams.D;
            c0012b.S = layoutParams.G;
            c0012b.R = layoutParams.F;
            c0012b.f1559h0 = layoutParams.S;
            c0012b.f1561i0 = layoutParams.T;
            c0012b.T = layoutParams.H;
            c0012b.U = layoutParams.I;
            c0012b.V = layoutParams.L;
            c0012b.W = layoutParams.M;
            c0012b.X = layoutParams.J;
            c0012b.Y = layoutParams.K;
            c0012b.Z = layoutParams.N;
            c0012b.f1545a0 = layoutParams.O;
            c0012b.f1557g0 = layoutParams.U;
            c0012b.K = layoutParams.f1483u;
            c0012b.M = layoutParams.f1485w;
            c0012b.J = layoutParams.f1482t;
            c0012b.L = layoutParams.f1484v;
            c0012b.O = layoutParams.f1486x;
            c0012b.N = layoutParams.f1487y;
            c0012b.H = layoutParams.getMarginEnd();
            c0012b.I = layoutParams.getMarginStart();
        }

        public final void c(int i10, Constraints.LayoutParams layoutParams) {
            b(i10, layoutParams);
            this.f1538b.f1591d = layoutParams.f1499m0;
            float f10 = layoutParams.f1502p0;
            e eVar = this.f1541e;
            eVar.f1595b = f10;
            eVar.f1596c = layoutParams.f1503q0;
            eVar.f1597d = layoutParams.f1504r0;
            eVar.f1598e = layoutParams.f1505s0;
            eVar.f1599f = layoutParams.f1506t0;
            eVar.f1600g = layoutParams.f1507u0;
            eVar.f1601h = layoutParams.f1508v0;
            eVar.f1602i = layoutParams.f1509w0;
            eVar.f1603j = layoutParams.f1510x0;
            eVar.f1604k = layoutParams.f1511y0;
            eVar.f1606m = layoutParams.f1501o0;
            eVar.f1605l = layoutParams.f1500n0;
        }

        public final Object clone() throws CloneNotSupportedException {
            a aVar = new a();
            aVar.f1540d.a(this.f1540d);
            aVar.f1539c.a(this.f1539c);
            d dVar = aVar.f1538b;
            d dVar2 = this.f1538b;
            dVar.f1588a = dVar2.f1588a;
            dVar.f1589b = dVar2.f1589b;
            dVar.f1591d = dVar2.f1591d;
            dVar.f1592e = dVar2.f1592e;
            dVar.f1590c = dVar2.f1590c;
            aVar.f1541e.a(this.f1541e);
            aVar.f1537a = this.f1537a;
            return aVar;
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.b$b, reason: collision with other inner class name */
    public static class C0012b {

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        public static final SparseIntArray f1543k0;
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
        public boolean f1544a;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public float f1545a0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f1546b;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public int f1547b0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1548c;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public int f1549c0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1550d;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        public int f1551d0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1552e;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        public int[] f1553e0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f1554f;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public String f1555f0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f1556g;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public String f1557g0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f1558h;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public boolean f1559h0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f1560i;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public boolean f1561i0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f1562j;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public boolean f1563j0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f1564k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f1565l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f1566m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f1567n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f1568o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f1569p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f1570q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f1571r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f1572s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f1573t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public float f1574u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public float f1575v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public String f1576w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f1577x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f1578y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public float f1579z;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f1543k0 = sparseIntArray;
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

        public final void a(C0012b c0012b) {
            this.f1544a = c0012b.f1544a;
            this.f1548c = c0012b.f1548c;
            this.f1546b = c0012b.f1546b;
            this.f1550d = c0012b.f1550d;
            this.f1552e = c0012b.f1552e;
            this.f1554f = c0012b.f1554f;
            this.f1556g = c0012b.f1556g;
            this.f1558h = c0012b.f1558h;
            this.f1560i = c0012b.f1560i;
            this.f1562j = c0012b.f1562j;
            this.f1564k = c0012b.f1564k;
            this.f1565l = c0012b.f1565l;
            this.f1566m = c0012b.f1566m;
            this.f1567n = c0012b.f1567n;
            this.f1568o = c0012b.f1568o;
            this.f1569p = c0012b.f1569p;
            this.f1570q = c0012b.f1570q;
            this.f1571r = c0012b.f1571r;
            this.f1572s = c0012b.f1572s;
            this.f1573t = c0012b.f1573t;
            this.f1574u = c0012b.f1574u;
            this.f1575v = c0012b.f1575v;
            this.f1576w = c0012b.f1576w;
            this.f1577x = c0012b.f1577x;
            this.f1578y = c0012b.f1578y;
            this.f1579z = c0012b.f1579z;
            this.A = c0012b.A;
            this.B = c0012b.B;
            this.C = c0012b.C;
            this.D = c0012b.D;
            this.E = c0012b.E;
            this.F = c0012b.F;
            this.G = c0012b.G;
            this.H = c0012b.H;
            this.I = c0012b.I;
            this.J = c0012b.J;
            this.K = c0012b.K;
            this.L = c0012b.L;
            this.M = c0012b.M;
            this.N = c0012b.N;
            this.O = c0012b.O;
            this.P = c0012b.P;
            this.Q = c0012b.Q;
            this.R = c0012b.R;
            this.S = c0012b.S;
            this.T = c0012b.T;
            this.U = c0012b.U;
            this.V = c0012b.V;
            this.W = c0012b.W;
            this.X = c0012b.X;
            this.Y = c0012b.Y;
            this.Z = c0012b.Z;
            this.f1545a0 = c0012b.f1545a0;
            this.f1547b0 = c0012b.f1547b0;
            this.f1549c0 = c0012b.f1549c0;
            this.f1551d0 = c0012b.f1551d0;
            this.f1557g0 = c0012b.f1557g0;
            int[] iArr = c0012b.f1553e0;
            if (iArr != null) {
                this.f1553e0 = Arrays.copyOf(iArr, iArr.length);
            } else {
                this.f1553e0 = null;
            }
            this.f1555f0 = c0012b.f1555f0;
            this.f1559h0 = c0012b.f1559h0;
            this.f1561i0 = c0012b.f1561i0;
            this.f1563j0 = c0012b.f1563j0;
        }

        public final void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.S1);
            this.f1546b = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                SparseIntArray sparseIntArray = f1543k0;
                int i11 = sparseIntArray.get(index);
                if (i11 == 80) {
                    this.f1559h0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f1559h0);
                } else if (i11 != 81) {
                    switch (i11) {
                        case 1:
                            this.f1569p = b.l(typedArrayObtainStyledAttributes, index, this.f1569p);
                            break;
                        case 2:
                            this.G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.G);
                            break;
                        case 3:
                            this.f1568o = b.l(typedArrayObtainStyledAttributes, index, this.f1568o);
                            break;
                        case 4:
                            this.f1567n = b.l(typedArrayObtainStyledAttributes, index, this.f1567n);
                            break;
                        case 5:
                            this.f1576w = typedArrayObtainStyledAttributes.getString(index);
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
                            this.f1573t = b.l(typedArrayObtainStyledAttributes, index, this.f1573t);
                            break;
                        case 10:
                            this.f1572s = b.l(typedArrayObtainStyledAttributes, index, this.f1572s);
                            break;
                        case 11:
                            this.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.M);
                            break;
                        case 12:
                            this.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.N);
                            break;
                        case JSONToken.RBRACE /* 13 */:
                            this.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.J);
                            break;
                        case JSONToken.LBRACKET /* 14 */:
                            this.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.L);
                            break;
                        case 15:
                            this.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.O);
                            break;
                        case 16:
                            this.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.K);
                            break;
                        case JSONToken.COLON /* 17 */:
                            this.f1552e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1552e);
                            break;
                        case 18:
                            this.f1554f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1554f);
                            break;
                        case 19:
                            this.f1556g = typedArrayObtainStyledAttributes.getFloat(index, this.f1556g);
                            break;
                        case 20:
                            this.f1574u = typedArrayObtainStyledAttributes.getFloat(index, this.f1574u);
                            break;
                        case JSONToken.SET /* 21 */:
                            this.f1550d = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f1550d);
                            break;
                        case 22:
                            this.f1548c = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f1548c);
                            break;
                        case 23:
                            this.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.D);
                            break;
                        case 24:
                            this.f1558h = b.l(typedArrayObtainStyledAttributes, index, this.f1558h);
                            break;
                        case 25:
                            this.f1560i = b.l(typedArrayObtainStyledAttributes, index, this.f1560i);
                            break;
                        case 26:
                            this.C = typedArrayObtainStyledAttributes.getInt(index, this.C);
                            break;
                        case 27:
                            this.E = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.E);
                            break;
                        case 28:
                            this.f1562j = b.l(typedArrayObtainStyledAttributes, index, this.f1562j);
                            break;
                        case 29:
                            this.f1564k = b.l(typedArrayObtainStyledAttributes, index, this.f1564k);
                            break;
                        case v0.b.HIGH_LIMITED_APP_NUM /* 30 */:
                            this.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.I);
                            break;
                        case 31:
                            this.f1570q = b.l(typedArrayObtainStyledAttributes, index, this.f1570q);
                            break;
                        case 32:
                            this.f1571r = b.l(typedArrayObtainStyledAttributes, index, this.f1571r);
                            break;
                        case 33:
                            this.F = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.F);
                            break;
                        case 34:
                            this.f1566m = b.l(typedArrayObtainStyledAttributes, index, this.f1566m);
                            break;
                        case 35:
                            this.f1565l = b.l(typedArrayObtainStyledAttributes, index, this.f1565l);
                            break;
                        case 36:
                            this.f1575v = typedArrayObtainStyledAttributes.getFloat(index, this.f1575v);
                            break;
                        case 37:
                            this.Q = typedArrayObtainStyledAttributes.getFloat(index, this.Q);
                            break;
                        case 38:
                            this.P = typedArrayObtainStyledAttributes.getFloat(index, this.P);
                            break;
                        case StatusBarUtils.DEFAULT_STATUS_BAR_HEIGHT_DP /* 39 */:
                            this.R = typedArrayObtainStyledAttributes.getInt(index, this.R);
                            break;
                        case 40:
                            this.S = typedArrayObtainStyledAttributes.getInt(index, this.S);
                            break;
                        default:
                            switch (i11) {
                                case 54:
                                    this.T = typedArrayObtainStyledAttributes.getInt(index, this.T);
                                    break;
                                case 55:
                                    this.U = typedArrayObtainStyledAttributes.getInt(index, this.U);
                                    break;
                                case 56:
                                    this.V = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.V);
                                    break;
                                case 57:
                                    this.W = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.W);
                                    break;
                                case 58:
                                    this.X = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.X);
                                    break;
                                case 59:
                                    this.Y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.Y);
                                    break;
                                default:
                                    switch (i11) {
                                        case 61:
                                            this.f1577x = b.l(typedArrayObtainStyledAttributes, index, this.f1577x);
                                            break;
                                        case 62:
                                            this.f1578y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1578y);
                                            break;
                                        case 63:
                                            this.f1579z = typedArrayObtainStyledAttributes.getFloat(index, this.f1579z);
                                            break;
                                        default:
                                            switch (i11) {
                                                case 69:
                                                    this.Z = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                                    break;
                                                case r.FROM_UC_WEBVIEW /* 70 */:
                                                    this.f1545a0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                                    break;
                                                case r.FROM_UC_WEBVIEW_E /* 71 */:
                                                    break;
                                                case r.FROM_UC_WEBVIEW_PAGECACHE /* 72 */:
                                                    this.f1547b0 = typedArrayObtainStyledAttributes.getInt(index, this.f1547b0);
                                                    break;
                                                case 73:
                                                    this.f1549c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1549c0);
                                                    break;
                                                case 74:
                                                    this.f1555f0 = typedArrayObtainStyledAttributes.getString(index);
                                                    break;
                                                case v0.b.MEDIUM_LIMITED_MAX_APP_NUM /* 75 */:
                                                    this.f1563j0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f1563j0);
                                                    break;
                                                case 76:
                                                    Integer.toHexString(index);
                                                    sparseIntArray.get(index);
                                                    break;
                                                case 77:
                                                    this.f1557g0 = typedArrayObtainStyledAttributes.getString(index);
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
                    this.f1561i0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f1561i0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static class c {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final SparseIntArray f1580h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f1581a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1582b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f1583c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1584d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1585e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f1586f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f1587g;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f1580h = sparseIntArray;
            sparseIntArray.append(2, 1);
            sparseIntArray.append(4, 2);
            sparseIntArray.append(5, 3);
            sparseIntArray.append(1, 4);
            sparseIntArray.append(0, 5);
            sparseIntArray.append(3, 6);
        }

        public final void a(c cVar) {
            this.f1581a = cVar.f1581a;
            this.f1582b = cVar.f1582b;
            this.f1583c = cVar.f1583c;
            this.f1584d = cVar.f1584d;
            this.f1585e = cVar.f1585e;
            this.f1587g = cVar.f1587g;
            this.f1586f = cVar.f1586f;
        }

        public final void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.A2);
            this.f1581a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                switch (f1580h.get(index)) {
                    case 1:
                        this.f1587g = typedArrayObtainStyledAttributes.getFloat(index, this.f1587g);
                        break;
                    case 2:
                        this.f1584d = typedArrayObtainStyledAttributes.getInt(index, this.f1584d);
                        break;
                    case 3:
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            this.f1583c = typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            this.f1583c = j1.c.f14119c[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        this.f1585e = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f1582b = b.l(typedArrayObtainStyledAttributes, index, this.f1582b);
                        break;
                    case 6:
                        this.f1586f = typedArrayObtainStyledAttributes.getFloat(index, this.f1586f);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f1588a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1589b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1590c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f1591d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f1592e;

        public final void a(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.R2);
            this.f1588a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 1) {
                    this.f1591d = typedArrayObtainStyledAttributes.getFloat(index, this.f1591d);
                } else if (index == 0) {
                    int i11 = typedArrayObtainStyledAttributes.getInt(index, this.f1589b);
                    this.f1589b = i11;
                    this.f1589b = b.f1532d[i11];
                } else if (index == 4) {
                    this.f1590c = typedArrayObtainStyledAttributes.getInt(index, this.f1590c);
                } else if (index == 3) {
                    this.f1592e = typedArrayObtainStyledAttributes.getFloat(index, this.f1592e);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static class e {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final SparseIntArray f1593n;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f1594a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f1595b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f1596c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f1597d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f1598e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f1599f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f1600g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f1601h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f1602i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f1603j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f1604k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f1605l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public float f1606m;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f1593n = sparseIntArray;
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
            this.f1594a = eVar.f1594a;
            this.f1595b = eVar.f1595b;
            this.f1596c = eVar.f1596c;
            this.f1597d = eVar.f1597d;
            this.f1598e = eVar.f1598e;
            this.f1599f = eVar.f1599f;
            this.f1600g = eVar.f1600g;
            this.f1601h = eVar.f1601h;
            this.f1602i = eVar.f1602i;
            this.f1603j = eVar.f1603j;
            this.f1604k = eVar.f1604k;
            this.f1605l = eVar.f1605l;
            this.f1606m = eVar.f1606m;
        }

        public final void b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.R3);
            this.f1594a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                switch (f1593n.get(index)) {
                    case 1:
                        this.f1595b = typedArrayObtainStyledAttributes.getFloat(index, this.f1595b);
                        break;
                    case 2:
                        this.f1596c = typedArrayObtainStyledAttributes.getFloat(index, this.f1596c);
                        break;
                    case 3:
                        this.f1597d = typedArrayObtainStyledAttributes.getFloat(index, this.f1597d);
                        break;
                    case 4:
                        this.f1598e = typedArrayObtainStyledAttributes.getFloat(index, this.f1598e);
                        break;
                    case 5:
                        this.f1599f = typedArrayObtainStyledAttributes.getFloat(index, this.f1599f);
                        break;
                    case 6:
                        this.f1600g = typedArrayObtainStyledAttributes.getDimension(index, this.f1600g);
                        break;
                    case 7:
                        this.f1601h = typedArrayObtainStyledAttributes.getDimension(index, this.f1601h);
                        break;
                    case 8:
                        this.f1602i = typedArrayObtainStyledAttributes.getDimension(index, this.f1602i);
                        break;
                    case 9:
                        this.f1603j = typedArrayObtainStyledAttributes.getDimension(index, this.f1603j);
                        break;
                    case 10:
                        this.f1604k = typedArrayObtainStyledAttributes.getDimension(index, this.f1604k);
                        break;
                    case 11:
                        this.f1605l = true;
                        this.f1606m = typedArrayObtainStyledAttributes.getDimension(index, this.f1606m);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f1533e = sparseIntArray;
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
        sparseIntArray.append(AgooPushMessageRecallInfo.STATUS_DISMISS_BY_CONFLICT, 16);
        sparseIntArray.append(100, 14);
        sparseIntArray.append(97, 11);
        sparseIntArray.append(AgooPushMessageRecallInfo.STATUS_DISMISS_BY_SWIPE, 15);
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
        sparseIntArray.append(AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, 67);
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
        sparseIntArray.append(AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY, 78);
        sparseIntArray.append(54, 80);
        sparseIntArray.append(53, 81);
    }

    public static int[] f(Barrier barrier, String str) {
        int iIntValue;
        Object designInformation;
        String[] strArrSplit = str.split(",");
        Context context = barrier.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i10 = 0;
        int i11 = 0;
        while (i10 < strArrSplit.length) {
            String strTrim = strArrSplit[i10].trim();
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
            iArr[i11] = iIntValue;
            i10++;
            i11++;
        }
        return i11 != strArrSplit.length ? Arrays.copyOf(iArr, i11) : iArr;
    }

    public static a g(Context context, AttributeSet attributeSet) {
        a aVar = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.f0);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            d dVar = aVar.f1538b;
            c cVar = aVar.f1539c;
            e eVar = aVar.f1541e;
            C0012b c0012b = aVar.f1540d;
            if (index != 1 && 23 != index && 24 != index) {
                cVar.f1581a = true;
                c0012b.f1546b = true;
                dVar.f1588a = true;
                eVar.f1594a = true;
            }
            SparseIntArray sparseIntArray = f1533e;
            switch (sparseIntArray.get(index)) {
                case 1:
                    c0012b.f1569p = l(typedArrayObtainStyledAttributes, index, c0012b.f1569p);
                    break;
                case 2:
                    c0012b.G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0012b.G);
                    break;
                case 3:
                    c0012b.f1568o = l(typedArrayObtainStyledAttributes, index, c0012b.f1568o);
                    break;
                case 4:
                    c0012b.f1567n = l(typedArrayObtainStyledAttributes, index, c0012b.f1567n);
                    break;
                case 5:
                    c0012b.f1576w = typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 6:
                    c0012b.A = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0012b.A);
                    break;
                case 7:
                    c0012b.B = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0012b.B);
                    break;
                case 8:
                    c0012b.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0012b.H);
                    break;
                case 9:
                    c0012b.f1573t = l(typedArrayObtainStyledAttributes, index, c0012b.f1573t);
                    break;
                case 10:
                    c0012b.f1572s = l(typedArrayObtainStyledAttributes, index, c0012b.f1572s);
                    break;
                case 11:
                    c0012b.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0012b.M);
                    break;
                case 12:
                    c0012b.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0012b.N);
                    break;
                case JSONToken.RBRACE /* 13 */:
                    c0012b.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0012b.J);
                    break;
                case JSONToken.LBRACKET /* 14 */:
                    c0012b.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0012b.L);
                    break;
                case 15:
                    c0012b.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0012b.O);
                    break;
                case 16:
                    c0012b.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0012b.K);
                    break;
                case JSONToken.COLON /* 17 */:
                    c0012b.f1552e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0012b.f1552e);
                    break;
                case 18:
                    c0012b.f1554f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0012b.f1554f);
                    break;
                case 19:
                    c0012b.f1556g = typedArrayObtainStyledAttributes.getFloat(index, c0012b.f1556g);
                    break;
                case 20:
                    c0012b.f1574u = typedArrayObtainStyledAttributes.getFloat(index, c0012b.f1574u);
                    break;
                case JSONToken.SET /* 21 */:
                    c0012b.f1550d = typedArrayObtainStyledAttributes.getLayoutDimension(index, c0012b.f1550d);
                    break;
                case 22:
                    int i11 = typedArrayObtainStyledAttributes.getInt(index, dVar.f1589b);
                    dVar.f1589b = i11;
                    dVar.f1589b = f1532d[i11];
                    break;
                case 23:
                    c0012b.f1548c = typedArrayObtainStyledAttributes.getLayoutDimension(index, c0012b.f1548c);
                    break;
                case 24:
                    c0012b.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0012b.D);
                    break;
                case 25:
                    c0012b.f1558h = l(typedArrayObtainStyledAttributes, index, c0012b.f1558h);
                    break;
                case 26:
                    c0012b.f1560i = l(typedArrayObtainStyledAttributes, index, c0012b.f1560i);
                    break;
                case 27:
                    c0012b.C = typedArrayObtainStyledAttributes.getInt(index, c0012b.C);
                    break;
                case 28:
                    c0012b.E = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0012b.E);
                    break;
                case 29:
                    c0012b.f1562j = l(typedArrayObtainStyledAttributes, index, c0012b.f1562j);
                    break;
                case v0.b.HIGH_LIMITED_APP_NUM /* 30 */:
                    c0012b.f1564k = l(typedArrayObtainStyledAttributes, index, c0012b.f1564k);
                    break;
                case 31:
                    c0012b.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0012b.I);
                    break;
                case 32:
                    c0012b.f1570q = l(typedArrayObtainStyledAttributes, index, c0012b.f1570q);
                    break;
                case 33:
                    c0012b.f1571r = l(typedArrayObtainStyledAttributes, index, c0012b.f1571r);
                    break;
                case 34:
                    c0012b.F = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0012b.F);
                    break;
                case 35:
                    c0012b.f1566m = l(typedArrayObtainStyledAttributes, index, c0012b.f1566m);
                    break;
                case 36:
                    c0012b.f1565l = l(typedArrayObtainStyledAttributes, index, c0012b.f1565l);
                    break;
                case 37:
                    c0012b.f1575v = typedArrayObtainStyledAttributes.getFloat(index, c0012b.f1575v);
                    break;
                case 38:
                    aVar.f1537a = typedArrayObtainStyledAttributes.getResourceId(index, aVar.f1537a);
                    break;
                case StatusBarUtils.DEFAULT_STATUS_BAR_HEIGHT_DP /* 39 */:
                    c0012b.Q = typedArrayObtainStyledAttributes.getFloat(index, c0012b.Q);
                    break;
                case 40:
                    c0012b.P = typedArrayObtainStyledAttributes.getFloat(index, c0012b.P);
                    break;
                case 41:
                    c0012b.R = typedArrayObtainStyledAttributes.getInt(index, c0012b.R);
                    break;
                case 42:
                    c0012b.S = typedArrayObtainStyledAttributes.getInt(index, c0012b.S);
                    break;
                case 43:
                    dVar.f1591d = typedArrayObtainStyledAttributes.getFloat(index, dVar.f1591d);
                    break;
                case 44:
                    eVar.f1605l = true;
                    eVar.f1606m = typedArrayObtainStyledAttributes.getDimension(index, eVar.f1606m);
                    break;
                case 45:
                    eVar.f1596c = typedArrayObtainStyledAttributes.getFloat(index, eVar.f1596c);
                    break;
                case 46:
                    eVar.f1597d = typedArrayObtainStyledAttributes.getFloat(index, eVar.f1597d);
                    break;
                case 47:
                    eVar.f1598e = typedArrayObtainStyledAttributes.getFloat(index, eVar.f1598e);
                    break;
                case 48:
                    eVar.f1599f = typedArrayObtainStyledAttributes.getFloat(index, eVar.f1599f);
                    break;
                case 49:
                    eVar.f1600g = typedArrayObtainStyledAttributes.getDimension(index, eVar.f1600g);
                    break;
                case 50:
                    eVar.f1601h = typedArrayObtainStyledAttributes.getDimension(index, eVar.f1601h);
                    break;
                case 51:
                    eVar.f1602i = typedArrayObtainStyledAttributes.getDimension(index, eVar.f1602i);
                    break;
                case 52:
                    eVar.f1603j = typedArrayObtainStyledAttributes.getDimension(index, eVar.f1603j);
                    break;
                case 53:
                    eVar.f1604k = typedArrayObtainStyledAttributes.getDimension(index, eVar.f1604k);
                    break;
                case 54:
                    c0012b.T = typedArrayObtainStyledAttributes.getInt(index, c0012b.T);
                    break;
                case 55:
                    c0012b.U = typedArrayObtainStyledAttributes.getInt(index, c0012b.U);
                    break;
                case 56:
                    c0012b.V = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0012b.V);
                    break;
                case 57:
                    c0012b.W = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0012b.W);
                    break;
                case 58:
                    c0012b.X = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0012b.X);
                    break;
                case 59:
                    c0012b.Y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0012b.Y);
                    break;
                case 60:
                    eVar.f1595b = typedArrayObtainStyledAttributes.getFloat(index, eVar.f1595b);
                    break;
                case 61:
                    c0012b.f1577x = l(typedArrayObtainStyledAttributes, index, c0012b.f1577x);
                    break;
                case 62:
                    c0012b.f1578y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0012b.f1578y);
                    break;
                case 63:
                    c0012b.f1579z = typedArrayObtainStyledAttributes.getFloat(index, c0012b.f1579z);
                    break;
                case 64:
                    cVar.f1582b = l(typedArrayObtainStyledAttributes, index, cVar.f1582b);
                    break;
                case 65:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        cVar.f1583c = typedArrayObtainStyledAttributes.getString(index);
                    } else {
                        cVar.f1583c = j1.c.f14119c[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                    }
                    break;
                case 66:
                    cVar.f1585e = typedArrayObtainStyledAttributes.getInt(index, 0);
                    break;
                case 67:
                    cVar.f1587g = typedArrayObtainStyledAttributes.getFloat(index, cVar.f1587g);
                    break;
                case 68:
                    dVar.f1592e = typedArrayObtainStyledAttributes.getFloat(index, dVar.f1592e);
                    break;
                case 69:
                    c0012b.Z = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                    break;
                case r.FROM_UC_WEBVIEW /* 70 */:
                    c0012b.f1545a0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                    break;
                case r.FROM_UC_WEBVIEW_E /* 71 */:
                    break;
                case r.FROM_UC_WEBVIEW_PAGECACHE /* 72 */:
                    c0012b.f1547b0 = typedArrayObtainStyledAttributes.getInt(index, c0012b.f1547b0);
                    break;
                case 73:
                    c0012b.f1549c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0012b.f1549c0);
                    break;
                case 74:
                    c0012b.f1555f0 = typedArrayObtainStyledAttributes.getString(index);
                    break;
                case v0.b.MEDIUM_LIMITED_MAX_APP_NUM /* 75 */:
                    c0012b.f1563j0 = typedArrayObtainStyledAttributes.getBoolean(index, c0012b.f1563j0);
                    break;
                case 76:
                    cVar.f1584d = typedArrayObtainStyledAttributes.getInt(index, cVar.f1584d);
                    break;
                case 77:
                    c0012b.f1557g0 = typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 78:
                    dVar.f1590c = typedArrayObtainStyledAttributes.getInt(index, dVar.f1590c);
                    break;
                case 79:
                    cVar.f1586f = typedArrayObtainStyledAttributes.getFloat(index, cVar.f1586f);
                    break;
                case 80:
                    c0012b.f1559h0 = typedArrayObtainStyledAttributes.getBoolean(index, c0012b.f1559h0);
                    break;
                case 81:
                    c0012b.f1561i0 = typedArrayObtainStyledAttributes.getBoolean(index, c0012b.f1561i0);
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

    public static int l(TypedArray typedArray, int i10, int i11) {
        int resourceId = typedArray.getResourceId(i10, i11);
        return resourceId == -1 ? typedArray.getInt(i10, -1) : resourceId;
    }

    public static String n(int i10) {
        switch (i10) {
            case 1:
                return Constants.Event.PARAM_DIRECTION_LEFT;
            case 2:
                return Constants.Event.PARAM_DIRECTION_RIGHT;
            case 3:
                return "top";
            case 4:
                return "bottom";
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
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = motionLayout.getChildAt(i10);
            int id = childAt.getId();
            HashMap<Integer, a> map = this.f1536c;
            if (!map.containsKey(Integer.valueOf(id))) {
                androidx.constraintlayout.motion.widget.a.c(childAt);
            } else {
                if (this.f1535b && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (map.containsKey(Integer.valueOf(id))) {
                    ConstraintAttribute.f(childAt, map.get(Integer.valueOf(id)).f1542f);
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
        HashMap<Integer, a> map = this.f1536c;
        HashSet<Integer> hashSet = new HashSet(map.keySet());
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            int id = childAt.getId();
            if (!map.containsKey(Integer.valueOf(id))) {
                androidx.constraintlayout.motion.widget.a.c(childAt);
            } else {
                if (this.f1535b && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1 && map.containsKey(Integer.valueOf(id))) {
                    hashSet.remove(Integer.valueOf(id));
                    a aVar = map.get(Integer.valueOf(id));
                    if (childAt instanceof Barrier) {
                        aVar.f1540d.f1551d0 = 1;
                    }
                    int i11 = aVar.f1540d.f1551d0;
                    if (i11 != -1 && i11 == 1) {
                        Barrier barrier = (Barrier) childAt;
                        barrier.setId(id);
                        C0012b c0012b = aVar.f1540d;
                        barrier.setType(c0012b.f1547b0);
                        barrier.setMargin(c0012b.f1549c0);
                        barrier.setAllowsGoneWidget(c0012b.f1563j0);
                        int[] iArr = c0012b.f1553e0;
                        if (iArr != null) {
                            barrier.setReferencedIds(iArr);
                        } else {
                            String str = c0012b.f1555f0;
                            if (str != null) {
                                int[] iArrF = f(barrier, str);
                                c0012b.f1553e0 = iArrF;
                                barrier.setReferencedIds(iArrF);
                            }
                        }
                    }
                    ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
                    layoutParams.a();
                    aVar.a(layoutParams);
                    ConstraintAttribute.f(childAt, aVar.f1542f);
                    childAt.setLayoutParams(layoutParams);
                    d dVar = aVar.f1538b;
                    if (dVar.f1590c == 0) {
                        childAt.setVisibility(dVar.f1589b);
                    }
                    childAt.setAlpha(dVar.f1591d);
                    e eVar = aVar.f1541e;
                    childAt.setRotation(eVar.f1595b);
                    childAt.setRotationX(eVar.f1596c);
                    childAt.setRotationY(eVar.f1597d);
                    childAt.setScaleX(eVar.f1598e);
                    childAt.setScaleY(eVar.f1599f);
                    if (!Float.isNaN(eVar.f1600g)) {
                        childAt.setPivotX(eVar.f1600g);
                    }
                    if (!Float.isNaN(eVar.f1601h)) {
                        childAt.setPivotY(eVar.f1601h);
                    }
                    childAt.setTranslationX(eVar.f1602i);
                    childAt.setTranslationY(eVar.f1603j);
                    childAt.setTranslationZ(eVar.f1604k);
                    if (eVar.f1605l) {
                        childAt.setElevation(eVar.f1606m);
                    }
                }
            }
        }
        for (Integer num : hashSet) {
            a aVar2 = map.get(num);
            C0012b c0012b2 = aVar2.f1540d;
            int i12 = c0012b2.f1551d0;
            if (i12 != -1 && i12 == 1) {
                Barrier barrier2 = new Barrier(constraintLayout.getContext());
                barrier2.setId(num.intValue());
                int[] iArr2 = c0012b2.f1553e0;
                if (iArr2 != null) {
                    barrier2.setReferencedIds(iArr2);
                } else {
                    String str2 = c0012b2.f1555f0;
                    if (str2 != null) {
                        int[] iArrF2 = f(barrier2, str2);
                        c0012b2.f1553e0 = iArrF2;
                        barrier2.setReferencedIds(iArrF2);
                    }
                }
                barrier2.setType(c0012b2.f1547b0);
                barrier2.setMargin(c0012b2.f1549c0);
                ConstraintLayout.LayoutParams layoutParamsGenerateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                barrier2.validateParams();
                aVar2.a(layoutParamsGenerateDefaultLayoutParams);
                constraintLayout.addView(barrier2, layoutParamsGenerateDefaultLayoutParams);
            }
            if (c0012b2.f1544a) {
                View guideline = new Guideline(constraintLayout.getContext());
                guideline.setId(num.intValue());
                ConstraintLayout.LayoutParams layoutParamsGenerateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                aVar2.a(layoutParamsGenerateDefaultLayoutParams2);
                constraintLayout.addView(guideline, layoutParamsGenerateDefaultLayoutParams2);
            }
        }
    }

    public final void d(ConstraintLayout constraintLayout) {
        int i10;
        b bVar = this;
        int childCount = constraintLayout.getChildCount();
        HashMap<Integer, a> map = bVar.f1536c;
        map.clear();
        int i11 = 0;
        while (i11 < childCount) {
            View childAt = constraintLayout.getChildAt(i11);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
            int id = childAt.getId();
            if (bVar.f1535b && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!map.containsKey(Integer.valueOf(id))) {
                map.put(Integer.valueOf(id), new a());
            }
            a aVar = map.get(Integer.valueOf(id));
            HashMap<String, ConstraintAttribute> map2 = bVar.f1534a;
            HashMap<String, ConstraintAttribute> map3 = new HashMap<>();
            Class<?> cls = childAt.getClass();
            for (String str : map2.keySet()) {
                ConstraintAttribute constraintAttribute = map2.get(str);
                try {
                    if (str.equals("BackgroundColor")) {
                        map3.put(str, new ConstraintAttribute(constraintAttribute, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor())));
                        i10 = childCount;
                    } else {
                        i10 = childCount;
                        try {
                            map3.put(str, new ConstraintAttribute(constraintAttribute, cls.getMethod("getMap" + str, new Class[0]).invoke(childAt, new Object[0])));
                        } catch (IllegalAccessException e10) {
                            e = e10;
                            e.printStackTrace();
                        } catch (NoSuchMethodException e11) {
                            e = e11;
                            e.printStackTrace();
                        } catch (InvocationTargetException e12) {
                            e = e12;
                            e.printStackTrace();
                        }
                    }
                } catch (IllegalAccessException e13) {
                    e = e13;
                    i10 = childCount;
                } catch (NoSuchMethodException e14) {
                    e = e14;
                    i10 = childCount;
                } catch (InvocationTargetException e15) {
                    e = e15;
                    i10 = childCount;
                }
                childCount = i10;
            }
            int i12 = childCount;
            aVar.f1542f = map3;
            aVar.b(id, layoutParams);
            int visibility = childAt.getVisibility();
            d dVar = aVar.f1538b;
            dVar.f1589b = visibility;
            dVar.f1591d = childAt.getAlpha();
            float rotation = childAt.getRotation();
            e eVar = aVar.f1541e;
            eVar.f1595b = rotation;
            eVar.f1596c = childAt.getRotationX();
            eVar.f1597d = childAt.getRotationY();
            eVar.f1598e = childAt.getScaleX();
            eVar.f1599f = childAt.getScaleY();
            float pivotX = childAt.getPivotX();
            float pivotY = childAt.getPivotY();
            if (pivotX != 0.0d || pivotY != 0.0d) {
                eVar.f1600g = pivotX;
                eVar.f1601h = pivotY;
            }
            eVar.f1602i = childAt.getTranslationX();
            eVar.f1603j = childAt.getTranslationY();
            eVar.f1604k = childAt.getTranslationZ();
            if (eVar.f1605l) {
                eVar.f1606m = childAt.getElevation();
            }
            if (childAt instanceof Barrier) {
                Barrier barrier = (Barrier) childAt;
                boolean zAllowsGoneWidget = barrier.allowsGoneWidget();
                C0012b c0012b = aVar.f1540d;
                c0012b.f1563j0 = zAllowsGoneWidget;
                c0012b.f1553e0 = barrier.getReferencedIds();
                c0012b.f1547b0 = barrier.getType();
                c0012b.f1549c0 = barrier.getMargin();
            }
            i11++;
            bVar = this;
            childCount = i12;
        }
    }

    public final void e(int i10, int i11) {
        HashMap<Integer, a> map = this.f1536c;
        if (!map.containsKey(2131364379)) {
            map.put(2131364379, new a());
        }
        a aVar = map.get(2131364379);
        switch (i10) {
            case 1:
                if (i11 == 1) {
                    C0012b c0012b = aVar.f1540d;
                    c0012b.f1558h = 0;
                    c0012b.f1560i = -1;
                    return;
                } else if (i11 == 2) {
                    C0012b c0012b2 = aVar.f1540d;
                    c0012b2.f1560i = 0;
                    c0012b2.f1558h = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("left to " + n(i11) + " undefined");
                }
            case 2:
                if (i11 == 1) {
                    C0012b c0012b3 = aVar.f1540d;
                    c0012b3.f1562j = 0;
                    c0012b3.f1564k = -1;
                    return;
                } else if (i11 == 2) {
                    C0012b c0012b4 = aVar.f1540d;
                    c0012b4.f1564k = 0;
                    c0012b4.f1562j = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + n(i11) + " undefined");
                }
            case 3:
                if (i11 == 3) {
                    C0012b c0012b5 = aVar.f1540d;
                    c0012b5.f1565l = 0;
                    c0012b5.f1566m = -1;
                    c0012b5.f1569p = -1;
                    return;
                }
                if (i11 != 4) {
                    throw new IllegalArgumentException("right to " + n(i11) + " undefined");
                }
                C0012b c0012b6 = aVar.f1540d;
                c0012b6.f1566m = 0;
                c0012b6.f1565l = -1;
                c0012b6.f1569p = -1;
                return;
            case 4:
                if (i11 == 4) {
                    C0012b c0012b7 = aVar.f1540d;
                    c0012b7.f1568o = 0;
                    c0012b7.f1567n = -1;
                    c0012b7.f1569p = -1;
                    return;
                }
                if (i11 != 3) {
                    throw new IllegalArgumentException("right to " + n(i11) + " undefined");
                }
                C0012b c0012b8 = aVar.f1540d;
                c0012b8.f1567n = 0;
                c0012b8.f1568o = -1;
                c0012b8.f1569p = -1;
                return;
            case 5:
                if (i11 != 5) {
                    throw new IllegalArgumentException("right to " + n(i11) + " undefined");
                }
                C0012b c0012b9 = aVar.f1540d;
                c0012b9.f1569p = 0;
                c0012b9.f1568o = -1;
                c0012b9.f1567n = -1;
                c0012b9.f1565l = -1;
                c0012b9.f1566m = -1;
                return;
            case 6:
                if (i11 == 6) {
                    C0012b c0012b10 = aVar.f1540d;
                    c0012b10.f1571r = 0;
                    c0012b10.f1570q = -1;
                    return;
                } else if (i11 == 7) {
                    C0012b c0012b11 = aVar.f1540d;
                    c0012b11.f1570q = 0;
                    c0012b11.f1571r = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + n(i11) + " undefined");
                }
            case 7:
                if (i11 == 7) {
                    C0012b c0012b12 = aVar.f1540d;
                    c0012b12.f1573t = 0;
                    c0012b12.f1572s = -1;
                    return;
                } else if (i11 == 6) {
                    C0012b c0012b13 = aVar.f1540d;
                    c0012b13.f1572s = 0;
                    c0012b13.f1573t = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + n(i11) + " undefined");
                }
            default:
                throw new IllegalArgumentException(n(i10) + " to " + n(i11) + " unknown");
        }
    }

    public final a h(int i10) {
        HashMap<Integer, a> map = this.f1536c;
        if (!map.containsKey(Integer.valueOf(i10))) {
            map.put(Integer.valueOf(i10), new a());
        }
        return map.get(Integer.valueOf(i10));
    }

    public final a i(int i10) {
        HashMap<Integer, a> map = this.f1536c;
        if (map.containsKey(Integer.valueOf(i10))) {
            return map.get(Integer.valueOf(i10));
        }
        return null;
    }

    public final void j(int i10, Context context) {
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    a aVarG = g(context, Xml.asAttributeSet(xml));
                    if (name.equalsIgnoreCase("Guideline")) {
                        aVarG.f1540d.f1544a = true;
                    }
                    this.f1536c.put(Integer.valueOf(aVarG.f1537a), aVarG);
                }
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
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
                                C0012b c0012b = aVarG.f1540d;
                                c0012b.f1544a = true;
                                c0012b.f1546b = true;
                                break;
                            case "Barrier":
                                aVarG = g(context, Xml.asAttributeSet(xmlResourceParser));
                                aVarG.f1540d.f1551d0 = 1;
                                break;
                            case "PropertySet":
                                if (aVarG == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                                aVarG.f1538b.a(context, Xml.asAttributeSet(xmlResourceParser));
                                break;
                                break;
                            case "Transform":
                                if (aVarG == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                                aVarG.f1541e.b(context, Xml.asAttributeSet(xmlResourceParser));
                                break;
                                break;
                            case "Layout":
                                if (aVarG == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                                aVarG.f1540d.b(context, Xml.asAttributeSet(xmlResourceParser));
                                break;
                                break;
                            case "Motion":
                                if (aVarG == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                                aVarG.f1539c.b(context, Xml.asAttributeSet(xmlResourceParser));
                                break;
                                break;
                            case "CustomAttribute":
                                if (aVarG == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                                ConstraintAttribute.e(context, xmlResourceParser, aVarG.f1542f);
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
                            this.f1536c.put(Integer.valueOf(aVarG.f1537a), aVarG);
                            aVarG = null;
                        }
                    }
                } else {
                    xmlResourceParser.getName();
                }
                eventType = xmlResourceParser.next();
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }

    public final void m(int i10) {
        h(2131364379).f1540d.F = i10;
    }
}
