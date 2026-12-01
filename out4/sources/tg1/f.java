package tg1;

import android.text.TextUtils;
import androidx.annotation.RestrictTo;
import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import com.facebook.p;
import java.io.File;
import java.nio.charset.Charset;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class f {

    @NotNull
    public static final f a = new f();

    @JvmStatic
    @Nullable
    public static final File a() {
        if (dh1.a.b(f.class)) {
            return null;
        }
        try {
            File file = new File(p.a().getFilesDir(), "facebook_ml/");
            if (file.exists() || file.mkdirs()) {
                return file;
            }
            return null;
        } catch (Throwable th) {
            dh1.a.a(f.class, th);
            return null;
        }
    }

    @NotNull
    public final String b(@NotNull String str) {
        if (dh1.a.b(this)) {
            return null;
        }
        try {
            i.f(str, "str");
            int length = str.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = i.h(str.charAt(!z ? i : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    }
                    length--;
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            Object[] array = new Regex("\\s+").split(str.subSequence(i, length + 1).toString(), 0).toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            String strJoin = TextUtils.join(" ", (String[]) array);
            i.e(strJoin, "join(\" \", strArray)");
            return strJoin;
        } catch (Throwable th) {
            dh1.a.a(this, th);
            return null;
        }
    }

    @NotNull
    public final int[] c(@NotNull String str) {
        if (dh1.a.b(this)) {
            return null;
        }
        try {
            i.f(str, "texts");
            int[] iArr = new int[128];
            String strB = b(str);
            Charset charsetForName = Charset.forName("UTF-8");
            i.e(charsetForName, "forName(\"UTF-8\")");
            if (strB == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            byte[] bytes = strB.getBytes(charsetForName);
            i.e(bytes, "(this as java.lang.String).getBytes(charset)");
            int i = 0;
            while (true) {
                int i2 = i + 1;
                if (i < bytes.length) {
                    iArr[i] = bytes[i] & Draft_75.END_OF_FRAME;
                } else {
                    iArr[i] = 0;
                }
                if (i2 >= 128) {
                    return iArr;
                }
                i = i2;
            }
        } catch (Throwable th) {
            dh1.a.a(this, th);
            return null;
        }
    }
}
