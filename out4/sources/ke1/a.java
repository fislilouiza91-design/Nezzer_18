package ke1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.open.bean.AddCardButtonData;
import com.aliexpress.w.library.page.open.bean.CardItem;
import com.aliexpress.w.library.page.open.bean.OpenBindCardPageData;
import com.aliexpress.w.library.page.open.bean.SafeTip;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import ne1.c;
import ne1.e;
import ne1.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nOpenBindCardPageData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OpenBindCardPageData.kt\ncom/aliexpress/w/library/page/open/bean/OpenBindCardPageDataKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,98:1\n1603#2,9:99\n1855#2:108\n1856#2:110\n1612#2:111\n1603#2,9:113\n1855#2:122\n1856#2:124\n1612#2:125\n1#3:109\n1#3:112\n1#3:123\n1#3:126\n*S KotlinDebug\n*F\n+ 1 OpenBindCardPageData.kt\ncom/aliexpress/w/library/page/open/bean/OpenBindCardPageDataKt\n*L\n49#1:99,9\n49#1:108\n49#1:110\n49#1:111\n69#1:113,9\n69#1:122\n69#1:124\n69#1:125\n49#1:109\n69#1:123\n*E\n"})
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final List<h> a(@NotNull OpenBindCardPageData openBindCardPageData) {
        ArrayList arrayList;
        String icon;
        String buttonText;
        String url;
        c cVar;
        c cVar2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1076385653")) {
            return (List) iSurgeon.surgeon$dispatch("1076385653", new Object[]{openBindCardPageData});
        }
        i.f(openBindCardPageData, "<this>");
        String title = openBindCardPageData.getTitle();
        if (title == null) {
            title = "";
        }
        String subTitle = openBindCardPageData.getSubTitle();
        if (subTitle == null) {
            subTitle = "";
        }
        ArrayList arrayListI = r.i(new h[]{new e(title, subTitle)});
        List<CardItem> availableCardList = openBindCardPageData.getAvailableCardList();
        ArrayList arrayList2 = null;
        if (availableCardList != null) {
            arrayList = new ArrayList();
            for (CardItem cardItem : availableCardList) {
                if (cardItem == null) {
                    cVar2 = null;
                } else {
                    String maskedCardNo = cardItem.getMaskedCardNo();
                    String str = maskedCardNo == null ? "" : maskedCardNo;
                    String cardBrand = cardItem.getCardBrand();
                    String str2 = cardBrand == null ? "" : cardBrand;
                    String icon2 = cardItem.getIcon();
                    String str3 = icon2 == null ? "" : icon2;
                    String desc = cardItem.getDesc();
                    String str4 = desc == null ? "" : desc;
                    String cardToken = cardItem.getCardToken();
                    String str5 = cardToken == null ? "" : cardToken;
                    String hashCode = cardItem.getHashCode();
                    cVar2 = new c(str5, hashCode == null ? "" : hashCode, str, str2, str3, str4, true);
                }
                if (cVar2 != null) {
                    arrayList.add(cVar2);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            arrayListI.addAll(arrayList);
        }
        AddCardButtonData addCardButton = openBindCardPageData.getAddCardButton();
        if (addCardButton == null || (icon = addCardButton.getIcon()) == null) {
            icon = "";
        }
        AddCardButtonData addCardButton2 = openBindCardPageData.getAddCardButton();
        if (addCardButton2 == null || (buttonText = addCardButton2.getButtonText()) == null) {
            buttonText = "";
        }
        AddCardButtonData addCardButton3 = openBindCardPageData.getAddCardButton();
        if (addCardButton3 == null || (url = addCardButton3.getUrl()) == null) {
            url = "";
        }
        arrayListI.add(new ne1.b(icon, buttonText, url));
        List<CardItem> unavailableCardList = openBindCardPageData.getUnavailableCardList();
        if (unavailableCardList != null) {
            ArrayList arrayList3 = new ArrayList();
            for (CardItem cardItem2 : unavailableCardList) {
                if (cardItem2 == null) {
                    cVar = null;
                } else {
                    String maskedCardNo2 = cardItem2.getMaskedCardNo();
                    String str6 = maskedCardNo2 == null ? "" : maskedCardNo2;
                    String cardBrand2 = cardItem2.getCardBrand();
                    String str7 = cardBrand2 == null ? "" : cardBrand2;
                    String icon3 = cardItem2.getIcon();
                    String str8 = icon3 == null ? "" : icon3;
                    String desc2 = cardItem2.getDesc();
                    String str9 = desc2 == null ? "" : desc2;
                    String cardToken2 = cardItem2.getCardToken();
                    String str10 = cardToken2 == null ? "" : cardToken2;
                    String hashCode2 = cardItem2.getHashCode();
                    cVar = new c(str10, hashCode2 == null ? "" : hashCode2, str6, str7, str8, str9, false);
                }
                if (cVar != null) {
                    arrayList3.add(cVar);
                }
            }
            arrayList2 = arrayList3;
        }
        if (arrayList2 != null) {
            arrayListI.addAll(arrayList2);
        }
        SafeTip safetip = openBindCardPageData.getSafetip();
        if (safetip != null) {
            String mainTitle = safetip.getMainTitle();
            String str11 = mainTitle == null ? "" : mainTitle;
            String subTitle2 = safetip.getSubTitle();
            String str12 = subTitle2 == null ? "" : subTitle2;
            String iconUrl = safetip.getIconUrl();
            String str13 = iconUrl == null ? "" : iconUrl;
            String safeImage1 = safetip.getSafeImage1();
            String str14 = safeImage1 == null ? "" : safeImage1;
            String safeImage2 = safetip.getSafeImage2();
            String str15 = safeImage2 == null ? "" : safeImage2;
            String safeImage3 = safetip.getSafeImage3();
            arrayListI.add(new ne1.i(str11, str12, str13, str14, str15, safeImage3 == null ? "" : safeImage3));
        }
        return arrayListI;
    }
}
