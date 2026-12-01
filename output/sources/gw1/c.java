package gw1;

import java.util.Arrays;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @JvmField
    @NotNull
    public static final c f54055g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @JvmField
    @NotNull
    public static final c f54056h;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f54057f;

    static {
        c cVar = new c(new int[]{2, 1, 0}, false);
        f54055g = cVar;
        int i12 = cVar.f54023c;
        int i13 = cVar.f54022b;
        f54056h = (i13 == 1 && i12 == 9) ? new c(new int[]{2, 0, 0}, false) : new c(new int[]{i13, i12 + 1, 0}, false);
        new c(new int[0], false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull int[] versionArray, boolean z12) {
        super(Arrays.copyOf(versionArray, versionArray.length));
        kotlin.jvm.internal.i.f(versionArray, "versionArray");
        this.f54057f = z12;
    }

    public final boolean b(@NotNull c metadataVersionFromLanguageVersion) {
        kotlin.jvm.internal.i.f(metadataVersionFromLanguageVersion, "metadataVersionFromLanguageVersion");
        c cVar = this.f54057f ? f54055g : f54056h;
        cVar.getClass();
        int i12 = metadataVersionFromLanguageVersion.f54022b;
        int i13 = cVar.f54022b;
        if (i13 > i12 || (i13 >= i12 && cVar.f54023c > metadataVersionFromLanguageVersion.f54023c)) {
            metadataVersionFromLanguageVersion = cVar;
        }
        boolean z12 = false;
        int i14 = this.f54023c;
        int i15 = this.f54022b;
        if ((i15 == 1 && i14 == 0) || i15 == 0) {
            return false;
        }
        int i16 = metadataVersionFromLanguageVersion.f54022b;
        if (i15 > i16 || (i15 >= i16 && i14 > metadataVersionFromLanguageVersion.f54023c)) {
            z12 = true;
        }
        return !z12;
    }
}
