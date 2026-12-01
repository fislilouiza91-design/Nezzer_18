package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final gw1.d f59334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final ProtoBuf$Class f59335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final gw1.a f59336c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final u0 f59337d;

    public h(@NotNull gw1.d nameResolver, @NotNull ProtoBuf$Class classProto, @NotNull gw1.a metadataVersion, @NotNull u0 sourceElement) {
        kotlin.jvm.internal.i.f(nameResolver, "nameResolver");
        kotlin.jvm.internal.i.f(classProto, "classProto");
        kotlin.jvm.internal.i.f(metadataVersion, "metadataVersion");
        kotlin.jvm.internal.i.f(sourceElement, "sourceElement");
        this.f59334a = nameResolver;
        this.f59335b = classProto;
        this.f59336c = metadataVersion;
        this.f59337d = sourceElement;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return kotlin.jvm.internal.i.a(this.f59334a, hVar.f59334a) && kotlin.jvm.internal.i.a(this.f59335b, hVar.f59335b) && kotlin.jvm.internal.i.a(this.f59336c, hVar.f59336c) && kotlin.jvm.internal.i.a(this.f59337d, hVar.f59337d);
    }

    public final int hashCode() {
        return this.f59337d.hashCode() + ((this.f59336c.hashCode() + ((this.f59335b.hashCode() + (this.f59334a.hashCode() * 31)) * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        return "ClassData(nameResolver=" + this.f59334a + ", classProto=" + this.f59335b + ", metadataVersion=" + this.f59336c + ", sourceElement=" + this.f59337d + ')';
    }
}
