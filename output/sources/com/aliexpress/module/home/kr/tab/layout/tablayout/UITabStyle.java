package com.aliexpress.module.home.kr.tab.layout.tablayout;

import android.graphics.Color;
import com.ahe.android.hybridengine.widget.viewpager.tab.AHETabItemWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b?\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 ^2\u00020\u0001:\u0001_B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\bJ\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\bJ\r\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0010R$\u0010\u0012\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0018\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u001e\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR$\u0010!\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0013\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010\u0017R\"\u0010$\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0019\u001a\u0004\b%\u0010\u001b\"\u0004\b&\u0010\u001dR$\u0010'\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\u0013\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010\u0017R$\u0010*\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010\u0013\u001a\u0004\b+\u0010\u0015\"\u0004\b,\u0010\u0017R$\u0010-\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010\u0013\u001a\u0004\b.\u0010\u0015\"\u0004\b/\u0010\u0017R\"\u00100\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010\u0019\u001a\u0004\b1\u0010\u001b\"\u0004\b2\u0010\u001dR\"\u00103\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010\u0019\u001a\u0004\b4\u0010\u001b\"\u0004\b5\u0010\u001dR\"\u00106\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010\u0019\u001a\u0004\b7\u0010\u001b\"\u0004\b8\u0010\u001dR\"\u00109\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010\u0019\u001a\u0004\b:\u0010\u001b\"\u0004\b;\u0010\u001dR$\u0010<\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010\u0013\u001a\u0004\b=\u0010\u0015\"\u0004\b>\u0010\u0017R$\u0010?\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010\u0013\u001a\u0004\b@\u0010\u0015\"\u0004\bA\u0010\u0017R\"\u0010B\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010\u0010\"\u0004\bE\u0010FR\"\u0010G\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010C\u001a\u0004\bG\u0010\u0010\"\u0004\bH\u0010FR\"\u0010J\u001a\u00020I8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010Q\u001a\u00020P8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\"\u0010X\u001a\u00020W8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]¨\u0006`"}, d2 = {"Lcom/aliexpress/module/home/kr/tab/layout/tablayout/UITabStyle;", "Ljava/io/Serializable;", "<init>", "()V", "", AHETabItemWidgetNode.TYPE_SELECTED, "", "getTitleTextColor", "(Z)Ljava/lang/String;", "", "getTitleTextColorInt", "(Z)I", "getBorderWidth", "getBorderColor", "getBgColor", "isUnderLine", "()Z", "isIndicatorRect", "tabTitleColor", "Ljava/lang/String;", "getTabTitleColor", "()Ljava/lang/String;", "setTabTitleColor", "(Ljava/lang/String;)V", "tabTitleColorInt", "I", "getTabTitleColorInt", "()I", "setTabTitleColorInt", "(I)V", "underLineColor", "getUnderLineColor", "setUnderLineColor", "tabSelectedTitleColor", "getTabSelectedTitleColor", "setTabSelectedTitleColor", "tabSelectedTitleColorInt", "getTabSelectedTitleColorInt", "setTabSelectedTitleColorInt", "tabBgColor", "getTabBgColor", "setTabBgColor", "tabSelectedBgColor", "getTabSelectedBgColor", "setTabSelectedBgColor", "dialogTitle", "getDialogTitle", "setDialogTitle", "maxItemCount", "getMaxItemCount", "setMaxItemCount", "tabCornerRadius", "getTabCornerRadius", "setTabCornerRadius", "tabBorderWidth", "getTabBorderWidth", "setTabBorderWidth", "tabSelectedBorderWidth", "getTabSelectedBorderWidth", "setTabSelectedBorderWidth", "tabBorderColor", "getTabBorderColor", "setTabBorderColor", "tabSelectedBorderColor", "getTabSelectedBorderColor", "setTabSelectedBorderColor", "filterStyle", "Z", "getFilterStyle", "setFilterStyle", "(Z)V", "isDarkMode", "setDarkMode", "", "ratio", "F", "getRatio", "()F", "setRatio", "(F)V", "Lcom/aliexpress/module/home/kr/tab/layout/tablayout/UITabIndicatorType;", "typeIndicator", "Lcom/aliexpress/module/home/kr/tab/layout/tablayout/UITabIndicatorType;", "getTypeIndicator", "()Lcom/aliexpress/module/home/kr/tab/layout/tablayout/UITabIndicatorType;", "setTypeIndicator", "(Lcom/aliexpress/module/home/kr/tab/layout/tablayout/UITabIndicatorType;)V", "Lcom/aliexpress/module/home/kr/tab/layout/tablayout/UITabType;", "tabContentType", "Lcom/aliexpress/module/home/kr/tab/layout/tablayout/UITabType;", "getTabContentType", "()Lcom/aliexpress/module/home/kr/tab/layout/tablayout/UITabType;", "setTabContentType", "(Lcom/aliexpress/module/home/kr/tab/layout/tablayout/UITabType;)V", "Companion", "a", "biz-home-kr_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class UITabStyle implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @Nullable
    private String dialogTitle;
    private boolean filterStyle;
    private boolean isDarkMode;
    private float ratio;

    @Nullable
    private String tabBgColor;

    @Nullable
    private String tabBorderColor;

    @Nullable
    private String tabSelectedBgColor;

    @Nullable
    private String tabSelectedBorderColor;

    @Nullable
    private String tabSelectedTitleColor;
    private int tabSelectedTitleColorInt;

    @Nullable
    private String tabTitleColor;
    private int tabTitleColorInt;
    private int underLineColor = Color.parseColor("#199999");
    private int maxItemCount = 13;
    private int tabCornerRadius = -1;
    private int tabBorderWidth = -1;
    private int tabSelectedBorderWidth = -1;

    @NotNull
    private UITabIndicatorType typeIndicator = UITabIndicatorType.INDICATOR_UNDERLINE;

    @NotNull
    private UITabType tabContentType = UITabType.TYPE_TAB_IMAGE_OR_TEXT;

    /* JADX INFO: renamed from: com.aliexpress.module.home.kr.tab.layout.tablayout.UITabStyle$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final UITabStyle a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "259332370") ? (UITabStyle) iSurgeon.surgeon$dispatch("259332370", new Object[]{this}) : new UITabStyle();
        }
    }

    @Nullable
    public final String getBgColor(boolean selected) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1895556489")) {
            return (String) iSurgeon.surgeon$dispatch("1895556489", new Object[]{this, Boolean.valueOf(selected)});
        }
        return selected ? this.tabSelectedBgColor : this.tabBgColor;
    }

    @Nullable
    public final String getBorderColor(boolean selected) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1828784048")) {
            return (String) iSurgeon.surgeon$dispatch("1828784048", new Object[]{this, Boolean.valueOf(selected)});
        }
        return selected ? this.tabBorderColor : this.tabSelectedBorderColor;
    }

    public final int getBorderWidth(boolean selected) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-508477498")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-508477498", new Object[]{this, Boolean.valueOf(selected)})).intValue();
        }
        return selected ? this.tabSelectedBorderWidth : this.tabBorderWidth;
    }

    @Nullable
    public final String getDialogTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-588625515") ? (String) iSurgeon.surgeon$dispatch("-588625515", new Object[]{this}) : this.dialogTitle;
    }

    public final boolean getFilterStyle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "736372390") ? ((Boolean) iSurgeon.surgeon$dispatch("736372390", new Object[]{this})).booleanValue() : this.filterStyle;
    }

    public final int getMaxItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "394517898") ? ((Integer) iSurgeon.surgeon$dispatch("394517898", new Object[]{this})).intValue() : this.maxItemCount;
    }

    public final float getRatio() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1372719840") ? ((Float) iSurgeon.surgeon$dispatch("1372719840", new Object[]{this})).floatValue() : this.ratio;
    }

    @Nullable
    public final String getTabBgColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1392406790") ? (String) iSurgeon.surgeon$dispatch("-1392406790", new Object[]{this}) : this.tabBgColor;
    }

    @Nullable
    public final String getTabBorderColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1689282445") ? (String) iSurgeon.surgeon$dispatch("-1689282445", new Object[]{this}) : this.tabBorderColor;
    }

    public final int getTabBorderWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-154037635") ? ((Integer) iSurgeon.surgeon$dispatch("-154037635", new Object[]{this})).intValue() : this.tabBorderWidth;
    }

    @NotNull
    public final UITabType getTabContentType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1619162632") ? (UITabType) iSurgeon.surgeon$dispatch("1619162632", new Object[]{this}) : this.tabContentType;
    }

    public final int getTabCornerRadius() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1407254098") ? ((Integer) iSurgeon.surgeon$dispatch("1407254098", new Object[]{this})).intValue() : this.tabCornerRadius;
    }

    @Nullable
    public final String getTabSelectedBgColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "218831455") ? (String) iSurgeon.surgeon$dispatch("218831455", new Object[]{this}) : this.tabSelectedBgColor;
    }

    @Nullable
    public final String getTabSelectedBorderColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2066409816") ? (String) iSurgeon.surgeon$dispatch("2066409816", new Object[]{this}) : this.tabSelectedBorderColor;
    }

    public final int getTabSelectedBorderWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1139775752") ? ((Integer) iSurgeon.surgeon$dispatch("-1139775752", new Object[]{this})).intValue() : this.tabSelectedBorderWidth;
    }

    @Nullable
    public final String getTabSelectedTitleColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-745596672") ? (String) iSurgeon.surgeon$dispatch("-745596672", new Object[]{this}) : this.tabSelectedTitleColor;
    }

    public final int getTabSelectedTitleColorInt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "472698158") ? ((Integer) iSurgeon.surgeon$dispatch("472698158", new Object[]{this})).intValue() : this.tabSelectedTitleColorInt;
    }

    @Nullable
    public final String getTabTitleColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-589653371") ? (String) iSurgeon.surgeon$dispatch("-589653371", new Object[]{this}) : this.tabTitleColor;
    }

    public final int getTabTitleColorInt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1420743821") ? ((Integer) iSurgeon.surgeon$dispatch("-1420743821", new Object[]{this})).intValue() : this.tabTitleColorInt;
    }

    @Nullable
    public final String getTitleTextColor(boolean selected) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "571937117")) {
            return (String) iSurgeon.surgeon$dispatch("571937117", new Object[]{this, Boolean.valueOf(selected)});
        }
        return selected ? this.tabSelectedTitleColor : this.tabTitleColor;
    }

    public final int getTitleTextColorInt(boolean selected) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2025235427")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2025235427", new Object[]{this, Boolean.valueOf(selected)})).intValue();
        }
        return selected ? this.tabSelectedTitleColorInt : this.tabTitleColorInt;
    }

    @NotNull
    public final UITabIndicatorType getTypeIndicator() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "73184512") ? (UITabIndicatorType) iSurgeon.surgeon$dispatch("73184512", new Object[]{this}) : this.typeIndicator;
    }

    public final int getUnderLineColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "484258699") ? ((Integer) iSurgeon.surgeon$dispatch("484258699", new Object[]{this})).intValue() : this.underLineColor;
    }

    public final boolean isDarkMode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1065268486") ? ((Boolean) iSurgeon.surgeon$dispatch("1065268486", new Object[]{this})).booleanValue() : this.isDarkMode;
    }

    public final boolean isIndicatorRect() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1813500064")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1813500064", new Object[]{this})).booleanValue();
        }
        return this.typeIndicator == UITabIndicatorType.INDICATOR_RECT;
    }

    public final boolean isUnderLine() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1101638809")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1101638809", new Object[]{this})).booleanValue();
        }
        return this.typeIndicator == UITabIndicatorType.INDICATOR_UNDERLINE;
    }

    public final void setDarkMode(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "50481962")) {
            iSurgeon.surgeon$dispatch("50481962", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.isDarkMode = z12;
        }
    }

    public final void setDialogTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "927494273")) {
            iSurgeon.surgeon$dispatch("927494273", new Object[]{this, str});
        } else {
            this.dialogTitle = str;
        }
    }

    public final void setFilterStyle(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2022180378")) {
            iSurgeon.surgeon$dispatch("-2022180378", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.filterStyle = z12;
        }
    }

    public final void setMaxItemCount(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2096422232")) {
            iSurgeon.surgeon$dispatch("2096422232", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.maxItemCount = i12;
        }
    }

    public final void setRatio(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1153661764")) {
            iSurgeon.surgeon$dispatch("1153661764", new Object[]{this, Float.valueOf(f12)});
        } else {
            this.ratio = f12;
        }
    }

    public final void setTabBgColor(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1970146340")) {
            iSurgeon.surgeon$dispatch("1970146340", new Object[]{this, str});
        } else {
            this.tabBgColor = str;
        }
    }

    public final void setTabBorderColor(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "54745035")) {
            iSurgeon.surgeon$dispatch("54745035", new Object[]{this, str});
        } else {
            this.tabBorderColor = str;
        }
    }

    public final void setTabBorderWidth(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2056041413")) {
            iSurgeon.surgeon$dispatch("2056041413", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.tabBorderWidth = i12;
        }
    }

    public final void setTabContentType(@NotNull UITabType uITabType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1820613800")) {
            iSurgeon.surgeon$dispatch("1820613800", new Object[]{this, uITabType});
        } else {
            i.f(uITabType, "<set-?>");
            this.tabContentType = uITabType;
        }
    }

    public final void setTabCornerRadius(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1988362232")) {
            iSurgeon.surgeon$dispatch("1988362232", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.tabCornerRadius = i12;
        }
    }

    public final void setTabSelectedBgColor(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1848166049")) {
            iSurgeon.surgeon$dispatch("-1848166049", new Object[]{this, str});
        } else {
            this.tabSelectedBgColor = str;
        }
    }

    public final void setTabSelectedBorderColor(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1083010950")) {
            iSurgeon.surgeon$dispatch("1083010950", new Object[]{this, str});
        } else {
            this.tabSelectedBorderColor = str;
        }
    }

    public final void setTabSelectedBorderWidth(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1245994326")) {
            iSurgeon.surgeon$dispatch("-1245994326", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.tabSelectedBorderWidth = i12;
        }
    }

    public final void setTabSelectedTitleColor(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2103595146")) {
            iSurgeon.surgeon$dispatch("-2103595146", new Object[]{this, str});
        } else {
            this.tabSelectedTitleColor = str;
        }
    }

    public final void setTabSelectedTitleColorInt(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1683402804")) {
            iSurgeon.surgeon$dispatch("1683402804", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.tabSelectedTitleColorInt = i12;
        }
    }

    public final void setTabTitleColor(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1326918289")) {
            iSurgeon.surgeon$dispatch("1326918289", new Object[]{this, str});
        } else {
            this.tabTitleColor = str;
        }
    }

    public final void setTabTitleColorInt(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "958916239")) {
            iSurgeon.surgeon$dispatch("958916239", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.tabTitleColorInt = i12;
        }
    }

    public final void setTypeIndicator(@NotNull UITabIndicatorType uITabIndicatorType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-388249160")) {
            iSurgeon.surgeon$dispatch("-388249160", new Object[]{this, uITabIndicatorType});
        } else {
            i.f(uITabIndicatorType, "<set-?>");
            this.typeIndicator = uITabIndicatorType;
        }
    }

    public final void setUnderLineColor(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "368391287")) {
            iSurgeon.surgeon$dispatch("368391287", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.underLineColor = i12;
        }
    }
}
