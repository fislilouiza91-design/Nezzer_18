package com.lazada.msg.ui.component.conversationlist.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.os.w;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.accs.common.Constants;
import com.taobao.message.common.code.Code;
import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 $2\u00020\u0001:\u0001$B\u0091\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015B\u0011\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0014\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001fR\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010 R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010!R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010!R\u0014\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010 R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010!R\u0014\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\"R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001fR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001fR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010!R\u0014\u0010\u0011\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010 R\u001c\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010#¨\u0006%"}, d2 = {"Lcom/lazada/msg/ui/component/conversationlist/model/OfficialTabItem;", "Landroid/os/Parcelable;", "Lcom/taobao/message/common/code/Code;", "code", "sessionCode", "", OfficialTabModelKey.SESSION_TYPE, "", "title", OfficialTabModelKey.PUBLIC_ACCOUNT_ID, "publicAccountType", OfficialTabModelKey.SUBSCRIBE_LEVEL, "", "isSubscribeBindPush", "parentCode", "parentSessionCode", "parentPublicAccountId", "parentPublicAccountType", "", "subTabs", "<init>", "(Lcom/taobao/message/common/code/Code;Lcom/taobao/message/common/code/Code;ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;ZLcom/taobao/message/common/code/Code;Lcom/taobao/message/common/code/Code;Ljava/lang/String;ILjava/util/List;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", Constants.KEY_FLAGS, "Lkotlin/l;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "Lcom/taobao/message/common/code/Code;", "I", "Ljava/lang/String;", "Z", "Ljava/util/List;", "CREATOR", "msg-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class OfficialTabItem implements Parcelable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    public final Code code;

    @JvmField
    public final boolean isSubscribeBindPush;

    @JvmField
    @Nullable
    public final Code parentCode;

    @JvmField
    @Nullable
    public final String parentPublicAccountId;

    @JvmField
    public final int parentPublicAccountType;

    @JvmField
    @Nullable
    public final Code parentSessionCode;

    @JvmField
    @Nullable
    public final String publicAccountId;

    @JvmField
    public final int publicAccountType;

    @JvmField
    @NotNull
    public final Code sessionCode;

    @JvmField
    public final int sessionType;

    @JvmField
    @Nullable
    public final List<OfficialTabItem> subTabs;

    @JvmField
    @Nullable
    public final String subscribeLevel;

    @JvmField
    @NotNull
    public final String title;

    /* JADX INFO: renamed from: com.lazada.msg.ui.component.conversationlist.model.OfficialTabItem$CREATOR, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/lazada/msg/ui/component/conversationlist/model/OfficialTabItem$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/lazada/msg/ui/component/conversationlist/model/OfficialTabItem;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/lazada/msg/ui/component/conversationlist/model/OfficialTabItem;", "msg-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<OfficialTabItem> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public OfficialTabItem createFromParcel(@NotNull Parcel parcel) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1617676420")) {
                return (OfficialTabItem) iSurgeon.surgeon$dispatch("1617676420", new Object[]{this, parcel});
            }
            i.f(parcel, "parcel");
            return new OfficialTabItem(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public OfficialTabItem[] newArray(int size) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1461304491") ? (OfficialTabItem[]) iSurgeon.surgeon$dispatch("-1461304491", new Object[]{this, Integer.valueOf(size)}) : new OfficialTabItem[size];
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OfficialTabItem(@NotNull Code code, @NotNull Code sessionCode, int i12, @NotNull String title, @Nullable String str, int i13) {
        this(code, sessionCode, i12, title, str, i13, null, false, null, null, null, 0, null, 8128, null);
        i.f(code, "code");
        i.f(sessionCode, "sessionCode");
        i.f(title, "title");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-442122255")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-442122255", new Object[]{this})).intValue();
        }
        return 0;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1670530298")) {
            iSurgeon.surgeon$dispatch("1670530298", new Object[]{this, parcel, Integer.valueOf(flags)});
            return;
        }
        i.f(parcel, "parcel");
        parcel.writeSerializable(this.code);
        parcel.writeSerializable(this.sessionCode);
        parcel.writeInt(this.sessionType);
        parcel.writeString(this.title);
        parcel.writeString(this.publicAccountId);
        parcel.writeInt(this.publicAccountType);
        parcel.writeString(this.subscribeLevel);
        parcel.writeInt(this.isSubscribeBindPush ? 1 : 0);
        parcel.writeSerializable(this.parentCode);
        parcel.writeSerializable(this.parentSessionCode);
        parcel.writeString(this.parentPublicAccountId);
        parcel.writeInt(this.parentPublicAccountType);
        parcel.writeTypedList(this.subTabs);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OfficialTabItem(@NotNull Code code, @NotNull Code sessionCode, int i12, @NotNull String title, @Nullable String str, int i13, @Nullable String str2) {
        this(code, sessionCode, i12, title, str, i13, str2, false, null, null, null, 0, null, 8064, null);
        i.f(code, "code");
        i.f(sessionCode, "sessionCode");
        i.f(title, "title");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OfficialTabItem(@NotNull Code code, @NotNull Code sessionCode, int i12, @NotNull String title, @Nullable String str, int i13, @Nullable String str2, boolean z12) {
        this(code, sessionCode, i12, title, str, i13, str2, z12, null, null, null, 0, null, 7936, null);
        i.f(code, "code");
        i.f(sessionCode, "sessionCode");
        i.f(title, "title");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OfficialTabItem(@NotNull Code code, @NotNull Code sessionCode, int i12, @NotNull String title, @Nullable String str, int i13, @Nullable String str2, boolean z12, @Nullable Code code2) {
        this(code, sessionCode, i12, title, str, i13, str2, z12, code2, null, null, 0, null, 7680, null);
        i.f(code, "code");
        i.f(sessionCode, "sessionCode");
        i.f(title, "title");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OfficialTabItem(@NotNull Code code, @NotNull Code sessionCode, int i12, @NotNull String title, @Nullable String str, int i13, @Nullable String str2, boolean z12, @Nullable Code code2, @Nullable Code code3) {
        this(code, sessionCode, i12, title, str, i13, str2, z12, code2, code3, null, 0, null, 7168, null);
        i.f(code, "code");
        i.f(sessionCode, "sessionCode");
        i.f(title, "title");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OfficialTabItem(@NotNull Code code, @NotNull Code sessionCode, int i12, @NotNull String title, @Nullable String str, int i13, @Nullable String str2, boolean z12, @Nullable Code code2, @Nullable Code code3, @Nullable String str3) {
        this(code, sessionCode, i12, title, str, i13, str2, z12, code2, code3, str3, 0, null, 6144, null);
        i.f(code, "code");
        i.f(sessionCode, "sessionCode");
        i.f(title, "title");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OfficialTabItem(@NotNull Code code, @NotNull Code sessionCode, int i12, @NotNull String title, @Nullable String str, int i13, @Nullable String str2, boolean z12, @Nullable Code code2, @Nullable Code code3, @Nullable String str3, int i14) {
        this(code, sessionCode, i12, title, str, i13, str2, z12, code2, code3, str3, i14, null, 4096, null);
        i.f(code, "code");
        i.f(sessionCode, "sessionCode");
        i.f(title, "title");
    }

    @JvmOverloads
    public OfficialTabItem(@NotNull Code code, @NotNull Code sessionCode, int i12, @NotNull String title, @Nullable String str, int i13, @Nullable String str2, boolean z12, @Nullable Code code2, @Nullable Code code3, @Nullable String str3, int i14, @Nullable List<OfficialTabItem> list) {
        i.f(code, "code");
        i.f(sessionCode, "sessionCode");
        i.f(title, "title");
        this.code = code;
        this.sessionCode = sessionCode;
        this.sessionType = i12;
        this.title = title;
        this.publicAccountId = str;
        this.publicAccountType = i13;
        this.subscribeLevel = str2;
        this.isSubscribeBindPush = z12;
        this.parentCode = code2;
        this.parentSessionCode = code3;
        this.parentPublicAccountId = str3;
        this.parentPublicAccountType = i14;
        this.subTabs = list;
    }

    public /* synthetic */ OfficialTabItem(Code code, Code code2, int i12, String str, String str2, int i13, String str3, boolean z12, Code code3, Code code4, String str4, int i14, List list, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(code, code2, i12, str, str2, i13, (i15 & 64) != 0 ? null : str3, (i15 & 128) != 0 ? false : z12, (i15 & 256) != 0 ? null : code3, (i15 & 512) != 0 ? null : code4, (i15 & 1024) != 0 ? null : str4, (i15 & 2048) != 0 ? 0 : i14, (i15 & 4096) != 0 ? null : list);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public OfficialTabItem(@NotNull Parcel parcel) {
        i.f(parcel, "parcel");
        Code code = (Code) w.a(parcel, Code.class.getClassLoader());
        Code code2 = code == null ? new Code("") : code;
        Code code3 = (Code) w.a(parcel, Code.class.getClassLoader());
        Code code4 = code3 == null ? new Code("") : code3;
        int i12 = parcel.readInt();
        String string = parcel.readString();
        String str = string == null ? "" : string;
        String string2 = parcel.readString();
        int i13 = parcel.readInt();
        String string3 = parcel.readString();
        boolean z12 = parcel.readInt() != 0;
        Code code5 = (Code) w.a(parcel, Code.class.getClassLoader());
        Code code6 = (Code) w.a(parcel, Code.class.getClassLoader());
        this(code2, code4, i12, str, string2, i13, string3, z12, code5, code6 == null ? new Code("") : code6, parcel.readString(), parcel.readInt(), parcel.createTypedArrayList(INSTANCE));
    }
}
