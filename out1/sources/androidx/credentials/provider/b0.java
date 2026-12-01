package androidx.credentials.provider;

import java.util.List;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<i0> f2174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final List<n> f2175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final List<t> f2176c;

    public b0() {
        EmptyList emptyList = EmptyList.INSTANCE;
        kotlin.jvm.internal.i.f(emptyList, "credentialEntries");
        kotlin.jvm.internal.i.f(emptyList, "actions");
        kotlin.jvm.internal.i.f(emptyList, "authenticationActions");
        this.f2174a = emptyList;
        this.f2175b = emptyList;
        this.f2176c = emptyList;
    }
}
