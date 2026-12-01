package gw1;

import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$VersionRequirement;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$VersionRequirementTable;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i {

    @NotNull
    public static final i b = new i(EmptyList.INSTANCE);

    @NotNull
    public final List<ProtoBuf$VersionRequirement> a;

    public static final class a {
        @NotNull
        public static i a(@NotNull ProtoBuf$VersionRequirementTable protoBuf$VersionRequirementTable) {
            if (protoBuf$VersionRequirementTable.getRequirementCount() == 0) {
                return i.b;
            }
            List<ProtoBuf$VersionRequirement> requirementList = protoBuf$VersionRequirementTable.getRequirementList();
            kotlin.jvm.internal.i.e(requirementList, "getRequirementList(...)");
            return new i(requirementList);
        }
    }

    public i(List<ProtoBuf$VersionRequirement> list) {
        this.a = list;
    }
}
