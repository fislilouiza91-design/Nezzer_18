package androidx.p002lifecycle;

import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/lifecycle/DefaultLifecycleObserverAdapter;", "Landroidx/lifecycle/v;", "lifecycle-common"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DefaultLifecycleObserverAdapter implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final i f2809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final v f2810b;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2811a;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lifecycle.Event.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Lifecycle.Event.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Lifecycle.Event.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f2811a = iArr;
        }
    }

    public DefaultLifecycleObserverAdapter(@NotNull i iVar, @Nullable v vVar) {
        i.f(iVar, "defaultLifecycleObserver");
        this.f2809a = iVar;
        this.f2810b = vVar;
    }

    @Override // androidx.p002lifecycle.v
    public final void r(@NotNull x xVar, @NotNull Lifecycle.Event event) {
        int i10 = a.f2811a[event.ordinal()];
        i iVar = this.f2809a;
        switch (i10) {
            case 1:
                iVar.onCreate(xVar);
                break;
            case 2:
                iVar.onStart(xVar);
                break;
            case 3:
                iVar.onResume(xVar);
                break;
            case 4:
                iVar.onPause(xVar);
                break;
            case 5:
                iVar.onStop(xVar);
                break;
            case 6:
                iVar.onDestroy(xVar);
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        v vVar = this.f2810b;
        if (vVar != null) {
            vVar.r(xVar, event);
        }
    }
}
