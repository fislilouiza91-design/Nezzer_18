package androidx.p002lifecycle;

import androidx.p002lifecycle.v0;
import kotlin.e;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.i;
import kotlin.reflect.d;
import kv1.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class x0<VM extends v0> implements e<VM> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final d<VM> f2966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final a<e1> f2967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final a<z0.b> f2968c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final a<i2.a> f2969d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public VM f2970e;

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public x0(@NotNull d<VM> dVar, @NotNull a<? extends e1> aVar, @NotNull a<? extends z0.b> aVar2) {
        i.f(dVar, "viewModelClass");
        ViewModelLazy$1 viewModelLazy$1 = new a<i2.a.C0134a>() { // from class: androidx.lifecycle.ViewModelLazy$1
            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final i2.a.C0134a m88invoke() {
                return i2.a.C0134a.f13862b;
            }
        };
        i.f(viewModelLazy$1, "extrasProducer");
        this.f2966a = dVar;
        this.f2967b = aVar;
        this.f2968c = aVar2;
        this.f2969d = viewModelLazy$1;
    }

    public final Object getValue() {
        VM vm = this.f2970e;
        if (vm != null) {
            return vm;
        }
        VM vm2 = (VM) new z0((e1) this.f2967b.invoke(), (z0.b) this.f2968c.invoke(), (i2.a) this.f2969d.invoke()).a(jv1.a.b(this.f2966a));
        this.f2970e = vm2;
        return vm2;
    }

    public final boolean isInitialized() {
        return this.f2970e != null;
    }
}
