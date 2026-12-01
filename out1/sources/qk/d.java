package qk;

import aa0.z0;
import android.text.TextUtils;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public String f15531a = CodeInputView.EMPTY_TEXT;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public String f15532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public String f15533c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f15534d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public String f15535e;

    public d(@Nullable String str, int i10, @Nullable String str2) {
        this.f15533c = str;
        this.f15534d = i10;
        this.f15535e = str2;
    }

    public final boolean a() {
        return !TextUtils.isEmpty(this.f15533c) && this.f15534d > 0 && !TextUtils.isEmpty(this.f15535e) && i.a(this.f15533c, com.aliexpress.service.utils.a.k(com.aidc.immortal.a.f6247a));
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ResourcePatch(appVersion=");
        sb2.append(this.f15533c);
        sb2.append(", patchVersion=");
        sb2.append(this.f15534d);
        sb2.append(", url=");
        sb2.append(this.f15535e);
        sb2.append(", id=");
        sb2.append(this.f15531a);
        sb2.append(", filePath=");
        return z0.b(sb2, this.f15532b, ')');
    }
}
