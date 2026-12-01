package gw1;

import java.util.Arrays;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c extends a {

    @JvmField
    @NotNull
    public static final c g;

    @JvmField
    @NotNull
    public static final c h;
    public final boolean f;

    static {
        c cVar = new c(new int[]{2, 1, 0}, false);
        g = cVar;
        int i = cVar.c;
        int i2 = cVar.b;
        h = (i2 == 1 && i == 9) ? new c(new int[]{2, 0, 0}, false) : new c(new int[]{i2, i + 1, 0}, false);
        new c(new int[0], false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull int[] versionArray, boolean z) {
        super(Arrays.copyOf(versionArray, versionArray.length));
        kotlin.jvm.internal.i.f(versionArray, "versionArray");
        this.f = z;
    }

    public final boolean b(@NotNull c metadataVersionFromLanguageVersion) {
        kotlin.jvm.internal.i.f(metadataVersionFromLanguageVersion, "metadataVersionFromLanguageVersion");
        c cVar = this.f ? g : h;
        cVar.getClass();
        int i = metadataVersionFromLanguageVersion.b;
        int i2 = cVar.b;
        if (i2 > i || (i2 >= i && cVar.c > metadataVersionFromLanguageVersion.c)) {
            metadataVersionFromLanguageVersion = cVar;
        }
        boolean z = false;
        int i3 = this.c;
        int i4 = this.b;
        if ((i4 == 1 && i3 == 0) || i4 == 0) {
            return false;
        }
        int i5 = metadataVersionFromLanguageVersion.b;
        if (i4 > i5 || (i4 >= i5 && i3 > metadataVersionFromLanguageVersion.c)) {
            z = true;
        }
        return !z;
    }
}
