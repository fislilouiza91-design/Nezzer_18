package com.alibaba.global.payment.ui.widgets;

import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.global.payment.sdk.front.ChosenChannel;
import com.alibaba.global.payment.sdk.pojo.RadioItem;
import com.alibaba.global.payment.ui.pojo.IconTextData;
import com.alibaba.global.payment.ui.pojo.RightTip;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nRadioItemView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RadioItemView.kt\ncom/alibaba/global/payment/ui/widgets/RadioItemViewKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,628:1\n1549#2:629\n1620#2,3:630\n*S KotlinDebug\n*F\n+ 1 RadioItemView.kt\ncom/alibaba/global/payment/ui/widgets/RadioItemViewKt\n*L\n604#1:629\n604#1:630,3\n*E\n"})
public final class j1 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final List<IconTextData> a(@NotNull RadioItem radioItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1871654916")) {
            return (List) iSurgeon.surgeon$dispatch("-1871654916", new Object[]{radioItem});
        }
        kotlin.jvm.internal.i.f(radioItem, "<this>");
        EmptyList emptyListInformationsWithLocal = radioItem.informationsWithLocal();
        if (emptyListInformationsWithLocal == null) {
            emptyListInformationsWithLocal = EmptyList.INSTANCE;
        }
        List<ChosenChannel.Information> list = (Iterable) emptyListInformationsWithLocal;
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(list));
        for (ChosenChannel.Information information : list) {
            kotlin.jvm.internal.i.e(information, "item");
            arrayList.add(c(information));
        }
        return arrayList;
    }

    public static final boolean b(@Nullable RadioItem radioItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-872519791")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-872519791", new Object[]{radioItem})).booleanValue();
        }
        if (radioItem == null) {
            return false;
        }
        return (radioItem.getId() != null && kotlin.jvm.internal.i.a(radioItem.getId(), radioItem.getSelectedId())) || radioItem.getSelected();
    }

    @NotNull
    public static final IconTextData c(@NotNull ChosenChannel.Information information) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "41303780")) {
            return (IconTextData) iSurgeon.surgeon$dispatch("41303780", new Object[]{information});
        }
        IconTextData iconTextData = new IconTextData();
        iconTextData.iconUrl = information.icon;
        iconTextData.text = information.message;
        iconTextData.supportHtml = true;
        String str = information.textColor;
        if (str == null) {
            str = "#999999";
        }
        iconTextData.textColor = str;
        iconTextData.textSize = 12.0d;
        iconTextData.alignment = Constants.Event.PARAM_DIRECTION_LEFT;
        iconTextData.iconWidth = 14;
        iconTextData.iconHeight = 14;
        iconTextData.buttonUrl = information.buttonUrl;
        iconTextData.buttonText = information.buttonText;
        RightTip rightTip = information.helpIconTip;
        iconTextData.rightIconUrl = rightTip != null ? rightTip.getIcon() : null;
        iconTextData.detailData = information.detailData;
        return iconTextData;
    }
}
