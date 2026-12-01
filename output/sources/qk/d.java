package qk;

import aa0.z0;
import android.text.TextUtils;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public String f66562a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public String f66563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public String f66564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f66565d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public String f66566e;

    public d(@Nullable String str, int i12, @Nullable String str2) {
        this.f66564c = str;
        this.f66565d = i12;
        this.f66566e = str2;
    }

    public final boolean a() {
        return !TextUtils.isEmpty(this.f66564c) && this.f66565d > 0 && !TextUtils.isEmpty(this.f66566e) && i.a(this.f66564c, com.aliexpress.service.utils.a.k(com.aidc.immortal.a.f8351a));
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ResourcePatch(appVersion=");
        sb2.append(this.f66564c);
        sb2.append(", patchVersion=");
        sb2.append(this.f66565d);
        sb2.append(", url=");
        sb2.append(this.f66566e);
        sb2.append(", id=");
        sb2.append(this.f66562a);
        sb2.append(", filePath=");
        return z0.b(sb2, this.f66563b, ')');
    }
}
