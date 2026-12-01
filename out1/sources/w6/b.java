package w6;

import android.taobao.windvane.jsbridge.WVPluginManager;
import aq0.a0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Stack;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.objecthunter.exp4j.tokenizer.UnknownFunctionOrVariableException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f16743a = new a("max", 2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0219b f16744b = new C0219b("min", 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f16745c = new c("case", 3);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f16746d = new d(2, 499, true, "<");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f16747e = new e(2, 499, true, "<=");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f f16748f = new f(2, 499, true, ">");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final g f16749g = new g(2, 499, true, ">=");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final h f16750h = new h(2, 499, true, "==");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final i f16751i = new i(2, 499, true, "!=");

    public static class a extends qy1.a {
        public final double a(double... dArr) {
            return Math.max(dArr[0], dArr[1]);
        }
    }

    /* JADX INFO: renamed from: w6.b$b, reason: collision with other inner class name */
    public static class C0219b extends qy1.a {
        public final double a(double... dArr) {
            return Math.min(dArr[0], dArr[1]);
        }
    }

    public static class c extends qy1.a {
        public final double a(double... dArr) {
            return dArr[0] > 0.0d ? dArr[1] : dArr[2];
        }
    }

    public static class d extends ry1.a {
        public final double a(double[] dArr) {
            return dArr[0] < dArr[1] ? 1.0d : 0.0d;
        }
    }

    public static class e extends ry1.a {
        public final double a(double[] dArr) {
            return dArr[0] <= dArr[1] ? 1.0d : 0.0d;
        }
    }

    public static class f extends ry1.a {
        public final double a(double[] dArr) {
            return dArr[0] >= dArr[1] ? 1.0d : 0.0d;
        }
    }

    public static class g extends ry1.a {
        public final double a(double[] dArr) {
            return dArr[0] >= dArr[1] ? 1.0d : 0.0d;
        }
    }

    public static class h extends ry1.a {
        public final double a(double[] dArr) {
            return Double.compare(dArr[0], dArr[1]) == 0 ? 1.0d : 0.0d;
        }
    }

    public static class i extends ry1.a {
        public final double a(double[] dArr) {
            return Double.compare(dArr[0], dArr[1]) != 0 ? 1.0d : 0.0d;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:133:0x026e  */
    /* JADX WARN: Code duplicated, block: B:325:0x0271 A[SYNTHETIC] */
    public static double a(JSONObject jSONObject, JSONObject jSONObject2) {
        int i10;
        int length;
        int i11;
        int i12;
        sy1.a fVar;
        sy1.a dVar;
        int i13;
        int i14;
        ry1.a aVarA;
        int i15;
        ry1.a aVar;
        int i16;
        String strTrim = jSONObject.getString("netQualityScoreExp").trim();
        String string = jSONObject2.getString(WVPluginManager.KEY_METHOD);
        if (!"tcpping".equals(string) && !"ping".equals(string) && !"udp".equals(string)) {
            return -1.0d;
        }
        Matcher matcher = Pattern.compile("\\$\\{(.+?)\\}").matcher(strTrim);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            Object obj = jSONObject2.get(matcher.group(1));
            matcher.appendReplacement(stringBuffer, obj == null ? CodeInputView.EMPTY_TEXT : obj.toString());
        }
        matcher.appendTail(stringBuffer);
        String string2 = stringBuffer.toString();
        String str = "netd.NetQExpUtils";
        fh.b.c("netd.NetQExpUtils", "finalNetQExp: " + string2);
        py1.b bVar = new py1.b(string2);
        a aVar2 = f16743a;
        HashMap map = bVar.a;
        map.put(((qy1.a) aVar2).a, aVar2);
        C0219b c0219b = f16744b;
        map.put(((qy1.a) c0219b).a, c0219b);
        c cVar = f16745c;
        map.put(((qy1.a) cVar).a, cVar);
        bVar.a(f16746d);
        bVar.a(f16747e);
        bVar.a(f16748f);
        bVar.a(f16749g);
        bVar.a(f16750h);
        bVar.a(f16751i);
        if (string2.length() == 0) {
            throw new IllegalArgumentException("The expression can not be empty");
        }
        HashSet<String> hashSet = bVar.c;
        String str2 = "pi";
        hashSet.add("pi");
        String str3 = "π";
        hashSet.add("π");
        String str4 = "e";
        hashSet.add("e");
        String str5 = "φ";
        hashSet.add("φ");
        for (String str6 : hashSet) {
            if (qy1.b.a(str6) != null || map.containsKey(str6)) {
                throw new IllegalArgumentException(android.taobao.windvane.extra.uc.i.b("A variable can not have the same name as a function [", str6, "]"));
            }
        }
        HashMap map2 = bVar.b;
        Stack stack = new Stack();
        ArrayList arrayList = new ArrayList();
        char[] charArray = string2.trim().toCharArray();
        int length2 = charArray.length;
        sy1.a aVar3 = null;
        int i17 = 0;
        while (true) {
            String str7 = str;
            if (charArray.length <= i17) {
                String str8 = str2;
                String str9 = str3;
                String str10 = str4;
                String str11 = str5;
                while (!stack.empty()) {
                    sy1.g gVar = (sy1.g) stack.pop();
                    int i18 = gVar.a;
                    if (i18 == 5 || i18 == 4) {
                        throw new IllegalArgumentException("Mismatched parentheses detected. Please check the expression");
                    }
                    arrayList.add(gVar);
                }
                sy1.d[] dVarArr = (sy1.g[]) arrayList.toArray(new sy1.g[arrayList.size()]);
                map.keySet();
                HashMap map3 = new HashMap(4);
                Double dValueOf = Double.valueOf(3.141592653589793d);
                map3.put(str8, dValueOf);
                map3.put(str9, dValueOf);
                map3.put(str11, Double.valueOf(1.61803398874d));
                map3.put(str10, Double.valueOf(2.718281828459045d));
                py1.a aVar4 = new py1.a();
                aVar4.a = new double[5];
                aVar4.b = -1;
                int i19 = 0;
                while (i19 < dVarArr.length) {
                    sy1.d dVar2 = dVarArr[i19];
                    int i20 = ((sy1.g) dVar2).a;
                    if (i20 == 1) {
                        aVar4.b(dVar2.b);
                    } else {
                        if (i20 == 6) {
                            String str12 = ((sy1.h) dVar2).b;
                            Double d10 = (Double) map3.get(str12);
                            if (d10 == null) {
                                throw new IllegalArgumentException(android.taobao.windvane.extra.uc.i.b("No value has been set for the setVariable '", str12, "'."));
                            }
                            aVar4.b(d10.doubleValue());
                        } else if (i20 == 2) {
                            int i21 = aVar4.b + 1;
                            ry1.a aVar5 = ((sy1.f) dVar2).b;
                            int i22 = aVar5.a;
                            if (i21 < i22) {
                                throw new IllegalArgumentException(a0.b(new StringBuilder("Invalid number of operands available for '"), aVar5.c, "' operator"));
                            }
                            if (i22 == 2) {
                                aVar4.b(aVar5.a(new double[]{aVar4.a(), aVar4.a()}));
                            } else if (i22 == 1) {
                                aVar4.b(aVar5.a(new double[]{aVar4.a()}));
                            }
                            i10 = 1;
                        } else {
                            if (i20 == 3) {
                                qy1.a aVar6 = ((sy1.c) dVar2).b;
                                int i23 = aVar4.b + 1;
                                int i24 = aVar6.b;
                                if (i23 < i24) {
                                    throw new IllegalArgumentException(a0.b(new StringBuilder("Invalid number of arguments available for '"), aVar6.a, "' function"));
                                }
                                double[] dArr = new double[i24];
                                for (int i25 = i24 - 1; i25 >= 0; i25--) {
                                    dArr[i25] = aVar4.a();
                                }
                                aVar4.b(aVar6.a(dArr));
                            }
                            i10 = 1;
                        }
                        i19 += i10;
                    }
                    i10 = 1;
                    i19 += i10;
                }
                if (aVar4.b + 1 > 1) {
                    throw new IllegalArgumentException("Invalid number of items on the output queue. Might be caused by an invalid number of arguments for a function.");
                }
                double dA = aVar4.a();
                fh.b.b(str7, "netQresult: " + dA);
                return dA;
            }
            char c10 = charArray[i17];
            while (Character.isWhitespace(c10)) {
                i17++;
                c10 = charArray[i17];
            }
            String str13 = str4;
            String str14 = str5;
            String str15 = str3;
            String str16 = str2;
            if (Character.isDigit(c10) || c10 == '.') {
                if (aVar3 != null) {
                    int i26 = ((sy1.g) aVar3).a;
                    if (i26 == 1) {
                        StringBuilder sb2 = new StringBuilder("Unable to parse char '");
                        sb2.append(c10);
                        sb2.append("' (Code:");
                        sb2.append((int) c10);
                        sb2.append(") at [");
                        throw new IllegalArgumentException(com.alibaba.fastjson.serializer.b.c(i17, "]", sb2));
                    }
                    if (i26 != 2 && i26 != 4 && i26 != 3 && i26 != 7) {
                        fVar = new sy1.f(ry1.b.a('*', 2));
                        i12 = i17;
                    }
                    dVar = fVar;
                }
                length = i17 + 1;
                if (length2 <= length) {
                    dVar = new sy1.d(Double.parseDouble(String.valueOf(c10)));
                    i12 = length;
                    fVar = dVar;
                } else {
                    int i27 = 1;
                    while (true) {
                        i11 = i17 + i27;
                        if (!(length2 <= i11)) {
                            char c11 = charArray[i11];
                            char c12 = charArray[i11 - 1];
                            boolean z10 = c12 == 'e' || c12 == 'E';
                            if (Character.isDigit(c11) || c11 == '.' || c11 == 'e' || c11 == 'E' || (z10 && (c11 == '-' || c11 == '+'))) {
                                i27++;
                                length++;
                            }
                        }
                    }
                    char c13 = charArray[i11 - 1];
                    if (c13 == 'e' || c13 == 'E') {
                        i27--;
                        length--;
                    }
                    sy1.a dVar3 = new sy1.d(Double.parseDouble(String.valueOf(charArray, i17, i27)));
                    i12 = length;
                    fVar = dVar3;
                    dVar = fVar;
                }
            } else {
                if (c10 == ',') {
                    i17++;
                    fVar = new sy1.a(7);
                } else if (c10 == '(' || c10 == '{' || c10 == '[') {
                    if (aVar3 == null || (i13 = ((sy1.g) aVar3).a) == 2 || i13 == 4 || i13 == 3 || i13 == 7) {
                        fVar = new sy1.e(4);
                        i17++;
                    } else {
                        fVar = new sy1.f(ry1.b.a('*', 2));
                    }
                } else if (c10 == ')' || c10 == '}' || c10 == ']') {
                    fVar = new sy1.b(5);
                    i17++;
                } else if (ry1.a.b(c10)) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(c10);
                    int i28 = 1;
                    while (true) {
                        int i29 = i17 + i28;
                        if (length2 > i29 && ry1.a.b(charArray[i29])) {
                            i28++;
                            sb3.append(charArray[i29]);
                        }
                    }
                    while (true) {
                        if (sb3.length() > 0) {
                            String string3 = sb3.toString();
                            aVarA = map2 != null ? (ry1.a) map2.get(string3) : null;
                            if (aVarA == null && string3.length() == 1) {
                                aVarA = ry1.b.a(string3.charAt(0), (aVar3 == null || (i15 = ((sy1.g) aVar3).a) == 4 || i15 == 7 || (i15 == 2 && ((i16 = (aVar = ((sy1.f) aVar3).b).a) == 2 || (i16 == 1 && !aVar.b)))) ? 1 : 2);
                            }
                            if (aVarA == null) {
                                sb3.setLength(sb3.length() - 1);
                            }
                        } else {
                            aVarA = null;
                        }
                    }
                    length = sb3.length() + i17;
                    dVar = new sy1.f(aVarA);
                    i12 = length;
                    fVar = dVar;
                } else {
                    if (!Character.isLetter((int) c10) && c10 != '_') {
                        StringBuilder sb4 = new StringBuilder("Unable to parse char '");
                        sb4.append(c10);
                        sb4.append("' (Code:");
                        sb4.append((int) c10);
                        sb4.append(") at [");
                        throw new IllegalArgumentException(com.alibaba.fastjson.serializer.b.c(i17, "]", sb4));
                    }
                    if (aVar3 == null || (i14 = ((sy1.g) aVar3).a) == 2 || i14 == 4 || i14 == 3 || i14 == 7) {
                        int i30 = length2 <= i17 ? i17 + 1 : i17;
                        int i31 = i17;
                        fVar = null;
                        int i32 = 1;
                        int i33 = 1;
                        while (length2 > i31) {
                            char c14 = charArray[i31];
                            if (Character.isLetter((int) c14) || Character.isDigit((int) c14) || c14 == '_' || c14 == '.') {
                                String str17 = new String(charArray, i17, i33);
                                if (hashSet == null || !hashSet.contains(str17)) {
                                    qy1.a aVarA2 = map != null ? (qy1.a) map.get(str17) : null;
                                    if (aVarA2 == null) {
                                        aVarA2 = qy1.b.a(str17);
                                    }
                                    if (aVarA2 != null) {
                                        fVar = new sy1.c(aVarA2);
                                    }
                                    i33++;
                                    i31 = (i17 + i33) - 1;
                                } else {
                                    fVar = new sy1.h(str17);
                                }
                                i32 = i33;
                                i33++;
                                i31 = (i17 + i33) - 1;
                            } else {
                                if (fVar != null) {
                                    throw new UnknownFunctionOrVariableException(new String(charArray), i30, i33);
                                }
                                i12 = i30 + i32;
                            }
                        }
                        if (fVar != null) {
                            throw new UnknownFunctionOrVariableException(new String(charArray), i30, i33);
                        }
                        i12 = i30 + i32;
                    } else {
                        fVar = new sy1.f(ry1.b.a('*', 2));
                    }
                    dVar = fVar;
                }
                i12 = i17;
                dVar = fVar;
            }
            switch (((sy1.g) fVar).a) {
                case 1:
                case 6:
                    arrayList.add(fVar);
                    str = str7;
                    aVar3 = dVar;
                    i17 = i12;
                    str4 = str13;
                    str5 = str14;
                    str3 = str15;
                    str2 = str16;
                    break;
                case 2:
                    while (!stack.empty() && ((sy1.g) stack.peek()).a == 2) {
                        sy1.f fVar2 = (sy1.f) stack.peek();
                        ry1.a aVar7 = ((sy1.f) fVar).b;
                        if (aVar7.a != 1 || fVar2.b.a != 2) {
                            boolean z11 = aVar7.b;
                            int i34 = aVar7.d;
                            if ((z11 && i34 <= fVar2.b.d) || i34 < fVar2.b.d) {
                                arrayList.add(stack.pop());
                            }
                        }
                        stack.push(fVar);
                        str = str7;
                        aVar3 = dVar;
                        i17 = i12;
                        str4 = str13;
                        str5 = str14;
                        str3 = str15;
                        str2 = str16;
                    }
                    stack.push(fVar);
                    str = str7;
                    aVar3 = dVar;
                    i17 = i12;
                    str4 = str13;
                    str5 = str14;
                    str3 = str15;
                    str2 = str16;
                    break;
                case 3:
                    stack.add(fVar);
                    str = str7;
                    aVar3 = dVar;
                    i17 = i12;
                    str4 = str13;
                    str5 = str14;
                    str3 = str15;
                    str2 = str16;
                    break;
                case 4:
                    stack.push(fVar);
                    str = str7;
                    aVar3 = dVar;
                    i17 = i12;
                    str4 = str13;
                    str5 = str14;
                    str3 = str15;
                    str2 = str16;
                    break;
                case 5:
                    while (((sy1.g) stack.peek()).a != 4) {
                        arrayList.add(stack.pop());
                    }
                    stack.pop();
                    if (!stack.isEmpty() && ((sy1.g) stack.peek()).a == 3) {
                        arrayList.add(stack.pop());
                    }
                    str = str7;
                    aVar3 = dVar;
                    i17 = i12;
                    str4 = str13;
                    str5 = str14;
                    str3 = str15;
                    str2 = str16;
                    break;
                case 7:
                    while (!stack.empty() && ((sy1.g) stack.peek()).a != 4) {
                        arrayList.add(stack.pop());
                    }
                    if (stack.empty() || ((sy1.g) stack.peek()).a != 4) {
                        throw new IllegalArgumentException("Misplaced function separator ',' or mismatched parentheses");
                    }
                    str = str7;
                    aVar3 = dVar;
                    i17 = i12;
                    str4 = str13;
                    str5 = str14;
                    str3 = str15;
                    str2 = str16;
                    break;
                    break;
                default:
                    throw new IllegalArgumentException("Unknown Token type encountered. This should not happen");
            }
        }
    }
}
