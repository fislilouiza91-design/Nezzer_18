package qw1;

import java.util.Collection;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.f1;
import kotlin.reflect.jvm.internal.impl.descriptors.n;
import kotlin.reflect.jvm.internal.impl.descriptors.q;
import kotlin.reflect.jvm.internal.impl.descriptors.t;
import kotlin.reflect.jvm.internal.impl.descriptors.t0;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.types.e0;
import kotlin.reflect.jvm.internal.impl.types.l1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv1.q0;
import tv1.z;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b extends q0 {
    @Override // tv1.q0, tv1.z
    @NotNull
    public final z D0(@NotNull CallableMemberDescriptor.Kind kind, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.i newOwner, @Nullable t tVar, @NotNull u0 u0Var, @Nullable kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull rv1.g annotations) {
        kotlin.jvm.internal.i.f(newOwner, "newOwner");
        kotlin.jvm.internal.i.f(kind, "kind");
        kotlin.jvm.internal.i.f(annotations, "annotations");
        return this;
    }

    @Override // tv1.q0
    @NotNull
    /* JADX INFO: renamed from: M0 */
    public final t0 k0(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d newOwner, @NotNull Modality modality, @NotNull n visibility, @NotNull CallableMemberDescriptor.Kind kind) {
        kotlin.jvm.internal.i.f(newOwner, "newOwner");
        kotlin.jvm.internal.i.f(visibility, "visibility");
        kotlin.jvm.internal.i.f(kind, "kind");
        return this;
    }

    @Override // tv1.z, kotlin.reflect.jvm.internal.impl.descriptors.t
    public final boolean isSuspend() {
        return false;
    }

    @Override // tv1.q0, tv1.z, kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    public final /* bridge */ /* synthetic */ CallableMemberDescriptor k0(kotlin.reflect.jvm.internal.impl.descriptors.d dVar, Modality modality, n nVar, CallableMemberDescriptor.Kind kind) {
        k0(dVar, modality, nVar, kind);
        return this;
    }

    @Override // tv1.z, kotlin.reflect.jvm.internal.impl.descriptors.a
    @Nullable
    public final <V> V m0(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.a.InterfaceC0093a<V> interfaceC0093a) {
        return null;
    }

    @Override // tv1.z, kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    public final void v0(@NotNull Collection<? extends CallableMemberDescriptor> overriddenDescriptors) {
        kotlin.jvm.internal.i.f(overriddenDescriptors, "overriddenDescriptors");
    }

    @Override // tv1.q0, tv1.z, kotlin.reflect.jvm.internal.impl.descriptors.t
    @NotNull
    public final t.a<t0> y0() {
        return new a();
    }

    @Override // tv1.q0, tv1.z
    /* JADX INFO: renamed from: z0 */
    public final /* bridge */ /* synthetic */ t k0(kotlin.reflect.jvm.internal.impl.descriptors.d dVar, Modality modality, n nVar, CallableMemberDescriptor.Kind kind) {
        k0(dVar, modality, nVar, kind);
        return this;
    }

    public static final class a implements t.a<t0> {
        public a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.t.a
        public final t.a a(EmptyList parameters) {
            kotlin.jvm.internal.i.f(parameters, "parameters");
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.t.a
        public final t.a<t0> b(List<? extends f1> parameters) {
            kotlin.jvm.internal.i.f(parameters, "parameters");
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.t.a
        public final t build() {
            return b.this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.t.a
        public final t.a<t0> f(l1 substitution) {
            kotlin.jvm.internal.i.f(substitution, "substitution");
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.t.a
        public final t.a<t0> g(q visibility) {
            kotlin.jvm.internal.i.f(visibility, "visibility");
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.t.a
        public final t.a i(kotlin.reflect.jvm.internal.impl.descriptors.d owner) {
            kotlin.jvm.internal.i.f(owner, "owner");
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.t.a
        public final t.a<t0> j(kotlin.reflect.jvm.internal.impl.name.f name) {
            kotlin.jvm.internal.i.f(name, "name");
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.t.a
        public final t.a<t0> k(rv1.g additionalAnnotations) {
            kotlin.jvm.internal.i.f(additionalAnnotations, "additionalAnnotations");
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.t.a
        public final t.a<t0> m(Modality modality) {
            kotlin.jvm.internal.i.f(modality, "modality");
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.t.a
        public final t.a<t0> o(e0 type) {
            kotlin.jvm.internal.i.f(type, "type");
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.t.a
        public final t.a<t0> q(CallableMemberDescriptor.Kind kind) {
            kotlin.jvm.internal.i.f(kind, "kind");
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.t.a
        public final t.a<t0> d() {
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.t.a
        public final t.a e() {
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.t.a
        public final t.a<t0> h() {
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.t.a
        public final t.a<t0> n() {
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.t.a
        public final t.a p() {
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.t.a
        public final t.a<t0> r() {
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.t.a
        public final t.a<t0> c(kotlin.reflect.jvm.internal.impl.descriptors.q0 q0Var) {
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.t.a
        public final t.a l(kotlin.reflect.jvm.internal.impl.descriptors.c cVar) {
            return this;
        }
    }
}
