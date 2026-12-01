package com.aliexpress.module.view.tablayout;

import com.ahe.android.hybridengine.widget.viewpager.tab.AHETabItemWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b3\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 K2\u00020\u0001:\u0001LB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\bJ\u0017\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\bJ\r\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u000fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0017\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R$\u0010\u001a\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0012\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R$\u0010\u001d\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0012\u001a\u0004\b\u001e\u0010\u0014\"\u0004\b\u001f\u0010\u0016R$\u0010 \u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u0012\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016R\"\u0010#\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010)\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010$\u001a\u0004\b*\u0010&\"\u0004\b+\u0010(R\"\u0010,\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010$\u001a\u0004\b-\u0010&\"\u0004\b.\u0010(R\"\u0010/\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010$\u001a\u0004\b0\u0010&\"\u0004\b1\u0010(R$\u00102\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010\u0012\u001a\u0004\b3\u0010\u0014\"\u0004\b4\u0010\u0016R$\u00105\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010\u0012\u001a\u0004\b6\u0010\u0014\"\u0004\b7\u0010\u0016R\"\u00108\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010\u000f\"\u0004\b;\u0010<R\"\u0010>\u001a\u00020=8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010E\u001a\u00020D8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010J¨\u0006M"}, d2 = {"Lcom/aliexpress/module/view/tablayout/UITabStyle;", "Ljava/io/Serializable;", "<init>", "()V", "", AHETabItemWidgetNode.TYPE_SELECTED, "", "getTitleTextColor", "(Z)Ljava/lang/String;", "", "getBorderWidth", "(Z)I", "getBorderColor", "getBgColor", "isUnderLine", "()Z", "isIndicatorRect", "tabTitleColor", "Ljava/lang/String;", "getTabTitleColor", "()Ljava/lang/String;", "setTabTitleColor", "(Ljava/lang/String;)V", "tabSelectedTitleColor", "getTabSelectedTitleColor", "setTabSelectedTitleColor", "tabBgColor", "getTabBgColor", "setTabBgColor", "tabSelectedBgColor", "getTabSelectedBgColor", "setTabSelectedBgColor", "dialogTitle", "getDialogTitle", "setDialogTitle", "maxItemCount", "I", "getMaxItemCount", "()I", "setMaxItemCount", "(I)V", "tabCornerRadius", "getTabCornerRadius", "setTabCornerRadius", "tabBorderWidth", "getTabBorderWidth", "setTabBorderWidth", "tabSelectedBorderWidth", "getTabSelectedBorderWidth", "setTabSelectedBorderWidth", "tabBorderColor", "getTabBorderColor", "setTabBorderColor", "tabSelectedBorderColor", "getTabSelectedBorderColor", "setTabSelectedBorderColor", "filterStyle", "Z", "getFilterStyle", "setFilterStyle", "(Z)V", "Lcom/aliexpress/module/view/tablayout/UITabIndicatorType;", "typeIndicator", "Lcom/aliexpress/module/view/tablayout/UITabIndicatorType;", "getTypeIndicator", "()Lcom/aliexpress/module/view/tablayout/UITabIndicatorType;", "setTypeIndicator", "(Lcom/aliexpress/module/view/tablayout/UITabIndicatorType;)V", "Lcom/aliexpress/module/view/tablayout/UITabType;", "tabContentType", "Lcom/aliexpress/module/view/tablayout/UITabType;", "getTabContentType", "()Lcom/aliexpress/module/view/tablayout/UITabType;", "setTabContentType", "(Lcom/aliexpress/module/view/tablayout/UITabType;)V", "Companion", "a", "module-gop-channel_release"}, k = 1, mv = {1, 4, 2})
public final class UITabStyle implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @Nullable
    private String dialogTitle;
    private boolean filterStyle;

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

    @Nullable
    private String tabTitleColor;
    private int maxItemCount = 13;
    private int tabCornerRadius = -1;
    private int tabBorderWidth = -1;
    private int tabSelectedBorderWidth = -1;

    @NotNull
    private UITabIndicatorType typeIndicator = UITabIndicatorType.INDICATOR_UNDERLINE;

    @NotNull
    private UITabType tabContentType = UITabType.TYPE_TAB_TEXT_ONLY;

    /* JADX INFO: renamed from: com.aliexpress.module.view.tablayout.UITabStyle$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final UITabStyle a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-375302735") ? (UITabStyle) iSurgeon.surgeon$dispatch("-375302735", new Object[]{this}) : new UITabStyle();
        }
    }

    @Nullable
    public final String getBgColor(boolean selected) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1900595763")) {
            return (String) iSurgeon.surgeon$dispatch("1900595763", new Object[]{this, Boolean.valueOf(selected)});
        }
        return selected ? this.tabSelectedBgColor : this.tabBgColor;
    }

    @Nullable
    public final String getBorderColor(boolean selected) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-40401062")) {
            return (String) iSurgeon.surgeon$dispatch("-40401062", new Object[]{this, Boolean.valueOf(selected)});
        }
        return selected ? this.tabBorderColor : this.tabSelectedBorderColor;
    }

    public final int getBorderWidth(boolean selected) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-524546340")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-524546340", new Object[]{this, Boolean.valueOf(selected)})).intValue();
        }
        return selected ? this.tabSelectedBorderWidth : this.tabBorderWidth;
    }

    @Nullable
    public final String getDialogTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-787469141") ? (String) iSurgeon.surgeon$dispatch("-787469141", new Object[]{this}) : this.dialogTitle;
    }

    public final boolean getFilterStyle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "458759376") ? ((Boolean) iSurgeon.surgeon$dispatch("458759376", new Object[]{this})).booleanValue() : this.filterStyle;
    }

    public final int getMaxItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "378449056") ? ((Integer) iSurgeon.surgeon$dispatch("378449056", new Object[]{this})).intValue() : this.maxItemCount;
    }

    @Nullable
    public final String getTabBgColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-844631772") ? (String) iSurgeon.surgeon$dispatch("-844631772", new Object[]{this}) : this.tabBgColor;
    }

    @Nullable
    public final String getTabBorderColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1615123869") ? (String) iSurgeon.surgeon$dispatch("1615123869", new Object[]{this}) : this.tabBorderColor;
    }

    public final int getTabBorderWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1583674387") ? ((Integer) iSurgeon.surgeon$dispatch("1583674387", new Object[]{this})).intValue() : this.tabBorderWidth;
    }

    @NotNull
    public final UITabType getTabContentType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-47610167") ? (UITabType) iSurgeon.surgeon$dispatch("-47610167", new Object[]{this}) : this.tabContentType;
    }

    public final int getTabCornerRadius() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-558248068") ? ((Integer) iSurgeon.surgeon$dispatch("-558248068", new Object[]{this})).intValue() : this.tabCornerRadius;
    }

    @Nullable
    public final String getTabSelectedBgColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1385581943") ? (String) iSurgeon.surgeon$dispatch("-1385581943", new Object[]{this}) : this.tabSelectedBgColor;
    }

    @Nullable
    public final String getTabSelectedBorderColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "483220610") ? (String) iSurgeon.surgeon$dispatch("483220610", new Object[]{this}) : this.tabSelectedBorderColor;
    }

    public final int getTabSelectedBorderWidth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1362374002") ? ((Integer) iSurgeon.surgeon$dispatch("-1362374002", new Object[]{this})).intValue() : this.tabSelectedBorderWidth;
    }

    @Nullable
    public final String getTabSelectedTitleColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "865900694") ? (String) iSurgeon.surgeon$dispatch("865900694", new Object[]{this}) : this.tabSelectedTitleColor;
    }

    @Nullable
    public final String getTabTitleColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1595150363") ? (String) iSurgeon.surgeon$dispatch("1595150363", new Object[]{this}) : this.tabTitleColor;
    }

    @Nullable
    public final String getTitleTextColor(boolean selected) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-70682253")) {
            return (String) iSurgeon.surgeon$dispatch("-70682253", new Object[]{this, Boolean.valueOf(selected)});
        }
        return selected ? this.tabSelectedTitleColor : this.tabTitleColor;
    }

    @NotNull
    public final UITabIndicatorType getTypeIndicator() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-783461325") ? (UITabIndicatorType) iSurgeon.surgeon$dispatch("-783461325", new Object[]{this}) : this.typeIndicator;
    }

    public final boolean isIndicatorRect() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1829568906")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1829568906", new Object[]{this})).booleanValue();
        }
        return this.typeIndicator == UITabIndicatorType.INDICATOR_RECT;
    }

    public final boolean isUnderLine() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1440735875")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1440735875", new Object[]{this})).booleanValue();
        }
        return this.typeIndicator == UITabIndicatorType.INDICATOR_UNDERLINE;
    }

    public final void setDialogTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-941690837")) {
            iSurgeon.surgeon$dispatch("-941690837", new Object[]{this, str});
        } else {
            this.dialogTitle = str;
        }
    }

    public final void setFilterStyle(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2038249220")) {
            iSurgeon.surgeon$dispatch("-2038249220", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.filterStyle = z12;
        }
    }

    public final void setMaxItemCount(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1598288130")) {
            iSurgeon.surgeon$dispatch("1598288130", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.maxItemCount = i12;
        }
    }

    public final void setTabBgColor(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1771302714")) {
            iSurgeon.surgeon$dispatch("1771302714", new Object[]{this, str});
        } else {
            this.tabBgColor = str;
        }
    }

    public final void setTabBorderColor(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-587874335")) {
            iSurgeon.surgeon$dispatch("-587874335", new Object[]{this, str});
        } else {
            this.tabBorderColor = str;
        }
    }

    public final void setTabBorderWidth(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "90539247")) {
            iSurgeon.surgeon$dispatch("90539247", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.tabBorderWidth = i12;
        }
    }

    public final void setTabContentType(@NotNull UITabType uITabType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "625198805")) {
            iSurgeon.surgeon$dispatch("625198805", new Object[]{this, uITabType});
        } else {
            i.f(uITabType, "<set-?>");
            this.tabContentType = uITabType;
        }
    }

    public final void setTabCornerRadius(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1187337230")) {
            iSurgeon.surgeon$dispatch("1187337230", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.tabCornerRadius = i12;
        }
    }

    public final void setTabSelectedBgColor(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-45373835")) {
            iSurgeon.surgeon$dispatch("-45373835", new Object[]{this, str});
        } else {
            this.tabSelectedBgColor = str;
        }
    }

    public final void setTabSelectedBorderColor(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-751214180")) {
            iSurgeon.surgeon$dispatch("-751214180", new Object[]{this, str});
        } else {
            this.tabSelectedBorderColor = str;
        }
    }

    public final void setTabSelectedBorderWidth(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "443394516")) {
            iSurgeon.surgeon$dispatch("443394516", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.tabSelectedBorderWidth = i12;
        }
    }

    public final void setTabSelectedTitleColor(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "608182944")) {
            iSurgeon.surgeon$dispatch("608182944", new Object[]{this, str});
        } else {
            this.tabSelectedTitleColor = str;
        }
    }

    public final void setTabTitleColor(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "336357307")) {
            iSurgeon.surgeon$dispatch("336357307", new Object[]{this, str});
        } else {
            this.tabTitleColor = str;
        }
    }

    public final void setTypeIndicator(@NotNull UITabIndicatorType uITabIndicatorType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1199682601")) {
            iSurgeon.surgeon$dispatch("-1199682601", new Object[]{this, uITabIndicatorType});
        } else {
            i.f(uITabIndicatorType, "<set-?>");
            this.typeIndicator = uITabIndicatorType;
        }
    }
}
