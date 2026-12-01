package cj;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.one.android.sdk.OneMain;
import com.ta.audid.upload.UtdidKeyFile;
import com.ta.audid.utils.FileUtils;
import com.ta.audid.utils.UtdidLogger;
import com.ta.utdid2.device.UTUtdid;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    public static String a(Object obj, String str) {
        StringBuilder sb2 = new StringBuilder();
        if (obj instanceof Class) {
            sb2.append(((Class) obj).getCanonicalName());
        } else {
            sb2.append(obj.getClass().getCanonicalName());
        }
        if (str != null) {
            sb2.append(str);
        }
        return sb2.toString();
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    public static Object b(int i10, Object obj) {
        Object[] objArr = {0, 2, Integer.valueOf(i10), obj};
        Class cls = Integer.TYPE;
        try {
            Method declaredMethod = OneMain.class.getDeclaredMethod("play", cls, cls, cls, Object.class);
            declaredMethod.setAccessible(true);
            return declaredMethod.invoke(null, objArr);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String c() {
        String ecdidUtdidPath = UtdidKeyFile.getEcdidUtdidPath();
        UtdidLogger.sd(CodeInputView.EMPTY_TEXT, new Object[]{"readEcdidUtdidFile path", ecdidUtdidPath});
        String file = FileUtils.readFile(ecdidUtdidPath);
        UtdidLogger.d(CodeInputView.EMPTY_TEXT, new Object[]{"readEcdidUtdidFile", file});
        if (UTUtdid.isValidUtdid(file)) {
            return file;
        }
        d(0);
        d(1);
        String ecdidUtdidPath2 = UtdidKeyFile.getEcdidUtdidPath();
        UtdidLogger.sd(CodeInputView.EMPTY_TEXT, new Object[]{"readEcdidUtdidFile path", ecdidUtdidPath2});
        String file2 = FileUtils.readFile(ecdidUtdidPath2);
        UtdidLogger.d(CodeInputView.EMPTY_TEXT, new Object[]{"readEcdidUtdidFile", file2});
        return file2;
    }

    public static void d(int i10) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            if (i10 == 0) {
            } else {
                if (i10 != 1) {
                    if (i10 == 2) {
                    }
                    UtdidLogger.d(CodeInputView.EMPTY_TEXT, new Object[]{"sendMessage", Integer.valueOf(i10), "cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)});
                }
            }
        } catch (Throwable th2) {
            UtdidLogger.se(CodeInputView.EMPTY_TEXT, th2, new Object[0]);
        }
        UtdidLogger.d(CodeInputView.EMPTY_TEXT, new Object[]{"sendMessage", Integer.valueOf(i10), "cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)});
    }

    public static void e(String str) {
        String ecdidUtdidPath = UtdidKeyFile.getEcdidUtdidPath();
        UtdidLogger.d(CodeInputView.EMPTY_TEXT, new Object[]{"writeEcdidUtdidFile", str});
        UtdidLogger.sd(CodeInputView.EMPTY_TEXT, new Object[]{"writeEcdidUtdidFile path", ecdidUtdidPath});
        FileUtils.saveFile(ecdidUtdidPath, str);
        d(0);
        d(2);
    }
}
