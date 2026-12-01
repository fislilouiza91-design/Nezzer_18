package s4;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f67939a = {"INVALID", "OP_GET_VAR", "OP_GET_CONST", "OP_POP_VAR", "OP_COPY_VAR", "OP_CALL_METHOD", "OP_CALL_JS_METHOD", "OP_GET_BY_INDEX", "OP_GET_BY_DOT", "OP_BIN_ADD", "OP_BIN_SUB", "OP_BIN_MUL", "OP_BIN_DIV", "OP_BIN_MOD", "OP_GOTO_IF_FALSE", "OP_GOTO_IF_TRUE", "OP_IN", "OP_BOOL_LARGER", "OP_BOOL_NOT_EQUAL", "OP_BOOL_EQUAL", "OP_BOOL_LARGER_OR_EQUAL", "OP_BOOL_AND", "OP_BOOL_OR", "OP_BOOL_NOT", "OP_PUSH_TRUE", "OP_PUSH_FALSE", "OP_PUSH_INT_8", "OP_PUSH_INT_16", "OP_PUSH_INT_32", "OP_PUSH_INT_64", "OP_PUSH_DOUBLE_64", "OP_PUSH_NULL", "OP_PUSH_UNDEFINED", "OP_CREATE_JSON", "OP_CREATE_ARRAY", "OP_INSERT_VALUE", "OP_INSERT_KVPAIR", "OP_UNARY_MIN", "OP_GOTO", "OP_TYPEOF", "OP_CALL_AHE_EVENT", "OP_CALL_AHE_PARSER", "OP_GET_OPT_JUMP"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f67940b = {0, 2, 2, 0, 0, 1, 5, 0, 2, 0, 0, 0, 0, 0, 3, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 2, 4, 8, 8, 0, 0, 0, 0, 0, 0, 0, 3, 0, 1, 1, 3};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f67941c = {0, 1, 1, 0, 0, 1, 3, 0, 1, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 1, 0, 1, 1, 1};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[][] f67942d = {new int[0], new int[]{2}, new int[]{2}, new int[0], new int[0], new int[]{1}, new int[]{1, 2, 2}, new int[0], new int[]{2}, new int[0], new int[0], new int[0], new int[0], new int[0], new int[]{3}, new int[]{3}, new int[0], new int[0], new int[0], new int[0], new int[0], new int[0], new int[0], new int[0], new int[0], new int[0], new int[]{1}, new int[]{2}, new int[]{4}, new int[]{8}, new int[]{8}, new int[0], new int[0], new int[0], new int[0], new int[0], new int[0], new int[0], new int[]{3}, new int[0], new int[]{1}, new int[]{1}, new int[]{3}};

    static {
        for (int i12 = 0; i12 < 43; i12++) {
            int i13 = f67940b[i12];
            int i14 = f67941c[i12];
            int[] iArr = f67942d[i12];
            if (iArr.length != i14) {
                throw new IllegalStateException();
            }
            int i15 = 0;
            for (int i16 = 0; i16 < i14; i16++) {
                i15 += iArr[i16];
            }
            if (i15 != i13) {
                throw new IllegalStateException(androidx.appcompat.view.menu.c.a(i12, ""));
            }
        }
    }

    public static int a(int i12, byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1096877717")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1096877717", new Object[]{bArr, Integer.valueOf(i12)})).intValue();
        }
        if (i12 >= bArr.length) {
            throw new IllegalArgumentException("getOpSize pos Overflow");
        }
        int i13 = bArr[i12] & Draft_75.END_OF_FRAME;
        if (i13 < 43) {
            return i13;
        }
        throw new IllegalArgumentException(String.format("Code %02x not a op", Byte.valueOf(bArr[i12])));
    }

    public static void b(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1893384743")) {
        } else {
            String str = f67939a[i12];
        }
    }

    public static int c(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1255992304") ? ((Integer) iSurgeon.surgeon$dispatch("-1255992304", new Object[]{Integer.valueOf(i12)})).intValue() : f67940b[i12];
    }
}
