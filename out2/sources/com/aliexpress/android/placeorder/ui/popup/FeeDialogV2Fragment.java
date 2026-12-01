package com.aliexpress.android.placeorder.ui.popup;

import android.os.Bundle;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.ordertotal.CssStyle;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.s;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\b"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/popup/FeeDialogV2Fragment;", "Lcom/aliexpress/android/placeorder/ui/popup/AmountSummaryDialogFragment;", "<init>", "()V", "FeeContent", "FeeData", "FeeDataItem", "FeeTitle", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class FeeDialogV2Fragment extends AmountSummaryDialogFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/popup/FeeDialogV2Fragment$FeeContent;", "Ljava/io/Serializable;", "()V", "content", InitSecurityBridge.BLANK_STRING, "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class FeeContent implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private String content;

        @Nullable
        public final String getContent() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "525074591") ? (String) iSurgeon.surgeon$dispatch("525074591", new Object[]{this}) : this.content;
        }

        public final void setContent(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1776156855")) {
                iSurgeon.surgeon$dispatch("1776156855", new Object[]{this, str});
            } else {
                this.content = str;
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B#\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/popup/FeeDialogV2Fragment$FeeData;", "Ljava/io/Serializable;", "title", InitSecurityBridge.BLANK_STRING, "content", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/android/placeorder/ui/popup/FeeDialogV2Fragment$FeeDataItem;", "(Ljava/lang/String;Ljava/util/List;)V", "getContent", "()Ljava/util/List;", "setContent", "(Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class FeeData implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private List<FeeDataItem> content;

        @Nullable
        private String title;

        /* JADX WARN: Multi-variable type inference failed */
        public FeeData() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        @Nullable
        public final List<FeeDataItem> getContent() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-881455095") ? (List) iSurgeon.surgeon$dispatch("-881455095", new Object[]{this}) : this.content;
        }

        @Nullable
        public final String getTitle() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1160249793") ? (String) iSurgeon.surgeon$dispatch("1160249793", new Object[]{this}) : this.title;
        }

        public final void setContent(@Nullable List<FeeDataItem> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1841610107")) {
                iSurgeon.surgeon$dispatch("1841610107", new Object[]{this, list});
            } else {
                this.content = list;
            }
        }

        public final void setTitle(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-195594539")) {
                iSurgeon.surgeon$dispatch("-195594539", new Object[]{this, str});
            } else {
                this.title = str;
            }
        }

        public FeeData(@Nullable String str, @Nullable List<FeeDataItem> list) {
            this.title = str;
            this.content = list;
        }

        public /* synthetic */ FeeData(String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : list);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0013\u0010\t\u001a\u0004\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR \u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/popup/FeeDialogV2Fragment$FeeDataItem;", "Ljava/io/Serializable;", "()V", "contentObj", "Lcom/aliexpress/android/placeorder/ui/popup/FeeDialogV2Fragment$FeeContent;", "getContentObj", "()Lcom/aliexpress/android/placeorder/ui/popup/FeeDialogV2Fragment$FeeContent;", "setContentObj", "(Lcom/aliexpress/android/placeorder/ui/popup/FeeDialogV2Fragment$FeeContent;)V", "contentText", InitSecurityBridge.BLANK_STRING, "getContentText", "()Ljava/lang/String;", "titleObj", "Lcom/aliexpress/android/placeorder/ui/popup/FeeDialogV2Fragment$FeeTitle;", "getTitleObj", "()Lcom/aliexpress/android/placeorder/ui/popup/FeeDialogV2Fragment$FeeTitle;", "setTitleObj", "(Lcom/aliexpress/android/placeorder/ui/popup/FeeDialogV2Fragment$FeeTitle;)V", "titleStyle", "Lcom/aliexpress/android/placeorder/types/ordertotal/CssStyle;", "getTitleStyle", "()Lcom/aliexpress/android/placeorder/types/ordertotal/CssStyle;", "titleText", "getTitleText", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class FeeDataItem implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @JSONField(name = "content")
        @Nullable
        private FeeContent contentObj;

        @JSONField(name = "title")
        @Nullable
        private FeeTitle titleObj;

        @Nullable
        public final FeeContent getContentObj() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1664485783") ? (FeeContent) iSurgeon.surgeon$dispatch("1664485783", new Object[]{this}) : this.contentObj;
        }

        @Nullable
        public final String getContentText() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1800872094")) {
                return (String) iSurgeon.surgeon$dispatch("-1800872094", new Object[]{this});
            }
            FeeContent feeContent = this.contentObj;
            if (feeContent != null) {
                return feeContent.getContent();
            }
            return null;
        }

        @Nullable
        public final FeeTitle getTitleObj() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "737948855") ? (FeeTitle) iSurgeon.surgeon$dispatch("737948855", new Object[]{this}) : this.titleObj;
        }

        @Nullable
        public final CssStyle getTitleStyle() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1826400806")) {
                return (CssStyle) iSurgeon.surgeon$dispatch("1826400806", new Object[]{this});
            }
            FeeTitle feeTitle = this.titleObj;
            if (feeTitle != null) {
                return feeTitle.getStyle();
            }
            return null;
        }

        @Nullable
        public final String getTitleText() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2092662655")) {
                return (String) iSurgeon.surgeon$dispatch("-2092662655", new Object[]{this});
            }
            FeeTitle feeTitle = this.titleObj;
            if (feeTitle != null) {
                return feeTitle.getTitle();
            }
            return null;
        }

        public final void setContentObj(@Nullable FeeContent feeContent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "217503459")) {
                iSurgeon.surgeon$dispatch("217503459", new Object[]{this, feeContent});
            } else {
                this.contentObj = feeContent;
            }
        }

        public final void setTitleObj(@Nullable FeeTitle feeTitle) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1234387109")) {
                iSurgeon.surgeon$dispatch("1234387109", new Object[]{this, feeTitle});
            } else {
                this.titleObj = feeTitle;
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/popup/FeeDialogV2Fragment$FeeTitle;", "Ljava/io/Serializable;", "()V", "style", "Lcom/aliexpress/android/placeorder/types/ordertotal/CssStyle;", "getStyle", "()Lcom/aliexpress/android/placeorder/types/ordertotal/CssStyle;", "setStyle", "(Lcom/aliexpress/android/placeorder/types/ordertotal/CssStyle;)V", "title", InitSecurityBridge.BLANK_STRING, "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class FeeTitle implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private CssStyle style;

        @Nullable
        private String title;

        @Nullable
        public final CssStyle getStyle() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1058569629") ? (CssStyle) iSurgeon.surgeon$dispatch("-1058569629", new Object[]{this}) : this.style;
        }

        @Nullable
        public final String getTitle() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-194212067") ? (String) iSurgeon.surgeon$dispatch("-194212067", new Object[]{this}) : this.title;
        }

        public final void setStyle(@Nullable CssStyle cssStyle) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "659388243")) {
                iSurgeon.surgeon$dispatch("659388243", new Object[]{this, cssStyle});
            } else {
                this.style = cssStyle;
            }
        }

        public final void setTitle(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "765760761")) {
                iSurgeon.surgeon$dispatch("765760761", new Object[]{this, str});
            } else {
                this.title = str;
            }
        }
    }

    @Override // com.aliexpress.android.placeorder.ui.popup.AmountSummaryDialogFragment
    public final void S2() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1177606318")) {
            iSurgeon.surgeon$dispatch("1177606318", new Object[]{this});
            return;
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            R2().clear();
            try {
                FeeData feeData = (FeeData) JSON.parseObject(arguments.getString("floatFragDataKey"), FeeData.class);
                List<FeeDataItem> content = feeData.getContent();
                if (content != null) {
                    List<FeeDataItem> list = content;
                    ArrayList arrayList = new ArrayList(s.m(list));
                    for (FeeDataItem feeDataItem : list) {
                        String titleText = feeDataItem.getTitleText();
                        CssStyle titleStyle = feeDataItem.getTitleStyle();
                        arrayList.add(new AmountSummaryDialogFragment.AmountItem(titleText, null, false, titleStyle != null ? Boolean.valueOf(titleStyle.bold) : null, feeDataItem.getContentText()));
                    }
                    R2().addAll(arrayList);
                }
                String title = feeData.getTitle();
                if (title == null) {
                    title = InitSecurityBridge.BLANK_STRING;
                }
                U2(title);
                obj = Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Result.box-impl(obj);
        }
    }
}
