package n2;

import android.database.Cursor;
import android.os.Build;
import android.taobao.windvane.extra.uc.i;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.facebook.m;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class a {
    public static int a(@NonNull Cursor cursor, @NonNull String str) {
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex >= 0) {
            return columnIndex;
        }
        int columnIndex2 = cursor.getColumnIndex("`" + str + "`");
        if (columnIndex2 >= 0) {
            return columnIndex2;
        }
        if (Build.VERSION.SDK_INT > 25 || str.length() == 0) {
            return -1;
        }
        String[] columnNames = cursor.getColumnNames();
        String strConcat = ".".concat(str);
        String strB = i.b(".", str, "`");
        for (int i10 = 0; i10 < columnNames.length; i10++) {
            String str2 = columnNames[i10];
            if (str2.length() >= str.length() + 2 && (str2.endsWith(strConcat) || (str2.charAt(0) == '`' && str2.endsWith(strB)))) {
                return i10;
            }
        }
        return -1;
    }

    public static int b(@NonNull Cursor cursor, @NonNull String str) {
        String string;
        int iA = a(cursor, str);
        if (iA >= 0) {
            return iA;
        }
        try {
            string = Arrays.toString(cursor.getColumnNames());
        } catch (Exception unused) {
            string = CodeInputView.EMPTY_TEXT;
        }
        throw new IllegalArgumentException(m.c("column '", str, "' does not exist. Available columns: ", string));
    }
}
