package com.aliexpress.android.aeaicart.types.beans;

import aa0.z0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0086\b\u0018\u0000 \"2\u00020\u0001:\u0001#B'\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ0\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0010\u0010\rJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\n\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001c\u0010\n\"\u0004\b\u001d\u0010\u001bR$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u001f\u0010\r\"\u0004\b \u0010!¨\u0006$"}, d2 = {"Lcom/aliexpress/android/aeaicart/types/beans/Checkbox;", "Ljava/io/Serializable;", InitSecurityBridge.BLANK_STRING, "enable", "selected", InitSecurityBridge.BLANK_STRING, "tip", "<init>", "(ZZLjava/lang/String;)V", "component1", "()Z", "component2", "component3", "()Ljava/lang/String;", "copy", "(ZZLjava/lang/String;)Lcom/aliexpress/android/aeaicart/types/beans/Checkbox;", "toString", InitSecurityBridge.BLANK_STRING, "hashCode", "()I", InitSecurityBridge.BLANK_STRING, CyPrCtPickerV2ResultParams.TYPE_OTHER, "equals", "(Ljava/lang/Object;)Z", "Z", "getEnable", "setEnable", "(Z)V", "getSelected", "setSelected", "Ljava/lang/String;", "getTip", "setTip", "(Ljava/lang/String;)V", "Companion", "a", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class Checkbox implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    private boolean enable;
    private boolean selected;

    @Nullable
    private String tip;

    /* JADX INFO: renamed from: com.aliexpress.android.aeaicart.types.beans.Checkbox$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final Checkbox a(@Nullable JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1428948341")) {
                return (Checkbox) iSurgeon.surgeon$dispatch("-1428948341", new Object[]{this, jSONObject});
            }
            if (jSONObject == null) {
                return null;
            }
            Checkbox checkbox = new Checkbox(false, false, null, 7, null);
            Boolean bool = jSONObject.getBoolean("enable");
            checkbox.setEnable(bool != null ? bool.booleanValue() : true);
            Boolean bool2 = jSONObject.getBoolean("selected");
            checkbox.setSelected(bool2 != null ? bool2.booleanValue() : false);
            checkbox.setTip(jSONObject.getString("tip"));
            return checkbox;
        }
    }

    public Checkbox() {
        this(false, false, null, 7, null);
    }

    public static /* synthetic */ Checkbox copy$default(Checkbox checkbox, boolean z, boolean z2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = checkbox.enable;
        }
        if ((i & 2) != 0) {
            z2 = checkbox.selected;
        }
        if ((i & 4) != 0) {
            str = checkbox.tip;
        }
        return checkbox.copy(z, z2, str);
    }

    public final boolean component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-233552003") ? ((Boolean) iSurgeon.surgeon$dispatch("-233552003", new Object[]{this})).booleanValue() : this.enable;
    }

    public final boolean component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-233522212") ? ((Boolean) iSurgeon.surgeon$dispatch("-233522212", new Object[]{this})).booleanValue() : this.selected;
    }

    @Nullable
    public final String component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1182639799") ? (String) iSurgeon.surgeon$dispatch("-1182639799", new Object[]{this}) : this.tip;
    }

    @NotNull
    public final Checkbox copy(@JSONField(name = "enable") boolean enable, @JSONField(name = "selected") boolean selected, @JSONField(name = "toastText") @Nullable String tip) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-808456662") ? (Checkbox) iSurgeon.surgeon$dispatch("-808456662", new Object[]{this, Boolean.valueOf(enable), Boolean.valueOf(selected), tip}) : new Checkbox(enable, selected, tip);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-910497010")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-910497010", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof Checkbox)) {
            return false;
        }
        Checkbox checkbox = (Checkbox) other;
        return this.enable == checkbox.enable && this.selected == checkbox.selected && i.a(this.tip, checkbox.tip);
    }

    public final boolean getEnable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-703858168") ? ((Boolean) iSurgeon.surgeon$dispatch("-703858168", new Object[]{this})).booleanValue() : this.enable;
    }

    public final boolean getSelected() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-395509392") ? ((Boolean) iSurgeon.surgeon$dispatch("-395509392", new Object[]{this})).booleanValue() : this.selected;
    }

    @Nullable
    public final String getTip() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1794343336") ? (String) iSurgeon.surgeon$dispatch("-1794343336", new Object[]{this}) : this.tip;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public int hashCode() {
        ?? r2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1567275717")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1567275717", new Object[]{this})).intValue();
        }
        boolean z = this.enable;
        if (z) {
            r2 = z;
            r2 = 1;
        }
        r2 = z;
        int i = r2 * 31;
        boolean z2 = this.selected;
        int i2 = (i + (z2 ? 1 : z2)) * 31;
        String str = this.tip;
        return i2 + (str != null ? str.hashCode() : 0);
    }

    public final void setEnable(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "429410140")) {
            iSurgeon.surgeon$dispatch("429410140", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.enable = z;
        }
    }

    public final void setSelected(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1534908916")) {
            iSurgeon.surgeon$dispatch("1534908916", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.selected = z;
        }
    }

    public final void setTip(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1628479518")) {
            iSurgeon.surgeon$dispatch("1628479518", new Object[]{this, str});
        } else {
            this.tip = str;
        }
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1343927329")) {
            return (String) iSurgeon.surgeon$dispatch("-1343927329", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("Checkbox(enable=");
        sb.append(this.enable);
        sb.append(", selected=");
        sb.append(this.selected);
        sb.append(", tip=");
        return z0.b(sb, this.tip, ')');
    }

    public Checkbox(@JSONField(name = "enable") boolean z, @JSONField(name = "selected") boolean z2, @JSONField(name = "toastText") @Nullable String str) {
        this.enable = z;
        this.selected = z2;
        this.tip = str;
    }

    public /* synthetic */ Checkbox(boolean z, boolean z2, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? null : str);
    }
}
