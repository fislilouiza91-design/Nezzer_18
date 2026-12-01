package g6;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.view.richtext.span.CloneableUnderlineSpan;
import com.ahe.android.hybridengine.widget.richtext.AHETextSpanWidgetNode;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g implements g6.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public float A;
    public int B;
    public int C;
    public int D;
    public int E;
    public List<Object> F;
    public h6.b G;
    public h6.a H;
    public h6.b I;
    public h6.a J;
    public double K = -1.0d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f13483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Integer f13485c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f13486d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f13487e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f13488f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AssetManager f13489g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f13490h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f13491i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f13492j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f13493k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f13494l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f13495m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int[] f13496n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f13497o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f13498p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f13499q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f13500r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f13501s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public AHETextSpanWidgetNode.a f13502t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public AHETextSpanWidgetNode.b f13503u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public AHETextSpanWidgetNode.c f13504v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public AHETextSpanWidgetNode.d f13505w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f13506x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f13507y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f13508z;

    public class a implements f6.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // f6.b
        public void onClick(@NonNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "947333465")) {
                iSurgeon.surgeon$dispatch("947333465", new Object[]{this, view});
            } else {
                g.this.f13504v.a();
            }
        }
    }

    public class b implements f6.d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // f6.d
        public final boolean onLongClick(@NonNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1344924576")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1344924576", new Object[]{this, view})).booleanValue();
            }
            g.this.f13505w.a();
            return true;
        }
    }

    public class c implements f6.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // f6.b
        public void onClick(@NonNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1222093079")) {
                iSurgeon.surgeon$dispatch("1222093079", new Object[]{this, view});
            } else {
                g gVar = g.this;
                gVar.f13502t.a(gVar.f13500r);
            }
        }
    }

    public class d implements f6.d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public d() {
        }

        @Override // f6.d
        public final boolean onLongClick(@NonNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "950557790")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("950557790", new Object[]{this, view})).booleanValue();
            }
            g gVar = g.this;
            return gVar.f13503u.a(gVar.f13501s);
        }
    }

    public static class e {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f13513a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f13514b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Integer f13515c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f13516d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f13517e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f13518f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public AssetManager f13519g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f13520h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f13521i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int[] f13522j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f13523k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f13524l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int[] f13525m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f13526n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f13527o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f13528p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public String f13529q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public String f13530r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public float f13531s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public float f13532t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f13533u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public float f13534v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f13535w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f13536x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f13537y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public int f13538z;

        @NonNull
        public final g a() {
            int iMax;
            int i10 = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-486757731")) {
                return (g) iSurgeon.surgeon$dispatch("-486757731", new Object[]{this});
            }
            g gVar = new g();
            gVar.f13483a = this.f13513a;
            gVar.f13484b = this.f13514b;
            gVar.f13485c = this.f13515c;
            gVar.f13486d = this.f13516d;
            gVar.f13487e = this.f13517e;
            gVar.f13488f = this.f13518f;
            gVar.f13489g = this.f13519g;
            gVar.f13490h = this.f13520h;
            gVar.f13491i = this.f13521i;
            int i11 = this.f13523k;
            gVar.f13493k = i11;
            gVar.f13498p = this.f13527o;
            gVar.f13497o = this.f13526n;
            gVar.f13499q = this.f13528p;
            gVar.f13500r = this.f13529q;
            gVar.f13501s = this.f13530r;
            gVar.f13502t = null;
            gVar.f13503u = null;
            gVar.f13504v = null;
            gVar.f13505w = null;
            gVar.f13508z = this.f13533u;
            gVar.f13506x = this.f13531s;
            gVar.f13507y = this.f13532t;
            gVar.A = this.f13534v;
            gVar.B = this.f13535w;
            gVar.C = this.f13536x;
            gVar.D = this.f13537y;
            gVar.E = this.f13538z;
            gVar.f13492j = this.f13522j;
            int i12 = this.f13524l;
            if (i12 > 0) {
                gVar.f13496n = new int[]{i12, i12, i12, i12};
            } else {
                gVar.f13496n = this.f13525m;
            }
            if (i11 == 1) {
                int iMax2 = Math.max(0, 0);
                iMax = Math.max(0, 0);
                i10 = iMax2;
            } else {
                iMax = 0;
            }
            gVar.f13494l = i10;
            gVar.f13495m = iMax;
            return gVar;
        }

        public final e b(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1971140436")) {
                return (e) iSurgeon.surgeon$dispatch("-1971140436", new Object[]{this, Integer.valueOf(i10)});
            }
            this.f13520h = i10;
            return this;
        }

        public final e c(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1207017046")) {
                return (e) iSurgeon.surgeon$dispatch("-1207017046", new Object[]{this, Integer.valueOf(i10)});
            }
            this.f13521i = i10;
            return this;
        }

        public final e d(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1227209123")) {
                return (e) iSurgeon.surgeon$dispatch("-1227209123", new Object[]{this, Integer.valueOf(i10)});
            }
            this.f13523k = i10;
            return this;
        }

        public final e e(int[] iArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "28786085")) {
                return (e) iSurgeon.surgeon$dispatch("28786085", new Object[]{this, iArr});
            }
            this.f13522j = iArr;
            return this;
        }

        public final e f(int[] iArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1578328590")) {
                return (e) iSurgeon.surgeon$dispatch("1578328590", new Object[]{this, iArr});
            }
            this.f13525m = iArr;
            return this;
        }

        public final e g(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1701019396")) {
                return (e) iSurgeon.surgeon$dispatch("-1701019396", new Object[]{this, Integer.valueOf(i10)});
            }
            this.f13524l = i10;
            return this;
        }

        public final void h(AssetManager assetManager, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1626915406")) {
            } else {
                this.f13518f = str;
                this.f13519g = assetManager;
            }
        }

        public final e i(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1594089859")) {
                return (e) iSurgeon.surgeon$dispatch("1594089859", new Object[]{this, Boolean.valueOf(z10)});
            }
            this.f13516d = z10;
            return this;
        }

        public final e j(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "213696248")) {
                return (e) iSurgeon.surgeon$dispatch("213696248", new Object[]{this, Boolean.valueOf(z10)});
            }
            this.f13517e = z10;
            return this;
        }

        public final e k(@NonNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1672817130")) {
                return (e) iSurgeon.surgeon$dispatch("1672817130", new Object[]{this, str});
            }
            this.f13529q = str;
            return this;
        }

        public final e l(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1156236795")) {
                return (e) iSurgeon.surgeon$dispatch("-1156236795", new Object[]{this, Integer.valueOf(i10)});
            }
            this.f13538z = i10;
            return this;
        }

        public final e m(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1188946647")) {
                return (e) iSurgeon.surgeon$dispatch("-1188946647", new Object[]{this, Integer.valueOf(i10)});
            }
            this.f13535w = i10;
            return this;
        }

        public final e n(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1190966728")) {
                return (e) iSurgeon.surgeon$dispatch("-1190966728", new Object[]{this, Integer.valueOf(i10)});
            }
            this.f13536x = i10;
            return this;
        }

        public final e o(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1774420193")) {
                return (e) iSurgeon.surgeon$dispatch("-1774420193", new Object[]{this, Integer.valueOf(i10)});
            }
            this.f13537y = i10;
            return this;
        }

        public final e p(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1769973953")) {
                return (e) iSurgeon.surgeon$dispatch("-1769973953", new Object[]{this, str});
            }
            this.f13530r = str;
            return this;
        }

        public final e q(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "827467166")) {
                return (e) iSurgeon.surgeon$dispatch("827467166", new Object[]{this, Integer.valueOf(i10)});
            }
            this.f13533u = i10;
            return this;
        }

        public final void r(float f10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "419437375")) {
            } else {
                this.f13531s = f10;
            }
        }

        public final void s(float f10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1373666270")) {
            } else {
                this.f13532t = f10;
            }
        }

        public final e t(float f10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1711226828")) {
                return (e) iSurgeon.surgeon$dispatch("-1711226828", new Object[]{this, Float.valueOf(f10)});
            }
            this.f13534v = f10;
            return this;
        }

        public final e u(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1748023475") ? (e) iSurgeon.surgeon$dispatch("1748023475", new Object[]{this, Integer.valueOf(i10)}) : this;
        }

        public final e v(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "56556325")) {
                return (e) iSurgeon.surgeon$dispatch("56556325", new Object[]{this, Integer.valueOf(i10)});
            }
            this.f13528p = i10;
            return this;
        }

        public final void w(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1549126955")) {
            } else {
                this.f13515c = Integer.valueOf(i10);
            }
        }

        public final e x(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1339772331")) {
                return (e) iSurgeon.surgeon$dispatch("-1339772331", new Object[]{this, Integer.valueOf(i10)});
            }
            this.f13514b = i10;
            return this;
        }

        public final e y(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "584373772")) {
                return (e) iSurgeon.surgeon$dispatch("584373772", new Object[]{this, Integer.valueOf(i10)});
            }
            this.f13527o = i10;
            return this;
        }

        public final e z(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1107093378")) {
                return (e) iSurgeon.surgeon$dispatch("-1107093378", new Object[]{this, Integer.valueOf(i10)});
            }
            this.f13526n = i10;
            return this;
        }
    }

    @Override // g6.b
    public final Spanned a(boolean z10) {
        List<Object> list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-87692423")) {
            return (Spanned) iSurgeon.surgeon$dispatch("-87692423", new Object[]{this, Boolean.valueOf(z10)});
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.B > 0) {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.setSpan(new h6.e(this.B), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1391466090")) {
            list = (List) iSurgeon2.surgeon$dispatch("-1391466090", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            if (!z10 || this.F == null) {
                this.F = b();
            }
            list = this.F;
        }
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) getText());
        Iterator<Object> it = list.iterator();
        while (it.hasNext()) {
            spannableStringBuilder.setSpan(it.next(), length, spannableStringBuilder.length(), 33);
        }
        if (this.C > 0) {
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.setSpan(new h6.e(this.C), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01cd  */
    public final List<Object> b() {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        boolean zBooleanValue3 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "967617034")) {
            return (List) iSurgeon.surgeon$dispatch("967617034", new Object[]{this});
        }
        LinkedList linkedList = new LinkedList();
        if (this.f13484b >= 0) {
            linkedList.add(new AbsoluteSizeSpan(this.f13484b, true));
        }
        double d10 = this.K;
        if (d10 > 0.0d) {
            linkedList.add(new h6.f(d10));
        }
        if (this.f13485c != null) {
            linkedList.add(new ForegroundColorSpan(this.f13485c.intValue()));
        }
        if (this.f13497o != 0) {
            linkedList.add(new CloneableUnderlineSpan(this.f13498p));
        }
        if (this.f13499q != 0) {
            linkedList.add(new StrikethroughSpan());
        }
        if (this.f13486d) {
            linkedList.add(new StyleSpan(1));
        }
        if (this.f13487e) {
            linkedList.add(new StyleSpan(2));
        }
        if (this.f13490h != 0) {
            linkedList.add(new BackgroundColorSpan(this.f13490h));
        }
        this.G = new h6.b();
        this.H = new h6.a();
        this.I = new h6.b();
        this.J = new h6.a();
        linkedList.add(this.G);
        linkedList.add(this.H);
        linkedList.add(this.I);
        linkedList.add(this.J);
        if (this.f13502t != null) {
            this.G.b(new g6.c(this));
        }
        if (this.f13503u != null) {
            this.H.c(new g6.d(this));
        }
        if (this.f13504v != null) {
            this.I.b(new g6.e(this));
        }
        if (this.f13505w != null) {
            this.J.c(new f(this));
        }
        if (this.A != 0.0f && this.f13508z != 0) {
            linkedList.add(new h6.d(this.A, this.f13506x, this.f13507y, this.f13508z));
        }
        if (this.f13488f != null && this.f13489g != null && Build.VERSION.SDK_INT >= 28) {
            f6.c cVarA = f6.c.a();
            String str = this.f13488f;
            linkedList.add(new TypefaceSpan(cVarA.b(str, Typeface.createFromAsset(this.f13489g, str))));
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon2, "-1953654947")) {
            int[] iArr = this.f13492j;
            if (iArr != null && iArr.length == 4) {
                int length = iArr.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        zBooleanValue = false;
                        break;
                    }
                    if (iArr[i10] > 0) {
                        zBooleanValue = true;
                        break;
                    }
                    i10++;
                }
            } else {
                zBooleanValue = false;
                break;
            }
        } else {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1953654947", new Object[]{this})).booleanValue();
        }
        if (zBooleanValue && this.f13491i != 0) {
            linkedList.add(new h6.g(this.f13485c, this.f13492j, this.f13491i, this.f13493k, this.f13494l, this.f13495m, this.f13490h, this.f13496n, this.B, this.C, this.D, this.E));
        } else if (this.f13490h != 0) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (!InstrumentAPI.support(iSurgeon3, "-1893198857")) {
                int[] iArr2 = this.f13496n;
                if (iArr2 != null && iArr2.length == 4) {
                    int length2 = iArr2.length;
                    int i11 = 0;
                    while (true) {
                        if (i11 >= length2) {
                            zBooleanValue2 = false;
                            break;
                        }
                        if (iArr2[i11] > 0) {
                            zBooleanValue2 = true;
                            break;
                        }
                        i11++;
                    }
                } else {
                    zBooleanValue2 = false;
                    break;
                }
            } else {
                zBooleanValue2 = ((Boolean) iSurgeon3.surgeon$dispatch("-1893198857", new Object[]{this})).booleanValue();
            }
            if (zBooleanValue2) {
                linkedList.add(new h6.g(this.f13485c, this.f13492j, this.f13491i, this.f13493k, this.f13494l, this.f13495m, this.f13490h, this.f13496n, this.B, this.C, this.D, this.E));
            } else {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "1650144230")) {
                    zBooleanValue3 = ((Boolean) iSurgeon4.surgeon$dispatch("1650144230", new Object[]{this})).booleanValue();
                } else if (this.B > 0 || this.C > 0 || this.D > 0 || this.E > 0) {
                    zBooleanValue3 = true;
                }
                if (zBooleanValue3) {
                    linkedList.add(new h6.g(this.f13485c, this.f13492j, this.f13491i, this.f13493k, this.f13494l, this.f13495m, this.f13490h, this.f13496n, this.B, this.C, this.D, this.E));
                }
            }
        }
        return linkedList;
    }

    @Nullable
    public final Integer c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1619164736") ? (Integer) iSurgeon.surgeon$dispatch("-1619164736", new Object[]{this}) : this.f13485c;
    }

    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1843750208") ? ((Integer) iSurgeon.surgeon$dispatch("1843750208", new Object[]{this})).intValue() : this.f13484b;
    }

    public final void e(double d10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1269222154")) {
            iSurgeon.surgeon$dispatch("1269222154", new Object[]{this, Double.valueOf(d10)});
        } else {
            this.K = d10;
        }
    }

    public final void f(g6.b.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1434928424")) {
            iSurgeon.surgeon$dispatch("1434928424", new Object[]{this, aVar});
            return;
        }
        this.f13502t = (AHETextSpanWidgetNode.a) aVar;
        if (this.F == null) {
            this.F = b();
        } else {
            this.G.b(new c());
        }
    }

    public final void g(g6.b.InterfaceC0124b interfaceC0124b) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "912391916")) {
            iSurgeon.surgeon$dispatch("912391916", new Object[]{this, interfaceC0124b});
            return;
        }
        this.f13503u = (AHETextSpanWidgetNode.b) interfaceC0124b;
        if (this.F == null) {
            this.F = b();
        } else {
            this.H.c(new d());
        }
    }

    @Override // g6.b
    @NonNull
    public final String getText() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2046170322")) {
            return (String) iSurgeon.surgeon$dispatch("2046170322", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder();
        int i10 = this.B;
        String str = CodeInputView.EMPTY_TEXT;
        sb2.append(i10 > 0 ? " " : CodeInputView.EMPTY_TEXT);
        sb2.append(this.f13483a);
        if (this.C > 0) {
            str = " ";
        }
        sb2.append(str);
        return sb2.toString();
    }

    public final void h(g6.b.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1330054956")) {
            iSurgeon.surgeon$dispatch("1330054956", new Object[]{this, cVar});
        } else {
            this.f13505w = (AHETextSpanWidgetNode.d) cVar;
            this.J.c(new b());
        }
    }

    public final void i(g6.b.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-810393612")) {
            iSurgeon.surgeon$dispatch("-810393612", new Object[]{this, dVar});
        } else {
            this.f13504v = (AHETextSpanWidgetNode.c) dVar;
            this.I.b(new a());
        }
    }
}
