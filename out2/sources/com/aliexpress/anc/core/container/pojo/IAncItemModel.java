package com.aliexpress.anc.core.container.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import dt.a;
import dt.d;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\bf\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019J\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0003H&¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000bR\u0014\u0010\u0011\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000bR\u0014\u0010\u0013\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000bR\u0014\u0010\u0014\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\rR\u0014\u0010\u0015\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\rR\u0014\u0010\u0016\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\rR\u0014\u0010\u0018\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/aliexpress/anc/core/container/pojo/IAncItemModel;", "Ldt/a;", CyPrCtPickerV2ResultParams.TYPE_OTHER, InitSecurityBridge.BLANK_STRING, "sameFloor", "(Lcom/aliexpress/anc/core/container/pojo/IAncItemModel;)Z", InitSecurityBridge.BLANK_STRING, "getData", "()Ljava/lang/Object;", InitSecurityBridge.BLANK_STRING, "getUiTokenId", "()Ljava/lang/String;", "needRender", "()Z", "getFloorType", "floorType", "getFloorName", "floorName", "getFloorVersion", "floorVersion", "isScrollable", "isFloating", "isSnapShot", "getViewTypeId", "viewTypeId", "Companion", "anc-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface IAncItemModel extends a {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004¨\u0006\b"}, d2 = {"Lcom/aliexpress/anc/core/container/pojo/IAncItemModel$Companion;", InitSecurityBridge.BLANK_STRING, "()V", "viewTypeId", InitSecurityBridge.BLANK_STRING, "floorType", "floorName", "floorVersion", "anc-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        private Companion() {
        }

        @NotNull
        public final String viewTypeId(@NotNull String floorType, @NotNull String floorName, @NotNull String floorVersion) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1131621204")) {
                return (String) iSurgeon.surgeon$dispatch("1131621204", new Object[]{this, floorType, floorName, floorVersion});
            }
            i.f(floorType, "floorType");
            i.f(floorName, "floorName");
            i.f(floorVersion, "floorVersion");
            return floorType + ':' + floorName + ':' + floorVersion;
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class DefaultImpls {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public static Object getChangePayload(@NotNull IAncItemModel iAncItemModel, @NotNull a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-821036097")) {
                return iSurgeon.surgeon$dispatch("-821036097", new Object[]{iAncItemModel, aVar});
            }
            i.f(iAncItemModel, "this");
            i.f(aVar, CyPrCtPickerV2ResultParams.TYPE_OTHER);
            return a.b.a(iAncItemModel, aVar);
        }

        @NotNull
        public static String getViewTypeId(@NotNull IAncItemModel iAncItemModel) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1550401139")) {
                return (String) iSurgeon.surgeon$dispatch("-1550401139", new Object[]{iAncItemModel});
            }
            i.f(iAncItemModel, "this");
            return IAncItemModel.INSTANCE.viewTypeId(iAncItemModel.getFloorType(), iAncItemModel.getFloorName(), iAncItemModel.getFloorVersion());
        }

        public static boolean isSticky(@NotNull IAncItemModel iAncItemModel) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1822230642")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1822230642", new Object[]{iAncItemModel})).booleanValue();
            }
            i.f(iAncItemModel, "this");
            return a.b.b(iAncItemModel);
        }

        public static boolean sameContent(@NotNull IAncItemModel iAncItemModel, @NotNull a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-809402158")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-809402158", new Object[]{iAncItemModel, aVar})).booleanValue();
            }
            i.f(iAncItemModel, "this");
            i.f(aVar, CyPrCtPickerV2ResultParams.TYPE_OTHER);
            return a.b.c(iAncItemModel, aVar);
        }

        public static boolean sameFloor(@NotNull IAncItemModel iAncItemModel, @NotNull IAncItemModel iAncItemModel2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-510002436")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-510002436", new Object[]{iAncItemModel, iAncItemModel2})).booleanValue();
            }
            i.f(iAncItemModel, "this");
            i.f(iAncItemModel2, CyPrCtPickerV2ResultParams.TYPE_OTHER);
            Class<?> cls = iAncItemModel.getClass();
            m mVar = l.a;
            return i.a(mVar.getOrCreateKotlinClass(cls), mVar.getOrCreateKotlinClass(iAncItemModel2.getClass())) && i.a(iAncItemModel.getViewTypeId(), iAncItemModel2.getViewTypeId());
        }

        public static boolean sameItem(@NotNull IAncItemModel iAncItemModel, @NotNull a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "622511846")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("622511846", new Object[]{iAncItemModel, aVar})).booleanValue();
            }
            i.f(iAncItemModel, "this");
            i.f(aVar, CyPrCtPickerV2ResultParams.TYPE_OTHER);
            return a.b.d(iAncItemModel, aVar);
        }

        public static int stickyOffset(@NotNull IAncItemModel iAncItemModel) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1101295860")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1101295860", new Object[]{iAncItemModel})).intValue();
            }
            i.f(iAncItemModel, "this");
            return a.b.e(iAncItemModel);
        }

        public static int stickyPriority(@NotNull IAncItemModel iAncItemModel) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "228248579")) {
                return ((Integer) iSurgeon.surgeon$dispatch("228248579", new Object[]{iAncItemModel})).intValue();
            }
            i.f(iAncItemModel, "this");
            return a.b.f(iAncItemModel);
        }

        @NotNull
        public static String stickyType(@NotNull IAncItemModel iAncItemModel) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1857174182")) {
                return (String) iSurgeon.surgeon$dispatch("1857174182", new Object[]{iAncItemModel});
            }
            i.f(iAncItemModel, "this");
            return a.b.g(iAncItemModel);
        }
    }

    @Override // dt.a
    @Nullable
    /* synthetic */ Object getChangePayload(@NotNull a aVar);

    @Nullable
    Object getData();

    @NotNull
    String getFloorName();

    @NotNull
    String getFloorType();

    @NotNull
    String getFloorVersion();

    @Override // dt.a
    @Nullable
    /* synthetic */ d getStickyInfo();

    @NotNull
    String getUiTokenId();

    @Override // dt.a, wx.b
    @NotNull
    String getViewTypeId();

    boolean isFloating();

    boolean isScrollable();

    boolean isSnapShot();

    @Override // dt.a
    /* synthetic */ boolean isSticky();

    boolean needRender();

    @Override // dt.a
    /* synthetic */ boolean sameContent(@NotNull a aVar);

    boolean sameFloor(@NotNull IAncItemModel other);

    @Override // dt.a
    /* synthetic */ boolean sameItem(@NotNull a aVar);

    /* synthetic */ void setStickyInfo(@Nullable d dVar);

    /* synthetic */ int stickyOffset();

    /* synthetic */ int stickyPriority();

    @NotNull
    /* synthetic */ String stickyType();
}
