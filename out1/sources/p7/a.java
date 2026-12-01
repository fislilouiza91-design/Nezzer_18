package p7;

import android.view.View;
import com.taobao.android.abilitykit.AKAbilityRuntimeContext;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public b f15287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public WeakReference<View> f15288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public AKAbilityRuntimeContext f15289c;

    public a(@Nullable b bVar) {
        this.f15287a = bVar;
    }

    @NotNull
    public final d a() {
        b bVar = this.f15287a;
        if (bVar != null) {
            return bVar;
        }
        i.m();
        throw null;
    }
}
