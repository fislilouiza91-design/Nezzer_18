package com.ahe.android.hybridengine.animation;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class FunctionParser<K, V> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b<K, V> f7018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f7019b;

    public enum Token {
        FUNC_NAME,
        PARAM_VALUE,
        LEFT_PARENT,
        RIGHT_PARENT,
        COMMA
    }

    public static class WXInterpretationException extends RuntimeException {
        private WXInterpretationException(String str) {
            super(str);
        }
    }

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f7020a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Token f7021b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f7022c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f7023d;

        public static void a(a aVar) {
            String str;
            char c12;
            boolean zBooleanValue;
            boolean zBooleanValue2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-547333797")) {
                ((Boolean) iSurgeon.surgeon$dispatch("-547333797", new Object[]{aVar})).getClass();
                return;
            }
            int i12 = aVar.f7023d;
            while (true) {
                int i13 = aVar.f7023d;
                str = aVar.f7020a;
                if (i13 < str.length()) {
                    char cCharAt = str.charAt(aVar.f7023d);
                    if (cCharAt != ' ') {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-1172322075")) {
                            c12 = 0;
                            zBooleanValue2 = ((Boolean) iSurgeon2.surgeon$dispatch("-1172322075", new Object[]{aVar, Character.valueOf(cCharAt)})).booleanValue();
                        } else {
                            c12 = 0;
                            zBooleanValue2 = ('0' <= cCharAt && cCharAt <= '9') || ('a' <= cCharAt && cCharAt <= 'z') || ('A' <= cCharAt && cCharAt <= 'Z');
                        }
                        if (!zBooleanValue2 && cCharAt != '.' && cCharAt != '%' && cCharAt != '-' && cCharAt != '+') {
                            int i14 = aVar.f7023d;
                            if (i12 != i14) {
                                break;
                            }
                            aVar.f7023d = i14 + 1;
                            break;
                        }
                        aVar.f7023d++;
                    } else {
                        int i15 = aVar.f7023d;
                        aVar.f7023d = i15 + 1;
                        if (i12 == i15) {
                            i12++;
                        }
                    }
                }
                c12 = 0;
                break;
            }
            int i16 = aVar.f7023d;
            if (i12 == i16) {
                aVar.f7021b = null;
                aVar.f7022c = null;
                return;
            }
            String strSubstring = str.substring(i12, i16);
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1795717985")) {
                Object[] objArr = new Object[2];
                objArr[c12] = aVar;
                objArr[1] = strSubstring;
                iSurgeon3.surgeon$dispatch("1795717985", objArr);
                return;
            }
            if ("(".equals(strSubstring)) {
                aVar.f7021b = Token.LEFT_PARENT;
                aVar.f7022c = "(";
                return;
            }
            if (")".equals(strSubstring)) {
                aVar.f7021b = Token.RIGHT_PARENT;
                aVar.f7022c = ")";
                return;
            }
            if (",".equals(strSubstring)) {
                aVar.f7021b = Token.COMMA;
                aVar.f7022c = ",";
                return;
            }
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (!InstrumentAPI.support(iSurgeon4, "-1100100298")) {
                int i17 = 0;
                while (true) {
                    if (i17 >= strSubstring.length()) {
                        zBooleanValue = true;
                        break;
                    }
                    char cCharAt2 = strSubstring.charAt(i17);
                    if (('a' > cCharAt2 || cCharAt2 > 'z') && (('A' > cCharAt2 || cCharAt2 > 'Z') && cCharAt2 != '-' && (i17 == 0 || '0' > cCharAt2 || cCharAt2 > '9'))) {
                        zBooleanValue = false;
                        break;
                    }
                    i17++;
                }
            } else {
                Object[] objArr2 = new Object[2];
                objArr2[c12] = aVar;
                objArr2[1] = strSubstring;
                zBooleanValue = ((Boolean) iSurgeon4.surgeon$dispatch("-1100100298", objArr2)).booleanValue();
            }
            if (zBooleanValue) {
                aVar.f7021b = Token.FUNC_NAME;
                aVar.f7022c = strSubstring;
            } else {
                aVar.f7021b = Token.PARAM_VALUE;
                aVar.f7022c = strSubstring;
            }
        }

        public static Token b(a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1009531979") ? (Token) iSurgeon.surgeon$dispatch("-1009531979", new Object[]{aVar}) : aVar.f7021b;
        }

        public static String c(a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1893850316") ? (String) iSurgeon.surgeon$dispatch("-1893850316", new Object[]{aVar}) : aVar.f7022c;
        }
    }

    public interface b<K, V> {
        Map a(String str, LinkedList linkedList);
    }

    public FunctionParser(@NonNull String str, @NonNull b<K, V> bVar) {
        a aVar = new a();
        aVar.f7023d = 0;
        aVar.f7020a = str;
        this.f7019b = aVar;
        this.f7018a = bVar;
    }

    public final String a(Token token) {
        a aVar = this.f7019b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "488131838")) {
            return (String) iSurgeon.surgeon$dispatch("488131838", new Object[]{this, token});
        }
        try {
            if (token != a.b(aVar)) {
                return "";
            }
            String strC = a.c(aVar);
            a.a(aVar);
            return strC;
        } catch (Exception unused) {
            return "";
        }
    }

    public final LinkedHashMap<K, V> b() {
        Map<? extends K, ? extends V> mapA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1022736700")) {
            return (LinkedHashMap) iSurgeon.surgeon$dispatch("-1022736700", new Object[]{this});
        }
        a aVar = this.f7019b;
        a.a(aVar);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-103565736")) {
            return (LinkedHashMap) iSurgeon2.surgeon$dispatch("-103565736", new Object[]{this});
        }
        LinkedHashMap<K, V> linkedHashMap = new LinkedHashMap<>();
        do {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1688594420")) {
                mapA = (Map) iSurgeon3.surgeon$dispatch("-1688594420", new Object[]{this});
            } else {
                LinkedList linkedList = new LinkedList();
                String strA = a(Token.FUNC_NAME);
                a(Token.LEFT_PARENT);
                linkedList.add(a(Token.PARAM_VALUE));
                while (true) {
                    Token tokenB = a.b(aVar);
                    Token token = Token.COMMA;
                    if (tokenB != token) {
                        break;
                    }
                    a(token);
                    linkedList.add(a(Token.PARAM_VALUE));
                }
                a(Token.RIGHT_PARENT);
                mapA = this.f7018a.a(strA, linkedList);
            }
            linkedHashMap.putAll(mapA);
        } while (a.b(aVar) == Token.FUNC_NAME);
        return linkedHashMap;
    }
}
