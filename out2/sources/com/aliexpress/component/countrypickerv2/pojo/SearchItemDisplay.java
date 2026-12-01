package com.aliexpress.component.countrypickerv2.pojo;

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
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001\fB\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\r"}, d2 = {"Lcom/aliexpress/component/countrypickerv2/pojo/SearchItemDisplay;", "Ljava/io/Serializable;", "()V", "content", InitSecurityBridge.BLANK_STRING, "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "type", "getType", "setType", "TypeEnum", "library_release"}, k = 1, mv = {1, 1, 15})
public final class SearchItemDisplay implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String content;

    @Nullable
    private String type;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, d2 = {"Lcom/aliexpress/component/countrypickerv2/pojo/SearchItemDisplay$TypeEnum;", InitSecurityBridge.BLANK_STRING, "type", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "BOLD", "NORMAL", "Companion", "library_release"}, k = 1, mv = {1, 1, 15})
    public enum TypeEnum {
        BOLD("bold"),
        NORMAL(CyPrCtPickerV2ResultParams.TYPE_NORMAL);


        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final String type;

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\u0007"}, d2 = {"Lcom/aliexpress/component/countrypickerv2/pojo/SearchItemDisplay$TypeEnum$Companion;", InitSecurityBridge.BLANK_STRING, "()V", "fromTypeString", "Lcom/aliexpress/component/countrypickerv2/pojo/SearchItemDisplay$TypeEnum;", "type", InitSecurityBridge.BLANK_STRING, "library_release"}, k = 1, mv = {1, 1, 15})
        public static final class Companion {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            private Companion() {
            }

            @NotNull
            public final TypeEnum fromTypeString(@Nullable String type) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "594832661")) {
                    return (TypeEnum) iSurgeon.surgeon$dispatch("594832661", new Object[]{this, type});
                }
                TypeEnum typeEnum = TypeEnum.BOLD;
                return i.a(typeEnum.getType(), type) ? typeEnum : TypeEnum.NORMAL;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        TypeEnum(String str) {
            this.type = str;
        }

        @NotNull
        public final String getType() {
            return this.type;
        }
    }

    @Nullable
    public final String getContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1807533590") ? (String) iSurgeon.surgeon$dispatch("-1807533590", new Object[]{this}) : this.content;
    }

    @Nullable
    public final String getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-430737505") ? (String) iSurgeon.surgeon$dispatch("-430737505", new Object[]{this}) : this.type;
    }

    public final void setContent(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1815220020")) {
            iSurgeon.surgeon$dispatch("-1815220020", new Object[]{this, str});
        } else {
            this.content = str;
        }
    }

    public final void setType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-760717537")) {
            iSurgeon.surgeon$dispatch("-760717537", new Object[]{this, str});
        } else {
            this.type = str;
        }
    }
}
