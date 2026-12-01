package com.ahe.android.hybridengine.animation;

import androidx.annotation.NonNull;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class FunctionParser<K, V> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b<K, V> f4915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f4916b;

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
        public String f4917a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Token f4918b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f4919c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f4920d;

        public static void a(a aVar) {
            String str;
            char c10;
            boolean zBooleanValue;
            boolean zBooleanValue2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-547333797")) {
                ((Boolean) iSurgeon.surgeon$dispatch("-547333797", new Object[]{aVar})).getClass();
                return;
            }
            int i10 = aVar.f4920d;
            while (true) {
                int i11 = aVar.f4920d;
                str = aVar.f4917a;
                if (i11 < str.length()) {
                    char cCharAt = str.charAt(aVar.f4920d);
                    if (cCharAt != ' ') {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-1172322075")) {
                            c10 = 0;
                            zBooleanValue2 = ((Boolean) iSurgeon2.surgeon$dispatch("-1172322075", new Object[]{aVar, Character.valueOf(cCharAt)})).booleanValue();
                        } else {
                            c10 = 0;
                            zBooleanValue2 = ('0' <= cCharAt && cCharAt <= '9') || ('a' <= cCharAt && cCharAt <= 'z') || ('A' <= cCharAt && cCharAt <= 'Z');
                        }
                        if (!zBooleanValue2 && cCharAt != '.' && cCharAt != '%' && cCharAt != '-' && cCharAt != '+') {
                            int i12 = aVar.f4920d;
                            if (i10 != i12) {
                                break;
                            }
                            aVar.f4920d = i12 + 1;
                            break;
                        }
                        aVar.f4920d++;
                    } else {
                        int i13 = aVar.f4920d;
                        aVar.f4920d = i13 + 1;
                        if (i10 == i13) {
                            i10++;
                        }
                    }
                }
                c10 = 0;
                break;
            }
            int i14 = aVar.f4920d;
            if (i10 == i14) {
                aVar.f4918b = null;
                aVar.f4919c = null;
                return;
            }
            String strSubstring = str.substring(i10, i14);
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1795717985")) {
                Object[] objArr = new Object[2];
                objArr[c10] = aVar;
                objArr[1] = strSubstring;
                iSurgeon3.surgeon$dispatch("1795717985", objArr);
                return;
            }
            if ("(".equals(strSubstring)) {
                aVar.f4918b = Token.LEFT_PARENT;
                aVar.f4919c = "(";
                return;
            }
            if (")".equals(strSubstring)) {
                aVar.f4918b = Token.RIGHT_PARENT;
                aVar.f4919c = ")";
                return;
            }
            if (",".equals(strSubstring)) {
                aVar.f4918b = Token.COMMA;
                aVar.f4919c = ",";
                return;
            }
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (!InstrumentAPI.support(iSurgeon4, "-1100100298")) {
                int i15 = 0;
                while (true) {
                    if (i15 >= strSubstring.length()) {
                        zBooleanValue = true;
                        break;
                    }
                    char cCharAt2 = strSubstring.charAt(i15);
                    if (('a' > cCharAt2 || cCharAt2 > 'z') && (('A' > cCharAt2 || cCharAt2 > 'Z') && cCharAt2 != '-' && (i15 == 0 || '0' > cCharAt2 || cCharAt2 > '9'))) {
                        zBooleanValue = false;
                        break;
                    }
                    i15++;
                }
            } else {
                Object[] objArr2 = new Object[2];
                objArr2[c10] = aVar;
                objArr2[1] = strSubstring;
                zBooleanValue = ((Boolean) iSurgeon4.surgeon$dispatch("-1100100298", objArr2)).booleanValue();
            }
            if (zBooleanValue) {
                aVar.f4918b = Token.FUNC_NAME;
                aVar.f4919c = strSubstring;
            } else {
                aVar.f4918b = Token.PARAM_VALUE;
                aVar.f4919c = strSubstring;
            }
        }

        public static Token b(a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1009531979") ? (Token) iSurgeon.surgeon$dispatch("-1009531979", new Object[]{aVar}) : aVar.f4918b;
        }

        public static String c(a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1893850316") ? (String) iSurgeon.surgeon$dispatch("-1893850316", new Object[]{aVar}) : aVar.f4919c;
        }
    }

    public interface b<K, V> {
        Map a(String str, LinkedList linkedList);
    }

    public FunctionParser(@NonNull String str, @NonNull b<K, V> bVar) {
        a aVar = new a();
        aVar.f4920d = 0;
        aVar.f4917a = str;
        this.f4916b = aVar;
        this.f4915a = bVar;
    }

    public final String a(Token token) {
        a aVar = this.f4916b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "488131838")) {
            return (String) iSurgeon.surgeon$dispatch("488131838", new Object[]{this, token});
        }
        try {
            if (token != a.b(aVar)) {
                return CodeInputView.EMPTY_TEXT;
            }
            String strC = a.c(aVar);
            a.a(aVar);
            return strC;
        } catch (Exception unused) {
            return CodeInputView.EMPTY_TEXT;
        }
    }

    public final LinkedHashMap<K, V> b() {
        Map<? extends K, ? extends V> mapA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1022736700")) {
            return (LinkedHashMap) iSurgeon.surgeon$dispatch("-1022736700", new Object[]{this});
        }
        a aVar = this.f4916b;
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
                mapA = this.f4915a.a(strA, linkedList);
            }
            linkedHashMap.putAll(mapA);
        } while (a.b(aVar) == Token.FUNC_NAME);
        return linkedHashMap;
    }
}
