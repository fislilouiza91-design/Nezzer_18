package hk;

import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.taobao.android.ultron.common.model.IDMComponent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class a extends lt.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ a(IDMComponent iDMComponent) {
        String containerType = iDMComponent.getContainerType();
        kotlin.jvm.internal.i.e(containerType, "data.containerType");
        String strB = lt.f.b(iDMComponent);
        JSONObject containerInfo = iDMComponent.getContainerInfo();
        String string = containerInfo != null ? containerInfo.getString("version") : null;
        this(iDMComponent, containerType, strB, string == null ? CodeInputView.EMPTY_TEXT : string);
    }

    @Nullable
    public Object getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "181691874") ? iSurgeon.surgeon$dispatch("181691874", new Object[]{this}) : getData();
    }

    @Nullable
    public dt.d getStickyInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-107788747")) {
            return (dt.d) iSurgeon.surgeon$dispatch("-107788747", new Object[]{this});
        }
        return null;
    }

    @NotNull
    public String getUiTokenId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1376283536") ? (String) iSurgeon.surgeon$dispatch("1376283536", new Object[]{this}) : CodeInputView.EMPTY_TEXT;
    }

    @NotNull
    public String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "539772000") ? (String) iSurgeon.surgeon$dispatch("539772000", new Object[]{this}) : super/*com.aliexpress.anc.core.container.vm.n*/.getViewTypeId();
    }

    public boolean isSnapShot() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1502691760")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1502691760", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public boolean needRender() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-371779502")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-371779502", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public boolean sameContent(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-959310881")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-959310881", new Object[]{this, aVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(aVar, "other");
        if (sameFloor((IAncItemModel) aVar)) {
            lt.d dVar = (lt.d) aVar;
            if (kotlin.jvm.internal.i.a(getData().getFields(), dVar.getData().getFields()) && getData().getStatus() == dVar.getData().getStatus()) {
                return true;
            }
        }
        return false;
    }

    public boolean sameItem(@NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-254510685")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-254510685", new Object[]{this, aVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(aVar, "other");
        return sameFloor((IAncItemModel) aVar) && kotlin.jvm.internal.i.a(getData().getId(), ((lt.d) aVar).getData().getId());
    }

    public void setStickyInfo(@Nullable dt.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1991719239")) {
            iSurgeon.surgeon$dispatch("-1991719239", new Object[]{this, dVar});
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull IDMComponent iDMComponent, @NotNull String str, @NotNull String str2, @NotNull String str3) {
        super(iDMComponent, str, str2, str3);
        kotlin.jvm.internal.i.f(iDMComponent, AHEScrollableLayout.MSG_PROPERTY_data);
        kotlin.jvm.internal.i.f(str2, "floorName");
    }
}
