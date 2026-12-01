package com.aliexpress.module.placeorder.biz.pojo;

import aa0.z0;
import android.graphics.Color;
import androidx.credentials.d1;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import com.taobao.message.orm_common.constant.tree.FolderModelKey;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.e;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import kv1.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0004'()*B?\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\nHÆ\u0003JA\u0010 \u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010!\u001a\u00020\u000f2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0012\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0013\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019¨\u0006+"}, d2 = {"Lcom/aliexpress/module/placeorder/biz/pojo/BadgeTag;", "Ljava/io/Serializable;", "type", "", FolderModelKey.VIEW_TYPE, "text", "Lcom/aliexpress/module/placeorder/biz/pojo/BadgeTag$TextContainer;", "image", "Lcom/aliexpress/module/placeorder/biz/pojo/BadgeTag$ImageContainer;", "style", "Lcom/aliexpress/module/placeorder/biz/pojo/BadgeTag$StyleContainer;", "(Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/module/placeorder/biz/pojo/BadgeTag$TextContainer;Lcom/aliexpress/module/placeorder/biz/pojo/BadgeTag$ImageContainer;Lcom/aliexpress/module/placeorder/biz/pojo/BadgeTag$StyleContainer;)V", "getImage", "()Lcom/aliexpress/module/placeorder/biz/pojo/BadgeTag$ImageContainer;", "isImage", "", "()Z", "isImageText", "isText", "isValid", "getStyle", "()Lcom/aliexpress/module/placeorder/biz/pojo/BadgeTag$StyleContainer;", "getText", "()Lcom/aliexpress/module/placeorder/biz/pojo/BadgeTag$TextContainer;", "getType", "()Ljava/lang/String;", "getViewType", "component1", "component2", "component3", "component4", "component5", "copy", "equals", CyPrCtPickerV2ResultParams.TYPE_OTHER, "", "hashCode", "", "toString", "ImageContainer", "StyleContainer", "TextContainer", "ViewType", "biz-impl_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class BadgeTag implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private final ImageContainer image;

    @Nullable
    private final StyleContainer style;

    @Nullable
    private final TextContainer text;

    @NotNull
    private final String type;

    @NotNull
    private final String viewType;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J'\u0010\u0014\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/aliexpress/module/placeorder/biz/pojo/BadgeTag$ImageContainer;", "Ljava/io/Serializable;", "url", "", "width", "", "height", "(Ljava/lang/String;FF)V", "hasSize", "", "getHasSize", "()Z", "getHeight", "()F", "getUrl", "()Ljava/lang/String;", "getWidth", "component1", "component2", "component3", "copy", "equals", CyPrCtPickerV2ResultParams.TYPE_OTHER, "", "hashCode", "", "toString", "biz-impl_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class ImageContainer implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private final float height;

        @NotNull
        private final String url;
        private final float width;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public ImageContainer(@JSONField(name = "url") @NotNull String url) {
            this(url, 0.0f, 0.0f, 6, null);
            i.f(url, "url");
        }

        public static /* synthetic */ ImageContainer copy$default(ImageContainer imageContainer, String str, float f12, float f13, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                str = imageContainer.url;
            }
            if ((i12 & 2) != 0) {
                f12 = imageContainer.width;
            }
            if ((i12 & 4) != 0) {
                f13 = imageContainer.height;
            }
            return imageContainer.copy(str, f12, f13);
        }

        @NotNull
        public final String component1() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1100636520") ? (String) iSurgeon.surgeon$dispatch("1100636520", new Object[]{this}) : this.url;
        }

        public final float component2() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "866565767") ? ((Float) iSurgeon.surgeon$dispatch("866565767", new Object[]{this})).floatValue() : this.width;
        }

        public final float component3() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "866595558") ? ((Float) iSurgeon.surgeon$dispatch("866595558", new Object[]{this})).floatValue() : this.height;
        }

        @NotNull
        public final ImageContainer copy(@JSONField(name = "url") @NotNull String url, @JSONField(name = "width") float width, @JSONField(name = "height") float height) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1870038150")) {
                return (ImageContainer) iSurgeon.surgeon$dispatch("-1870038150", new Object[]{this, url, Float.valueOf(width), Float.valueOf(height)});
            }
            i.f(url, "url");
            return new ImageContainer(url, width, height);
        }

        public boolean equals(@Nullable Object other) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1521110131")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1521110131", new Object[]{this, other})).booleanValue();
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof ImageContainer)) {
                return false;
            }
            ImageContainer imageContainer = (ImageContainer) other;
            return i.a(this.url, imageContainer.url) && Float.compare(this.width, imageContainer.width) == 0 && Float.compare(this.height, imageContainer.height) == 0;
        }

        public final boolean getHasSize() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1293632021")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1293632021", new Object[]{this})).booleanValue();
            }
            return this.width > 0.0f && this.height > 0.0f;
        }

        public final float getHeight() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1951032625") ? ((Float) iSurgeon.surgeon$dispatch("1951032625", new Object[]{this})).floatValue() : this.height;
        }

        @NotNull
        public final String getUrl() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "55082189") ? (String) iSurgeon.surgeon$dispatch("55082189", new Object[]{this}) : this.url;
        }

        public final float getWidth() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1549256404") ? ((Float) iSurgeon.surgeon$dispatch("-1549256404", new Object[]{this})).floatValue() : this.width;
        }

        public int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-255041212") ? ((Integer) iSurgeon.surgeon$dispatch("-255041212", new Object[]{this})).intValue() : Float.floatToIntBits(this.height) + ((Float.floatToIntBits(this.width) + (this.url.hashCode() * 31)) * 31);
        }

        @NotNull
        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1201902400")) {
                return (String) iSurgeon.surgeon$dispatch("1201902400", new Object[]{this});
            }
            return "ImageContainer(url=" + this.url + ", width=" + this.width + ", height=" + this.height + ')';
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public ImageContainer(@JSONField(name = "url") @NotNull String url, @JSONField(name = "width") float f12) {
            this(url, f12, 0.0f, 4, null);
            i.f(url, "url");
        }

        @JvmOverloads
        public ImageContainer(@JSONField(name = "url") @NotNull String url, @JSONField(name = "width") float f12, @JSONField(name = "height") float f13) {
            i.f(url, "url");
            this.url = url;
            this.width = f12;
            this.height = f13;
        }

        public /* synthetic */ ImageContainer(String str, float f12, float f13, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i12 & 2) != 0 ? 0.0f : f12, (i12 & 4) != 0 ? 0.0f : f13);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ(\u0010\n\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0017\u0010\bR\u001d\u0010\u001c\u001a\u0004\u0018\u00010\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u001f\u001a\u0004\u0018\u00010\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u001bR\u0011\u0010\"\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/aliexpress/module/placeorder/biz/pojo/BadgeTag$StyleContainer;", "Ljava/io/Serializable;", "", "backgroundColor", "foregroundColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/aliexpress/module/placeorder/biz/pojo/BadgeTag$StyleContainer;", "toString", "", "hashCode", "()I", "", CyPrCtPickerV2ResultParams.TYPE_OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getBackgroundColor", "getForegroundColor", "backgroundColorInt$delegate", "Lkotlin/e;", "getBackgroundColorInt", "()Ljava/lang/Integer;", "backgroundColorInt", "foregroundColorInt$delegate", "getForegroundColorInt", "foregroundColorInt", "getHasColors", "()Z", "hasColors", "biz-impl_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class StyleContainer implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private final String backgroundColor;

        /* JADX INFO: renamed from: backgroundColorInt$delegate, reason: from kotlin metadata */
        @NotNull
        private final e backgroundColorInt;

        @Nullable
        private final String foregroundColor;

        /* JADX INFO: renamed from: foregroundColorInt$delegate, reason: from kotlin metadata */
        @NotNull
        private final e foregroundColorInt;

        /* JADX WARN: Multi-variable type inference failed */
        @JvmOverloads
        public StyleContainer() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ StyleContainer copy$default(StyleContainer styleContainer, String str, String str2, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                str = styleContainer.backgroundColor;
            }
            if ((i12 & 2) != 0) {
                str2 = styleContainer.foregroundColor;
            }
            return styleContainer.copy(str, str2);
        }

        @Nullable
        public final String component1() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2065450450") ? (String) iSurgeon.surgeon$dispatch("2065450450", new Object[]{this}) : this.backgroundColor;
        }

        @Nullable
        public final String component2() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2018165933") ? (String) iSurgeon.surgeon$dispatch("-2018165933", new Object[]{this}) : this.foregroundColor;
        }

        @NotNull
        public final StyleContainer copy(@JSONField(name = "backgroundColor") @Nullable String backgroundColor, @JSONField(name = "foregroundColor") @Nullable String foregroundColor) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-974472208") ? (StyleContainer) iSurgeon.surgeon$dispatch("-974472208", new Object[]{this, backgroundColor, foregroundColor}) : new StyleContainer(backgroundColor, foregroundColor);
        }

        public boolean equals(@Nullable Object other) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1337837725")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1337837725", new Object[]{this, other})).booleanValue();
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof StyleContainer)) {
                return false;
            }
            StyleContainer styleContainer = (StyleContainer) other;
            return i.a(this.backgroundColor, styleContainer.backgroundColor) && i.a(this.foregroundColor, styleContainer.foregroundColor);
        }

        @Nullable
        public final String getBackgroundColor() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1469655779") ? (String) iSurgeon.surgeon$dispatch("-1469655779", new Object[]{this}) : this.backgroundColor;
        }

        @Nullable
        public final Integer getBackgroundColorInt() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1089214783") ? (Integer) iSurgeon.surgeon$dispatch("1089214783", new Object[]{this}) : (Integer) this.backgroundColorInt.getValue();
        }

        @Nullable
        public final String getForegroundColor() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-905375064") ? (String) iSurgeon.surgeon$dispatch("-905375064", new Object[]{this}) : this.foregroundColor;
        }

        @Nullable
        public final Integer getForegroundColorInt() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "617519434") ? (Integer) iSurgeon.surgeon$dispatch("617519434", new Object[]{this}) : (Integer) this.foregroundColorInt.getValue();
        }

        public final boolean getHasColors() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1371345458")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1371345458", new Object[]{this})).booleanValue();
            }
            return (getBackgroundColorInt() == null || getForegroundColorInt() == null) ? false : true;
        }

        public int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1955114726")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1955114726", new Object[]{this})).intValue();
            }
            String str = this.backgroundColor;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.foregroundColor;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1706587606")) {
                return (String) iSurgeon.surgeon$dispatch("-1706587606", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("StyleContainer(backgroundColor=");
            sb2.append(this.backgroundColor);
            sb2.append(", foregroundColor=");
            return z0.b(sb2, this.foregroundColor, ')');
        }

        /* JADX WARN: Multi-variable type inference failed */
        @JvmOverloads
        public StyleContainer(@JSONField(name = "backgroundColor") @Nullable String str) {
            this(str, null, 2, 0 == true ? 1 : 0);
        }

        @JvmOverloads
        public StyleContainer(@JSONField(name = "backgroundColor") @Nullable String str, @JSONField(name = "foregroundColor") @Nullable String str2) {
            this.backgroundColor = str;
            this.foregroundColor = str2;
            this.backgroundColorInt = f.b(new a<Integer>() { // from class: com.aliexpress.module.placeorder.biz.pojo.BadgeTag$StyleContainer$backgroundColorInt$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kv1.a
                @Nullable
                public final Integer invoke() {
                    Object objM197constructorimpl;
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-1173872439")) {
                        return (Integer) iSurgeon.surgeon$dispatch("-1173872439", new Object[]{this});
                    }
                    try {
                        objM197constructorimpl = Result.m197constructorimpl(Integer.valueOf(Color.parseColor(this.this$0.getBackgroundColor())));
                    } catch (Throwable th2) {
                        objM197constructorimpl = Result.m197constructorimpl(g.a(th2));
                    }
                    if (Result.m203isFailureimpl(objM197constructorimpl)) {
                        objM197constructorimpl = null;
                    }
                    return (Integer) objM197constructorimpl;
                }
            });
            this.foregroundColorInt = f.b(new a<Integer>() { // from class: com.aliexpress.module.placeorder.biz.pojo.BadgeTag$StyleContainer$foregroundColorInt$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kv1.a
                @Nullable
                public final Integer invoke() {
                    Object objM197constructorimpl;
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "1788759828")) {
                        return (Integer) iSurgeon.surgeon$dispatch("1788759828", new Object[]{this});
                    }
                    try {
                        objM197constructorimpl = Result.m197constructorimpl(Integer.valueOf(Color.parseColor(this.this$0.getForegroundColor())));
                    } catch (Throwable th2) {
                        objM197constructorimpl = Result.m197constructorimpl(g.a(th2));
                    }
                    if (Result.m203isFailureimpl(objM197constructorimpl)) {
                        objM197constructorimpl = null;
                    }
                    return (Integer) objM197constructorimpl;
                }
            });
        }

        public /* synthetic */ StyleContainer(String str, String str2, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this((i12 & 1) != 0 ? null : str, (i12 & 2) != 0 ? null : str2);
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u0011\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/aliexpress/module/placeorder/biz/pojo/BadgeTag$TextContainer;", "Ljava/io/Serializable;", "textLeft", "", "textRight", "(Ljava/lang/String;Ljava/lang/String;)V", "analyticText", "getAnalyticText", "()Ljava/lang/String;", "hasText", "", "getHasText", "()Z", "getTextLeft", "getTextRight", "component1", "component2", "copy", "equals", CyPrCtPickerV2ResultParams.TYPE_OTHER, "", "hashCode", "", "toString", "biz-impl_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBadgeTag.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BadgeTag.kt\ncom/aliexpress/module/placeorder/biz/pojo/BadgeTag$TextContainer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,92:1\n1#2:93\n*E\n"})
    public static final /* data */ class TextContainer implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private final String analyticText;

        @Nullable
        private final String textLeft;

        @Nullable
        private final String textRight;

        /* JADX WARN: Multi-variable type inference failed */
        @JvmOverloads
        public TextContainer() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ TextContainer copy$default(TextContainer textContainer, String str, String str2, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                str = textContainer.textLeft;
            }
            if ((i12 & 2) != 0) {
                str2 = textContainer.textRight;
            }
            return textContainer.copy(str, str2);
        }

        @Nullable
        public final String component1() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1578369870") ? (String) iSurgeon.surgeon$dispatch("-1578369870", new Object[]{this}) : this.textLeft;
        }

        @Nullable
        public final String component2() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1367018957") ? (String) iSurgeon.surgeon$dispatch("-1367018957", new Object[]{this}) : this.textRight;
        }

        @NotNull
        public final TextContainer copy(@JSONField(name = "textLeft") @Nullable String textLeft, @JSONField(name = "textRight") @Nullable String textRight) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1124406178") ? (TextContainer) iSurgeon.surgeon$dispatch("1124406178", new Object[]{this, textLeft, textRight}) : new TextContainer(textLeft, textRight);
        }

        public boolean equals(@Nullable Object other) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1106711421")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1106711421", new Object[]{this, other})).booleanValue();
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof TextContainer)) {
                return false;
            }
            TextContainer textContainer = (TextContainer) other;
            return i.a(this.textLeft, textContainer.textLeft) && i.a(this.textRight, textContainer.textRight);
        }

        @Nullable
        public final String getAnalyticText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-732186776") ? (String) iSurgeon.surgeon$dispatch("-732186776", new Object[]{this}) : this.analyticText;
        }

        public final boolean getHasText() {
            String str;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "440187061")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("440187061", new Object[]{this})).booleanValue();
            }
            String str2 = this.textLeft;
            return (str2 != null && (w.E(str2) ^ true)) || ((str = this.textRight) != null && (w.E(str) ^ true));
        }

        @Nullable
        public final String getTextLeft() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1922001250") ? (String) iSurgeon.surgeon$dispatch("1922001250", new Object[]{this}) : this.textLeft;
        }

        @Nullable
        public final String getTextRight() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "125685463") ? (String) iSurgeon.surgeon$dispatch("125685463", new Object[]{this}) : this.textRight;
        }

        public int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1702083014")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1702083014", new Object[]{this})).intValue();
            }
            String str = this.textLeft;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.textRight;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1163360522")) {
                return (String) iSurgeon.surgeon$dispatch("1163360522", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("TextContainer(textLeft=");
            sb2.append(this.textLeft);
            sb2.append(", textRight=");
            return z0.b(sb2, this.textRight, ')');
        }

        /* JADX WARN: Multi-variable type inference failed */
        @JvmOverloads
        public TextContainer(@JSONField(name = "textLeft") @Nullable String str) {
            this(str, null, 2, 0 == true ? 1 : 0);
        }

        @JvmOverloads
        public TextContainer(@JSONField(name = "textLeft") @Nullable String str, @JSONField(name = "textRight") @Nullable String str2) {
            this.textLeft = str;
            this.textRight = str2;
            if (str2 != null && (!w.E(str2)) && str != null && (!w.E(str))) {
                str = ah1.e.a(' ', str, str2);
            } else if (str == null || !(!w.E(str))) {
                str = null;
                if (str2 != null && !w.E(str2)) {
                    str = str2;
                }
            }
            this.analyticText = str;
        }

        public /* synthetic */ TextContainer(String str, String str2, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this((i12 & 1) != 0 ? null : str, (i12 & 2) != 0 ? null : str2);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/aliexpress/module/placeorder/biz/pojo/BadgeTag$ViewType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "TEXT", "IMAGE", "IMAGE_TEXT", "biz-impl_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum ViewType {
        TEXT("TEXT_ONLY"),
        IMAGE("IMAGE"),
        IMAGE_TEXT("IMAGE_WITH_TEXT");


        @NotNull
        private final String value;

        ViewType(String str) {
            this.value = str;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BadgeTag(@JSONField(name = "type") @NotNull String type, @JSONField(name = FolderModelKey.VIEW_TYPE) @NotNull String viewType) {
        this(type, viewType, null, null, null, 28, null);
        i.f(type, "type");
        i.f(viewType, "viewType");
    }

    public static /* synthetic */ BadgeTag copy$default(BadgeTag badgeTag, String str, String str2, TextContainer textContainer, ImageContainer imageContainer, StyleContainer styleContainer, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = badgeTag.type;
        }
        if ((i12 & 2) != 0) {
            str2 = badgeTag.viewType;
        }
        if ((i12 & 4) != 0) {
            textContainer = badgeTag.text;
        }
        if ((i12 & 8) != 0) {
            imageContainer = badgeTag.image;
        }
        if ((i12 & 16) != 0) {
            styleContainer = badgeTag.style;
        }
        StyleContainer styleContainer2 = styleContainer;
        TextContainer textContainer2 = textContainer;
        return badgeTag.copy(str, str2, textContainer2, imageContainer, styleContainer2);
    }

    @NotNull
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1795665954") ? (String) iSurgeon.surgeon$dispatch("1795665954", new Object[]{this}) : this.type;
    }

    @NotNull
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2007016867") ? (String) iSurgeon.surgeon$dispatch("2007016867", new Object[]{this}) : this.viewType;
    }

    @Nullable
    public final TextContainer component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-399474745") ? (TextContainer) iSurgeon.surgeon$dispatch("-399474745", new Object[]{this}) : this.text;
    }

    @Nullable
    public final ImageContainer component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2057281196") ? (ImageContainer) iSurgeon.surgeon$dispatch("-2057281196", new Object[]{this}) : this.image;
    }

    @Nullable
    public final StyleContainer component5() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-257670455") ? (StyleContainer) iSurgeon.surgeon$dispatch("-257670455", new Object[]{this}) : this.style;
    }

    @NotNull
    public final BadgeTag copy(@JSONField(name = "type") @NotNull String type, @JSONField(name = FolderModelKey.VIEW_TYPE) @NotNull String viewType, @JSONField(name = "text") @Nullable TextContainer text, @JSONField(name = "image") @Nullable ImageContainer image, @JSONField(name = "style") @Nullable StyleContainer style) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2141315295")) {
            return (BadgeTag) iSurgeon.surgeon$dispatch("2141315295", new Object[]{this, type, viewType, text, image, style});
        }
        i.f(type, "type");
        i.f(viewType, "viewType");
        return new BadgeTag(type, viewType, text, image, style);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-678990061")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-678990061", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof BadgeTag)) {
            return false;
        }
        BadgeTag badgeTag = (BadgeTag) other;
        return i.a(this.type, badgeTag.type) && i.a(this.viewType, badgeTag.viewType) && i.a(this.text, badgeTag.text) && i.a(this.image, badgeTag.image) && i.a(this.style, badgeTag.style);
    }

    @Nullable
    public final ImageContainer getImage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "751003782") ? (ImageContainer) iSurgeon.surgeon$dispatch("751003782", new Object[]{this}) : this.image;
    }

    @Nullable
    public final StyleContainer getStyle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2143251142") ? (StyleContainer) iSurgeon.surgeon$dispatch("2143251142", new Object[]{this}) : this.style;
    }

    @Nullable
    public final TextContainer getText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "614188014") ? (TextContainer) iSurgeon.surgeon$dispatch("614188014", new Object[]{this}) : this.text;
    }

    @NotNull
    public final String getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "595471064") ? (String) iSurgeon.surgeon$dispatch("595471064", new Object[]{this}) : this.type;
    }

    @NotNull
    public final String getViewType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "762284317") ? (String) iSurgeon.surgeon$dispatch("762284317", new Object[]{this}) : this.viewType;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1610737866")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1610737866", new Object[]{this})).intValue();
        }
        int iA = d1.a(this.type.hashCode() * 31, 31, this.viewType);
        TextContainer textContainer = this.text;
        int iHashCode = (iA + (textContainer == null ? 0 : textContainer.hashCode())) * 31;
        ImageContainer imageContainer = this.image;
        int iHashCode2 = (iHashCode + (imageContainer == null ? 0 : imageContainer.hashCode())) * 31;
        StyleContainer styleContainer = this.style;
        return iHashCode2 + (styleContainer != null ? styleContainer.hashCode() : 0);
    }

    public final boolean isImage() {
        ImageContainer imageContainer;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1798685835")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1798685835", new Object[]{this})).booleanValue();
        }
        return i.a(this.viewType, ViewType.IMAGE.getValue()) && (imageContainer = this.image) != null && imageContainer.getHasSize() && this.text == null;
    }

    public final boolean isImageText() {
        TextContainer textContainer;
        ImageContainer imageContainer;
        StyleContainer styleContainer;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "439063326")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("439063326", new Object[]{this})).booleanValue();
        }
        return i.a(this.viewType, ViewType.IMAGE_TEXT.getValue()) && (textContainer = this.text) != null && textContainer.getHasText() && (imageContainer = this.image) != null && imageContainer.getHasSize() && (styleContainer = this.style) != null && styleContainer.getHasColors();
    }

    public final boolean isText() {
        TextContainer textContainer;
        StyleContainer styleContainer;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-916498113")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-916498113", new Object[]{this})).booleanValue();
        }
        return i.a(this.viewType, ViewType.TEXT.getValue()) && (textContainer = this.text) != null && textContainer.getHasText() && (styleContainer = this.style) != null && styleContainer.getHasColors() && this.image == null;
    }

    public final boolean isValid() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1237012042")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1237012042", new Object[]{this})).booleanValue();
        }
        return isImage() || isText() || isImageText();
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1537820794")) {
            return (String) iSurgeon.surgeon$dispatch("1537820794", new Object[]{this});
        }
        return "BadgeTag(type=" + this.type + ", viewType=" + this.viewType + ", text=" + this.text + ", image=" + this.image + ", style=" + this.style + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BadgeTag(@JSONField(name = "type") @NotNull String type, @JSONField(name = FolderModelKey.VIEW_TYPE) @NotNull String viewType, @JSONField(name = "text") @Nullable TextContainer textContainer) {
        this(type, viewType, textContainer, null, null, 24, null);
        i.f(type, "type");
        i.f(viewType, "viewType");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BadgeTag(@JSONField(name = "type") @NotNull String type, @JSONField(name = FolderModelKey.VIEW_TYPE) @NotNull String viewType, @JSONField(name = "text") @Nullable TextContainer textContainer, @JSONField(name = "image") @Nullable ImageContainer imageContainer) {
        this(type, viewType, textContainer, imageContainer, null, 16, null);
        i.f(type, "type");
        i.f(viewType, "viewType");
    }

    @JvmOverloads
    public BadgeTag(@JSONField(name = "type") @NotNull String type, @JSONField(name = FolderModelKey.VIEW_TYPE) @NotNull String viewType, @JSONField(name = "text") @Nullable TextContainer textContainer, @JSONField(name = "image") @Nullable ImageContainer imageContainer, @JSONField(name = "style") @Nullable StyleContainer styleContainer) {
        i.f(type, "type");
        i.f(viewType, "viewType");
        this.type = type;
        this.viewType = viewType;
        this.text = textContainer;
        this.image = imageContainer;
        this.style = styleContainer;
    }

    public /* synthetic */ BadgeTag(String str, String str2, TextContainer textContainer, ImageContainer imageContainer, StyleContainer styleContainer, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i12 & 4) != 0 ? null : textContainer, (i12 & 8) != 0 ? null : imageContainer, (i12 & 16) != 0 ? null : styleContainer);
    }
}
