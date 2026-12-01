package com.aliexpress.android.aeflash.command;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import av.f;
import av.g;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.reach.TRTrack;
import com.aliexpress.android.aeflash.utils.e;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.i0;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u0003R$\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u001d\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010!\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b \u0010\u001c¨\u0006\""}, d2 = {"Lcom/aliexpress/android/aeflash/command/CommandDialogActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onClick", "(Landroid/view/View;)V", "executeCommand", "Lav/g;", "a", "Lav/g;", "getCommand", "()Lav/g;", "setCommand", "(Lav/g;)V", "command", InitSecurityBridge.BLANK_STRING, "b", "Ljava/lang/String;", "getCommandString", "()Ljava/lang/String;", "setCommandString", "(Ljava/lang/String;)V", "commandString", "c", "getConfirmContent", "setConfirmContent", "confirmContent", "ae-sre-flash_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CommandDialogActivity extends AppCompatActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public g command;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public String commandString;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public String confirmContent;

    public final void executeCommand() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1162486017")) {
            iSurgeon.surgeon$dispatch("-1162486017", new Object[]{this});
            return;
        }
        try {
            g gVar = this.command;
            if (gVar == null) {
                return;
            }
            gVar.execute();
        } catch (Exception e) {
            e.a.a("CommandDialogActivity", " on execute command: ", e);
        }
    }

    @Nullable
    public final g getCommand() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1574204423") ? (g) iSurgeon.surgeon$dispatch("-1574204423", new Object[]{this}) : this.command;
    }

    @Nullable
    public final String getCommandString() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1773843697") ? (String) iSurgeon.surgeon$dispatch("1773843697", new Object[]{this}) : this.commandString;
    }

    @Nullable
    public final String getConfirmContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1063388218") ? (String) iSurgeon.surgeon$dispatch("1063388218", new Object[]{this}) : this.confirmContent;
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
    public final void onClick(@Nullable View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1302749894")) {
            iSurgeon.surgeon$dispatch("1302749894", new Object[]{this, view});
            return;
        }
        if (view == null) {
            return;
        }
        int id = view.getId();
        if (id == 2131362404) {
            executeCommand();
            TRTrack.onCommitEvent(TRTrack.EVENT_REMINDER_YES, i0.k(new Pair[]{new Pair("cmdString", getCommandString())}));
            finish();
        } else if (id == 2131362396) {
            TRTrack.onCommitEvent(TRTrack.EVENT_REMINDER_NO, i0.k(new Pair[]{new Pair("cmdString", getCommandString())}));
            finish();
        }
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
    public void onCreate(@Nullable Bundle savedInstanceState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1641667750")) {
            iSurgeon.surgeon$dispatch("-1641667750", new Object[]{this, savedInstanceState});
            return;
        }
        super/*androidx.fragment.app.FragmentActivity*/.onCreate(savedInstanceState);
        setContentView(2131558489);
        String stringExtra = getIntent().getStringExtra("cmd_data");
        if (!TextUtils.isEmpty(stringExtra)) {
            JSONObject jSONObject = new JSONObject(stringExtra);
            String string = jSONObject.has("commandName") ? jSONObject.getString("commandName") : null;
            JSONObject jSONObject2 = jSONObject.has("args") ? jSONObject.getJSONObject("args") : null;
            if (string != null) {
                setCommand(f.a.a(string, jSONObject2));
                if (jSONObject.has("confirmContent")) {
                    setConfirmContent(jSONObject.getString("confirmContent"));
                    ((AppCompatTextView) findViewById(2131367280)).setText(getConfirmContent());
                }
            }
        }
        TRTrack.onCommitEvent(TRTrack.EVENT_REMINDER_SHOW, i0.k(new Pair[]{new Pair("cmdString", stringExtra)}));
    }

    public final void setCommand(@Nullable g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-80169027")) {
            iSurgeon.surgeon$dispatch("-80169027", new Object[]{this, gVar});
        } else {
            this.command = gVar;
        }
    }

    public final void setCommandString(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1580883365")) {
            iSurgeon.surgeon$dispatch("1580883365", new Object[]{this, str});
        } else {
            this.commandString = str;
        }
    }

    public final void setConfirmContent(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-511810332")) {
            iSurgeon.surgeon$dispatch("-511810332", new Object[]{this, str});
        } else {
            this.confirmContent = str;
        }
    }
}
