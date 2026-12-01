package s4;

import android.taobao.windvane.jsbridge.utils.StatusBarUtils;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHEDataParserAdd;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHEDataParserDiv;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHEDataParserEqual;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHEDataParserGreater;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHEDataParserGreaterEqual;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHEDataParserMod;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHEDataParserMul;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHEDataParserNotEqual;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHEDataParserSub;
import com.ahe.android.hybridengine.expression.expr_v2.AHEExprFunctionError;
import com.ahe.android.hybridengine.expression.parser.AHEAbsDataParser;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.parser.JSONToken;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Stack;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AHEDataParserAdd f15757e = new AHEDataParserAdd();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AHEDataParserSub f15758f = new AHEDataParserSub();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AHEDataParserMul f15759g = new AHEDataParserMul();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AHEDataParserDiv f15760h = new AHEDataParserDiv();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final AHEDataParserMod f15761i = new AHEDataParserMod();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final AHEDataParserGreater f15762j = new AHEDataParserGreater();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final AHEDataParserEqual f15763k = new AHEDataParserEqual();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final AHEDataParserNotEqual f15764l = new AHEDataParserNotEqual();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final AHEDataParserGreaterEqual f15765m = new AHEDataParserGreaterEqual();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f15766a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<d> f15767b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Stack<d> f15768c = new Stack<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f15769d = false;

    public final void a(byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1789415142")) {
            iSurgeon.surgeon$dispatch("1789415142", new Object[]{this, bArr, 0});
            return;
        }
        this.f15769d = true;
        a aVar = this.f15766a;
        aVar.f(bArr);
        int iC = aVar.c();
        ArrayList<d> arrayList = this.f15767b;
        arrayList.clear();
        arrayList.ensureCapacity(iC);
        for (int i10 = 0; i10 < iC; i10++) {
            arrayList.add(null);
        }
    }

    public final d b(d dVar, d dVar2, p4.c cVar, AHERuntimeContext aHERuntimeContext, AHEAbsDataParser aHEAbsDataParser) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1903535911")) {
            return (d) iSurgeon.surgeon$dispatch("-1903535911", new Object[]{this, dVar, dVar2, cVar, aHERuntimeContext, aHEAbsDataParser});
        }
        d[] dVarArr = {dVar, dVar2};
        f fVar = new f();
        fVar.b(cVar);
        try {
            return aHEAbsDataParser.call(aHERuntimeContext, null, 2, dVarArr, fVar);
        } catch (Throwable th2) {
            d.H();
            throw new IllegalArgumentException(i.a.a(th2, new StringBuilder("FunctionError: ")), th2);
        }
    }

    public final d c(d dVar, d dVar2, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1324749704")) {
            return (d) iSurgeon.surgeon$dispatch("1324749704", new Object[]{this, dVar, dVar2, Boolean.valueOf(z10)});
        }
        switch (dVar.p()) {
            case 0:
            case 1:
                return d.H();
            case 2:
            case 3:
            case 4:
            case 9:
                return d.K();
            case 5:
                if (!dVar2.A()) {
                    if (dVar2.w() && z10) {
                        return (dVar2.l() < 0 || dVar2.l() >= ((long) dVar.o().length())) ? d.K() : d.J(String.valueOf(dVar.o().charAt((int) dVar2.l())));
                    }
                    throw new IllegalStateException("get property on string is not allowed of key: " + dVar2.f());
                }
                if ("length".equals(dVar2.o())) {
                    return d.G(dVar.o().length());
                }
                if ("substring".equals(dVar2.o())) {
                    return b.c("substring");
                }
                break;
            case 6:
                break;
            case 7:
                if (z10) {
                    return e(dVar.n(), dVar2.toString());
                }
                if (dVar2.A()) {
                    return e(dVar.n(), dVar2.o());
                }
                throw new IllegalStateException("get property object is not allowed of type: " + dVar2.q());
            case 8:
                return !dVar2.A() ? d.K() : dVar.i().a(dVar2.o());
            default:
                throw new IllegalStateException("Unsupported type: " + dVar.p());
        }
        if (dVar2.A()) {
            if ("length".equals(dVar2.o())) {
                return d.G(dVar.g().size());
            }
            if ("slice".equals(dVar2.o())) {
                return b.c("slice");
            }
            return z10 ? d(dVar.g(), (int) dVar2.e()) : d.K();
        }
        if (!dVar2.w()) {
            return d.K();
        }
        if (!z10) {
            throw new IllegalStateException("get property on array is not allowed of number: " + dVar2.f());
        }
        JSONArray jSONArrayG = dVar.g();
        if (jSONArrayG != null) {
            return (dVar2.l() < 0 || dVar2.l() >= ((long) jSONArrayG.size())) ? d.K() : d(dVar.g(), (int) dVar2.l());
        }
        throw new IllegalStateException("get property on array is not allowed for null");
    }

    public final d d(JSONArray jSONArray, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1465519399")) {
            return (d) iSurgeon.surgeon$dispatch("1465519399", new Object[]{this, jSONArray, Integer.valueOf(i10)});
        }
        Object obj = jSONArray.get(i10);
        return obj == null ? d.K() : d.d(obj);
    }

    public final d e(JSONObject jSONObject, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-811905380")) {
            return (d) iSurgeon.surgeon$dispatch("-811905380", new Object[]{this, jSONObject, str});
        }
        Object obj = jSONObject.get(str);
        return obj == null ? d.K() : d.d(obj);
    }

    public final d f(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1265156362")) {
            return (d) iSurgeon.surgeon$dispatch("1265156362", new Object[]{this, Integer.valueOf(i10)});
        }
        ArrayList<d> arrayList = this.f15767b;
        d dVarB = arrayList.get(i10);
        if (dVarB == null) {
            dVarB = this.f15766a.b(i10);
            arrayList.set(i10, dVarB);
        }
        if (dVarB != null) {
            return dVarB;
        }
        throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i10, "Invalid const: "));
    }

    public final d g(AHERuntimeContext aHERuntimeContext, p4.c cVar, int i10, HashMap map, com.ahe.android.hybridengine.i iVar, com.ahe.android.hybridengine.i iVar2, com.ahe.android.hybridengine.i iVar3) {
        a aVar = this.f15766a;
        Stack<d> stack = this.f15768c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-249048716")) {
            return (d) iSurgeon.surgeon$dispatch("-249048716", new Object[]{this, aHERuntimeContext, cVar, Integer.valueOf(i10), map, iVar, iVar2, iVar3});
        }
        if (!this.f15769d) {
            throw new IllegalStateException("run before decode");
        }
        try {
            h(aHERuntimeContext, cVar, aVar.a(), aVar.e(i10), aVar.d(i10), map, iVar, iVar2, iVar3);
            if (stack.size() == 0) {
                throw new IllegalStateException("expression has no return value");
            }
            if (stack.size() <= 1) {
                return stack.pop();
            }
            throw new IllegalStateException("invalid stack size. vm error");
        } catch (Throwable th2) {
            stack.clear();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x040a  */
    /* JADX WARN: Code duplicated, block: B:64:0x01c9 A[PHI: r1
      0x01c9: PHI (r1v97 int) = (r1v43 int), (r1v44 int), (r1v99 int) binds: [B:111:0x0425, B:107:0x0406, B:63:0x01bd] A[DONT_GENERATE, DONT_INLINE]] */
    public final void h(AHERuntimeContext aHERuntimeContext, p4.c cVar, byte[] bArr, int i10, int i11, HashMap map, com.ahe.android.hybridengine.i iVar, com.ahe.android.hybridengine.i iVar2, com.ahe.android.hybridengine.i iVar3) {
        c cVar2;
        int iC;
        d dVarE;
        c cVar3 = this;
        boolean z10 = false;
        int i12 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1565884145")) {
            iSurgeon.surgeon$dispatch("-1565884145", new Object[]{cVar3, aHERuntimeContext, cVar, bArr, Integer.valueOf(i10), Integer.valueOf(i11), map, iVar, iVar2, iVar3});
            return;
        }
        int i13 = 0;
        while (i13 < i11) {
            int i14 = i10 + i13;
            byte b10 = bArr[i14];
            int iA = i.a(i14, bArr);
            int iC2 = i.c(iA);
            i.b(iA);
            if (i13 + iC2 + i12 > i11) {
                throw new IllegalStateException("Exceed End of code");
            }
            Stack<d> stack = cVar3.f15768c;
            switch (b10) {
                case 0:
                    throw new IllegalStateException(androidx.appcompat.view.menu.c.a(i13, "OP Invalid in pc:"));
                case 1:
                    i13 = i13;
                    cVar2 = cVar3;
                    String strO = cVar2.f(u4.a.b(i14 + 1, bArr)).o();
                    d dVar = (d) map.get(strO);
                    if (dVar != null) {
                        stack.push(dVar);
                    } else {
                        d dVarC = iVar3.c(strO, aHERuntimeContext);
                        if (dVarC != null) {
                            stack.push(dVarC);
                        } else {
                            d dVarC2 = b.c(strO);
                            if (dVarC2 == null) {
                                throw new IllegalArgumentException(android.taobao.windvane.embed.a.c("找不到对应变量或者表达式函数 ", strO));
                            }
                            stack.push(dVarC2);
                        }
                    }
                    i13 = i13;
                    i13 = iC2 + 1 + i13;
                    cVar3 = cVar2;
                    z10 = false;
                    i12 = 1;
                    break;
                case 2:
                    i13 = i13;
                    cVar2 = cVar3;
                    stack.push(cVar2.f(u4.a.b(i14 + 1, bArr)));
                    i13 = i13;
                    i13 = iC2 + 1 + i13;
                    cVar3 = cVar2;
                    z10 = false;
                    i12 = 1;
                    break;
                case 3:
                    i13 = i13;
                    cVar2 = cVar3;
                    stack.pop();
                    i13 = i13;
                    i13 = iC2 + 1 + i13;
                    cVar3 = cVar2;
                    z10 = false;
                    i12 = 1;
                    break;
                case 4:
                    i13 = i13;
                    cVar2 = cVar3;
                    stack.push(stack.peek());
                    i13 = i13;
                    i13 = iC2 + 1 + i13;
                    cVar3 = cVar2;
                    z10 = false;
                    i12 = 1;
                    break;
                case 5:
                    i13 = i13;
                    cVar2 = cVar3;
                    int iA2 = u4.a.a(i14 + 1, bArr);
                    d[] dVarArr = new d[iA2];
                    for (int i15 = 0; i15 < iA2; i15++) {
                        dVarArr[(iA2 - i15) - 1] = stack.pop();
                    }
                    d dVarPop = stack.pop();
                    d dVarPop2 = stack.pop();
                    if (!dVarPop.v()) {
                        throw new IllegalArgumentException("call on none function value: " + dVarPop);
                    }
                    try {
                        f fVar = new f();
                        fVar.b(cVar);
                        stack.push(dVarPop.k().call(aHERuntimeContext, dVarPop2, iA2, dVarArr, fVar));
                        i13 = i13;
                        i13 = iC2 + 1 + i13;
                        cVar3 = cVar2;
                        z10 = false;
                        i12 = 1;
                    } catch (AHEExprFunctionError e10) {
                        throw new IllegalArgumentException("FunctionError: " + e10.getMessage(), e10);
                    }
                    break;
                    break;
                case 6:
                    i13 = i13;
                    cVar2 = cVar3;
                    int iA3 = u4.a.a(i14 + 1, bArr);
                    int iB = u4.a.b(i14 + 2, bArr);
                    int iB2 = u4.a.b(i14 + 4, bArr);
                    d dVarF = cVar2.f(iB);
                    d dVarF2 = cVar2.f(iB2);
                    if (iVar == null || !iVar.d()) {
                        throw new IllegalArgumentException("can not find js instance!");
                    }
                    d[] dVarArr2 = new d[iA3];
                    for (int i16 = 0; i16 < iA3; i16++) {
                        dVarArr2[(iA3 - i16) - 1] = stack.pop();
                    }
                    iVar.b(aHERuntimeContext, cVar, dVarF.o(), dVarF2.o(), iA3, dVarArr2);
                    stack.push(d.H());
                    i13 = i13;
                    i13 = iC2 + 1 + i13;
                    cVar3 = cVar2;
                    z10 = false;
                    i12 = 1;
                    break;
                    break;
                case 7:
                    i13 = i13;
                    cVar2 = cVar3;
                    stack.push(cVar2.c(stack.pop(), stack.pop(), true));
                    i13 = i13;
                    i13 = iC2 + 1 + i13;
                    cVar3 = cVar2;
                    z10 = false;
                    i12 = 1;
                    break;
                case 8:
                    i13 = i13;
                    cVar2 = cVar3;
                    stack.push(cVar2.c(stack.pop(), cVar2.f(u4.a.b(i14 + 1, bArr)), z10));
                    i13 = i13;
                    i13 = iC2 + 1 + i13;
                    cVar3 = cVar2;
                    z10 = false;
                    i12 = 1;
                    break;
                case 9:
                    i13 = i13;
                    d dVarB = b(stack.pop(), stack.pop(), cVar, aHERuntimeContext, f15757e);
                    cVar2 = this;
                    stack.push(dVarB);
                    i13 = i13;
                    i13 = iC2 + 1 + i13;
                    cVar3 = cVar2;
                    z10 = false;
                    i12 = 1;
                    break;
                case 10:
                    stack.push(b(stack.pop(), stack.pop(), cVar, aHERuntimeContext, f15758f));
                    cVar2 = this;
                    i13 = i13;
                    i13 = iC2 + 1 + i13;
                    cVar3 = cVar2;
                    z10 = false;
                    i12 = 1;
                    break;
                case 11:
                    stack.push(b(stack.pop(), stack.pop(), cVar, aHERuntimeContext, f15759g));
                    cVar2 = this;
                    i13 = i13;
                    i13 = iC2 + 1 + i13;
                    cVar3 = cVar2;
                    z10 = false;
                    i12 = 1;
                    break;
                case 12:
                    stack.push(b(stack.pop(), stack.pop(), cVar, aHERuntimeContext, f15760h));
                    cVar2 = this;
                    i13 = i13;
                    i13 = iC2 + 1 + i13;
                    cVar3 = cVar2;
                    z10 = false;
                    i12 = 1;
                    break;
                case JSONToken.RBRACE /* 13 */:
                    stack.push(b(stack.pop(), stack.pop(), cVar, aHERuntimeContext, f15761i));
                    cVar2 = this;
                    i13 = i13;
                    i13 = iC2 + 1 + i13;
                    cVar3 = cVar2;
                    z10 = false;
                    i12 = 1;
                    break;
                case JSONToken.LBRACKET /* 14 */:
                    iC = u4.a.c(i14 + 1, bArr);
                    if (stack.pop().c()) {
                        i13 = i13;
                    } else {
                        i13 = (iC - iC2) - 1;
                    }
                    cVar2 = this;
                    i13 = iC2 + 1 + i13;
                    cVar3 = cVar2;
                    z10 = false;
                    i12 = 1;
                    break;
                case 15:
                    iC = u4.a.c(i14 + 1, bArr);
                    if (stack.pop().c()) {
                        i13 = (iC - iC2) - 1;
                    } else {
                        i13 = i13;
                    }
                    cVar2 = this;
                    i13 = iC2 + 1 + i13;
                    cVar3 = cVar2;
                    z10 = false;
                    i12 = 1;
                    break;
                case 16:
                case 33:
                case 34:
                case 35:
                    i13 = i13;
                    cVar2 = this;
                    i13 = i13;
                    i13 = iC2 + 1 + i13;
                    cVar3 = cVar2;
                    z10 = false;
                    i12 = 1;
                    break;
                case JSONToken.COLON /* 17 */:
                    stack.push(b(stack.pop(), stack.pop(), cVar, aHERuntimeContext, f15762j));
                    cVar2 = this;
                    i13 = i13;
                    i13 = iC2 + 1 + i13;
                    cVar3 = cVar2;
                    z10 = false;
                    i12 = 1;
                    break;
                case 18:
                    stack.push(b(stack.pop(), stack.pop(), cVar, aHERuntimeContext, f15764l));
                    cVar2 = this;
                    i13 = i13;
                    i13 = iC2 + 1 + i13;
                    cVar3 = cVar2;
                    z10 = false;
                    i12 = 1;
                    break;
                case 19:
                    stack.push(b(stack.pop(), stack.pop(), cVar, aHERuntimeContext, f15763k));
                    cVar2 = this;
                    i13 = i13;
                    i13 = iC2 + 1 + i13;
                    cVar3 = cVar2;
                    z10 = false;
                    i12 = 1;
                    break;
                case 20:
                    stack.push(b(stack.pop(), stack.pop(), cVar, aHERuntimeContext, f15765m));
                    cVar2 = this;
                    i13 = i13;
                    i13 = iC2 + 1 + i13;
                    cVar3 = cVar2;
                    z10 = false;
                    i12 = 1;
                    break;
                case JSONToken.SET /* 21 */:
                    i13 = i13;
                    stack.push(d.C(stack.pop().c() && stack.pop().c()));
                    cVar2 = this;
                    i13 = i13;
                    i13 = iC2 + 1 + i13;
                    cVar3 = cVar2;
                    z10 = false;
                    i12 = 1;
                    break;
                case 22:
                    i13 = i13;
                    stack.push(d.C(stack.pop().c() || stack.pop().c()));
                    cVar2 = this;
                    i13 = i13;
                    i13 = iC2 + 1 + i13;
                    cVar3 = cVar2;
                    z10 = false;
                    i12 = 1;
                    break;
                case 23:
                    i13 = i13;
                    stack.push(d.C(!stack.pop().c()));
                    cVar2 = this;
                    i13 = i13;
                    i13 = iC2 + 1 + i13;
                    cVar3 = cVar2;
                    z10 = false;
                    i12 = 1;
                    break;
                case 24:
                    i13 = i13;
                    stack.push(d.C(true));
                    cVar2 = this;
                    i13 = i13;
                    i13 = iC2 + 1 + i13;
                    cVar3 = cVar2;
                    z10 = false;
                    i12 = 1;
                    break;
                case 25:
                    i13 = i13;
                    stack.push(d.C(z10));
                    cVar2 = this;
                    i13 = i13;
                    i13 = iC2 + 1 + i13;
                    cVar3 = cVar2;
                    z10 = false;
                    i12 = 1;
                    break;
                case 26:
                    i13 = i13;
                    stack.push(d.G(u4.a.a(i14 + 1, bArr)));
                    cVar2 = this;
                    i13 = i13;
                    i13 = iC2 + 1 + i13;
                    cVar3 = cVar2;
                    z10 = false;
                    i12 = 1;
                    break;
                case 27:
                    i13 = i13;
                    stack.push(d.G(u4.a.b(i14 + 1, bArr)));
                    cVar2 = this;
                    i13 = i13;
                    i13 = iC2 + 1 + i13;
                    cVar3 = cVar2;
                    z10 = false;
                    i12 = 1;
                    break;
                case 28:
                    i13 = i13;
                    stack.push(d.G(u4.a.d(i14 + 1, bArr)));
                    cVar2 = this;
                    i13 = i13;
                    i13 = iC2 + 1 + i13;
                    cVar3 = cVar2;
                    z10 = false;
                    i12 = 1;
                    break;
                case 29:
                    i13 = i13;
                    stack.push(d.G(u4.a.f(i14 + 1, bArr)));
                    cVar2 = this;
                    i13 = i13;
                    i13 = iC2 + 1 + i13;
                    cVar3 = cVar2;
                    z10 = false;
                    i12 = 1;
                    break;
                case v0.b.HIGH_LIMITED_APP_NUM /* 30 */:
                    i13 = i13;
                    stack.push(d.E(u4.a.e(i14 + 1, bArr)));
                    cVar2 = this;
                    i13 = i13;
                    i13 = iC2 + 1 + i13;
                    cVar3 = cVar2;
                    z10 = false;
                    i12 = 1;
                    break;
                case 31:
                    i13 = i13;
                    stack.push(d.H());
                    cVar2 = this;
                    i13 = i13;
                    i13 = iC2 + 1 + i13;
                    cVar3 = cVar2;
                    z10 = false;
                    i12 = 1;
                    break;
                case 32:
                    i13 = i13;
                    stack.push(d.K());
                    cVar2 = this;
                    i13 = i13;
                    i13 = iC2 + 1 + i13;
                    cVar3 = cVar2;
                    z10 = false;
                    i12 = 1;
                    break;
                case 36:
                default:
                    throw new IllegalStateException(androidx.appcompat.view.menu.c.a(iA, "Unsupported code: "));
                case 37:
                    i13 = i13;
                    d dVarPop3 = stack.pop();
                    if (dVarPop3.w()) {
                        dVarE = d.G(-dVarPop3.l());
                    } else {
                        if (!dVarPop3.u()) {
                            throw new IllegalStateException("Can't do -" + dVarPop3);
                        }
                        dVarE = d.E(-dVarPop3.j());
                    }
                    stack.push(dVarE);
                    cVar2 = this;
                    i13 = i13;
                    i13 = iC2 + 1 + i13;
                    cVar3 = cVar2;
                    z10 = false;
                    i12 = 1;
                    break;
                case 38:
                    iC = u4.a.c(i14 + 1, bArr);
                    i13 = (iC - iC2) - 1;
                    cVar2 = this;
                    i13 = iC2 + 1 + i13;
                    cVar3 = cVar2;
                    z10 = false;
                    i12 = 1;
                    break;
                case StatusBarUtils.DEFAULT_STATUS_BAR_HEIGHT_DP /* 39 */:
                    i13 = i13;
                    stack.push(d.J(stack.pop().M()));
                    cVar2 = this;
                    i13 = i13;
                    i13 = iC2 + 1 + i13;
                    cVar3 = cVar2;
                    z10 = false;
                    i12 = 1;
                    break;
                case 40:
                    i13 = i13;
                    int iA4 = u4.a.a(i14 + 1, bArr);
                    d[] dVarArr3 = new d[iA4];
                    for (int i17 = 0; i17 < iA4; i17++) {
                        dVarArr3[(iA4 - i17) - 1] = stack.pop();
                    }
                    d dVarPop4 = stack.pop();
                    if (!dVarPop4.w()) {
                        throw new IllegalArgumentException("invalid call to AHE event: " + dVarPop4);
                    }
                    if (iVar2 != null) {
                        try {
                            d dVarA = iVar2.a(aHERuntimeContext, cVar, dVarPop4.l(), 0, iA4, dVarArr3);
                            if (dVarA == null) {
                                dVarA = d.K();
                            }
                            stack.push(dVarA);
                        } catch (Throwable th2) {
                            throw new IllegalArgumentException(i.a.a(th2, new StringBuilder("Call AHEEventError: ")), th2);
                        }
                    } else {
                        stack.push(d.K());
                    }
                    cVar2 = this;
                    i13 = i13;
                    i13 = iC2 + 1 + i13;
                    cVar3 = cVar2;
                    z10 = false;
                    i12 = 1;
                    break;
                    break;
                case 41:
                    int iA5 = u4.a.a(i14 + i12, bArr);
                    d[] dVarArr4 = new d[iA5];
                    for (int i18 = 0; i18 < iA5; i18 += i12) {
                        dVarArr4[(iA5 - i18) - 1] = stack.pop();
                    }
                    d dVarPop5 = stack.pop();
                    if (!dVarPop5.w()) {
                        throw new IllegalArgumentException("invalid call to AHE event: " + dVarPop5);
                    }
                    if (iVar2 != null) {
                        try {
                            i13 = i13;
                            try {
                                d dVarA2 = iVar2.a(aHERuntimeContext, cVar, dVarPop5.l(), 1, iA5, dVarArr4);
                                if (dVarA2 == null) {
                                    dVarA2 = d.K();
                                }
                                stack.push(dVarA2);
                            } catch (Throwable th3) {
                                th = th3;
                                throw new IllegalArgumentException(i.a.a(th, new StringBuilder("Call AHEEventError: ")), th);
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } else {
                        i13 = i13;
                        stack.push(d.K());
                    }
                    cVar2 = this;
                    i13 = i13;
                    i13 = iC2 + 1 + i13;
                    cVar3 = cVar2;
                    z10 = false;
                    i12 = 1;
                    break;
                    break;
                case 42:
                    int iC3 = u4.a.c(i14 + i12, bArr);
                    d dVarPop6 = stack.pop();
                    if (dVarPop6.x()) {
                        stack.push(d.K());
                        i13 = (iC3 - iC2) - 1;
                    } else {
                        stack.push(dVarPop6);
                    }
                    cVar2 = cVar3;
                    i13 = iC2 + 1 + i13;
                    cVar3 = cVar2;
                    z10 = false;
                    i12 = 1;
                    break;
            }
        }
    }

    public final void i(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2144716344")) {
            iSurgeon.surgeon$dispatch("2144716344", new Object[]{this, bVar});
        }
    }

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-382988248")) {
            return (String) iSurgeon.surgeon$dispatch("-382988248", new Object[]{this});
        }
        return "AHEExprVM{mConst=" + this.f15767b + ", mVarStack=" + this.f15768c + '}';
    }
}
