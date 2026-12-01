package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import aa0.z0;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class o {

    @NotNull
    public final m a;

    @NotNull
    public final gw1.d b;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.i c;

    @NotNull
    public final gw1.h d;

    @NotNull
    public final gw1.i e;

    @NotNull
    public final gw1.a f;

    @Nullable
    public final kotlin.reflect.jvm.internal.impl.load.kotlin.q g;

    @NotNull
    public final TypeDeserializer h;

    @NotNull
    public final h0 i;

    public o(@NotNull m components, @NotNull gw1.d nameResolver, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.i containingDeclaration, @NotNull gw1.h hVar, @NotNull gw1.i versionRequirementTable, @NotNull gw1.a metadataVersion, @Nullable kotlin.reflect.jvm.internal.impl.load.kotlin.q qVar, @Nullable TypeDeserializer typeDeserializer, @NotNull List typeParameters) {
        String strB;
        kotlin.jvm.internal.i.f(components, "components");
        kotlin.jvm.internal.i.f(nameResolver, "nameResolver");
        kotlin.jvm.internal.i.f(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.i.f(versionRequirementTable, "versionRequirementTable");
        kotlin.jvm.internal.i.f(metadataVersion, "metadataVersion");
        kotlin.jvm.internal.i.f(typeParameters, "typeParameters");
        this.a = components;
        this.b = nameResolver;
        this.c = containingDeclaration;
        this.d = hVar;
        this.e = versionRequirementTable;
        this.f = metadataVersion;
        this.g = qVar;
        this.h = new TypeDeserializer(this, typeDeserializer, typeParameters, "Deserializer for \"" + containingDeclaration.getName() + '\"', (qVar == null || (strB = z0.b(new StringBuilder("Class '"), qVar.b().a().a.a, '\'')) == null) ? "[container not found]" : strB);
        this.i = new h0(this);
    }

    @NotNull
    public final o a(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar, @NotNull List<ProtoBuf$TypeParameter> typeParameterProtos, @NotNull gw1.d nameResolver, @NotNull gw1.h hVar, @NotNull gw1.i versionRequirementTable, @NotNull gw1.a metadataVersion) {
        kotlin.jvm.internal.i.f(typeParameterProtos, "typeParameterProtos");
        kotlin.jvm.internal.i.f(nameResolver, "nameResolver");
        kotlin.jvm.internal.i.f(versionRequirementTable, "versionRequirementTable");
        kotlin.jvm.internal.i.f(metadataVersion, "metadataVersion");
        int i = metadataVersion.b;
        if ((i != 1 || metadataVersion.c < 4) && i <= 1) {
            versionRequirementTable = this.e;
        }
        return new o(this.a, nameResolver, iVar, hVar, versionRequirementTable, metadataVersion, this.g, this.h, typeParameterProtos);
    }
}
