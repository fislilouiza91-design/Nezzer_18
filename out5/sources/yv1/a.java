package yv1;

import java.util.Collection;
import java.util.LinkedHashSet;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.u;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a extends iw1.k {
    public final /* synthetic */ u a;
    public final /* synthetic */ LinkedHashSet b;
    public final /* synthetic */ boolean c;

    /* JADX INFO: renamed from: yv1.a$a, reason: collision with other inner class name */
    public class C0165a implements kv1.l<CallableMemberDescriptor, kotlin.l> {
        public C0165a() {
        }

        @Override // kv1.l
        public final kotlin.l invoke(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
            CallableMemberDescriptor callableMemberDescriptor2 = callableMemberDescriptor;
            if (callableMemberDescriptor2 == null) {
                throw new IllegalArgumentException("Argument for @NotNull parameter 'descriptor' of kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1$1.invoke must not be null");
            }
            a.this.a.b(callableMemberDescriptor2);
            return kotlin.l.a;
        }
    }

    public a(u uVar, LinkedHashSet linkedHashSet, boolean z) {
        this.a = uVar;
        this.b = linkedHashSet;
        this.c = z;
    }

    public static /* synthetic */ void d(int i) {
        Object[] objArr = new Object[3];
        if (i == 1) {
            objArr[0] = "fromSuper";
        } else if (i == 2) {
            objArr[0] = "fromCurrent";
        } else if (i == 3) {
            objArr[0] = "member";
        } else if (i != 4) {
            objArr[0] = "fakeOverride";
        } else {
            objArr[0] = "overridden";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1";
        if (i == 1 || i == 2) {
            objArr[2] = "conflict";
        } else if (i == 3 || i == 4) {
            objArr[2] = "setOverriddenDescriptors";
        } else {
            objArr[2] = "addFakeOverride";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // iw1.k
    public final void a(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
        if (callableMemberDescriptor == null) {
            d(0);
            throw null;
        }
        OverridingUtil.r(callableMemberDescriptor, new C0165a());
        this.b.add(callableMemberDescriptor);
    }

    @Override // iw1.k
    public final void b(@NotNull CallableMemberDescriptor callableMemberDescriptor, @NotNull CallableMemberDescriptor callableMemberDescriptor2) {
        if (callableMemberDescriptor2 != null) {
            return;
        }
        d(2);
        throw null;
    }

    @Override // iw1.k
    public final void c(@NotNull CallableMemberDescriptor callableMemberDescriptor, @NotNull Collection<? extends CallableMemberDescriptor> collection) {
        if (callableMemberDescriptor == null) {
            d(3);
            throw null;
        }
        if (!this.c || callableMemberDescriptor.getKind() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
            callableMemberDescriptor.v0(collection);
        }
    }
}
