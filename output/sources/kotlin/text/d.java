package kotlin.text;

import java.nio.charset.Charset;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final d f59760a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @JvmField
    @NotNull
    public static final Charset f59761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @JvmField
    @NotNull
    public static final Charset f59762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public static volatile Charset f59763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public static volatile Charset f59764e;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        kotlin.jvm.internal.i.e(charsetForName, "forName(...)");
        f59761b = charsetForName;
        kotlin.jvm.internal.i.e(Charset.forName("UTF-16"), "forName(...)");
        kotlin.jvm.internal.i.e(Charset.forName("UTF-16BE"), "forName(...)");
        kotlin.jvm.internal.i.e(Charset.forName("UTF-16LE"), "forName(...)");
        Charset charsetForName2 = Charset.forName("US-ASCII");
        kotlin.jvm.internal.i.e(charsetForName2, "forName(...)");
        f59762c = charsetForName2;
        kotlin.jvm.internal.i.e(Charset.forName("ISO-8859-1"), "forName(...)");
    }
}
