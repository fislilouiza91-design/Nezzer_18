package com.aliexpress.module.message.service.widgets;

import android.content.Context;
import android.graphics.ColorFilter;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0018\b&\u0018\u00002\u00020\u0001:\u0003,-.B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H$¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH$¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H&¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00002\b\b\u0001\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\u00020\u00002\b\b\u0001\u0010\u001b\u001a\u00020\u0017H&¢\u0006\u0004\b\u001c\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u000f8\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\u001f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010!\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R$\u0010'\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b$\u0010%\"\u0004\b&\u0010\nR$\u0010+\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b(\u0010)\"\u0004\b*\u0010\u000e¨\u0006/"}, d2 = {"Lcom/aliexpress/module/message/service/widgets/MsgRemindView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/aliexpress/module/message/service/widgets/MsgRemindView$RemindMode;", "remindMode", "Lkotlin/l;", "handleRemindModeChanged", "(Lcom/aliexpress/module/message/service/widgets/MsgRemindView$RemindMode;)V", "Lcom/aliexpress/module/message/service/widgets/MsgRemindView$IconType;", "iconType", "handleIconTypeChanged", "(Lcom/aliexpress/module/message/service/widgets/MsgRemindView$IconType;)V", "Lcom/aliexpress/module/message/service/widgets/MsgRemindView$OnClickPreHandler;", "handler", "setOnClickPreHandler", "(Lcom/aliexpress/module/message/service/widgets/MsgRemindView$OnClickPreHandler;)V", "Landroid/graphics/ColorFilter;", "cf", "setMsgIconColorFilter", "(Landroid/graphics/ColorFilter;)V", "", "badgeColor", "setBadgeViewColor", "(I)Lcom/aliexpress/module/message/service/widgets/MsgRemindView;", "textColor", "setBadgeTextColor", "onClickPreHandler", "Lcom/aliexpress/module/message/service/widgets/MsgRemindView$OnClickPreHandler;", "mUIRemindMode", "Lcom/aliexpress/module/message/service/widgets/MsgRemindView$RemindMode;", "mUIIconType", "Lcom/aliexpress/module/message/service/widgets/MsgRemindView$IconType;", "value", "getUiRemindMode", "()Lcom/aliexpress/module/message/service/widgets/MsgRemindView$RemindMode;", "setUiRemindMode", "uiRemindMode", "getUiIconType", "()Lcom/aliexpress/module/message/service/widgets/MsgRemindView$IconType;", "setUiIconType", "uiIconType", "IconType", "OnClickPreHandler", "RemindMode", "m-message-service_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class MsgRemindView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private IconType mUIIconType;

    @NotNull
    private RemindMode mUIRemindMode;

    @JvmField
    @Nullable
    protected OnClickPreHandler onClickPreHandler;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/aliexpress/module/message/service/widgets/MsgRemindView$IconType;", "", "(Ljava/lang/String;I)V", "BUBBLE", "BELL", "BELL_V2", "m-message-service_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum IconType {
        BUBBLE,
        BELL,
        BELL_V2
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/aliexpress/module/message/service/widgets/MsgRemindView$OnClickPreHandler;", "", "onHandleClick", "", "m-message-service_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface OnClickPreHandler {
        boolean onHandleClick();
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/module/message/service/widgets/MsgRemindView$RemindMode;", "", "(Ljava/lang/String;I)V", "DEFAULT", "RED_DOT", "m-message-service_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum RemindMode {
        DEFAULT,
        RED_DOT
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsgRemindView(@NotNull Context context) {
        super(context);
        i.f(context, "context");
        this.mUIRemindMode = RemindMode.DEFAULT;
        this.mUIIconType = IconType.BUBBLE;
    }

    @NotNull
    public final IconType getUiIconType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1832509025") ? (IconType) iSurgeon.surgeon$dispatch("1832509025", new Object[]{this}) : this.mUIIconType;
    }

    @NotNull
    public final RemindMode getUiRemindMode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "222723201") ? (RemindMode) iSurgeon.surgeon$dispatch("222723201", new Object[]{this}) : this.mUIRemindMode;
    }

    public abstract void handleIconTypeChanged(@NotNull IconType iconType);

    public abstract void handleRemindModeChanged(@NotNull RemindMode remindMode);

    @NotNull
    public abstract MsgRemindView setBadgeTextColor(@ColorInt int textColor);

    @NotNull
    public abstract MsgRemindView setBadgeViewColor(@ColorInt int badgeColor);

    public abstract void setMsgIconColorFilter(@Nullable ColorFilter cf2);

    public final void setOnClickPreHandler(@Nullable OnClickPreHandler handler) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-374561373")) {
            iSurgeon.surgeon$dispatch("-374561373", new Object[]{this, handler});
        } else {
            this.onClickPreHandler = handler;
        }
    }

    public final void setUiIconType(@NotNull IconType value) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "31421763")) {
            iSurgeon.surgeon$dispatch("31421763", new Object[]{this, value});
            return;
        }
        i.f(value, "value");
        if (value != this.mUIIconType) {
            this.mUIIconType = value;
            handleIconTypeChanged(value);
        }
    }

    public final void setUiRemindMode(@NotNull RemindMode value) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "760821657")) {
            iSurgeon.surgeon$dispatch("760821657", new Object[]{this, value});
            return;
        }
        i.f(value, "value");
        if (value != this.mUIRemindMode) {
            this.mUIRemindMode = value;
            handleRemindModeChanged(value);
        }
    }
}
