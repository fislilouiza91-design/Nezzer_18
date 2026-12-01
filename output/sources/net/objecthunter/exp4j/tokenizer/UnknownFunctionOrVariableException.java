package net.objecthunter.exp4j.tokenizer;

import aq0.a0;
import com.aliexpress.framework.pojo.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UnknownFunctionOrVariableException extends IllegalArgumentException {
    private static final long serialVersionUID = 1;
    private final String expression;
    private final String message;
    private final int position;
    private final String token;

    public UnknownFunctionOrVariableException(String str, int i12, int i13) {
        this.expression = str;
        String str2 = token(str, i12, i13);
        this.token = str2;
        this.position = i12;
        this.message = a0.b(b.d(i12, "Unknown function or variable '", str2, "' at pos ", " in expression '"), str, "'");
    }

    private static String token(String str, int i12, int i13) {
        int length = str.length();
        int i14 = (i13 + i12) - 1;
        if (length >= i14) {
            length = i14;
        }
        return str.substring(i12, length);
    }

    public String getExpression() {
        return this.expression;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    public int getPosition() {
        return this.position;
    }

    public String getToken() {
        return this.token;
    }
}
