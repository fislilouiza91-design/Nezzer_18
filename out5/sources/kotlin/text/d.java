package kotlin.text;

import java.nio.charset.Charset;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d {

    @NotNull
    public static final d a = new d();

    @JvmField
    @NotNull
    public static final Charset b;

    @JvmField
    @NotNull
    public static final Charset c;

    @Nullable
    public static volatile Charset d;

    @Nullable
    public static volatile Charset e;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        kotlin.jvm.internal.i.e(charsetForName, "forName(...)");
        b = charsetForName;
        kotlin.jvm.internal.i.e(Charset.forName("UTF-16"), "forName(...)");
        kotlin.jvm.internal.i.e(Charset.forName("UTF-16BE"), "forName(...)");
        kotlin.jvm.internal.i.e(Charset.forName("UTF-16LE"), "forName(...)");
        Charset charsetForName2 = Charset.forName("US-ASCII");
        kotlin.jvm.internal.i.e(charsetForName2, "forName(...)");
        c = charsetForName2;
        kotlin.jvm.internal.i.e(Charset.forName("ISO-8859-1"), "forName(...)");
    }
}
