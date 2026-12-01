package nw0;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import com.alibaba.felin.optional.dialog.MaterialDialog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.feedback.service.R;
import java.text.MessageFormat;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.s;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final d f63424a = new d();

    public static final class a implements TextWatcher {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Ref$BooleanRef f63425a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ TextView f63426b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ mw0.a f63427c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ EditText f63428d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Context f63429e;

        public a(Ref$BooleanRef ref$BooleanRef, TextView textView, mw0.a aVar, EditText editText, Context context) {
            this.f63425a = ref$BooleanRef;
            this.f63426b = textView;
            this.f63427c = aVar;
            this.f63428d = editText;
            this.f63429e = context;
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(@Nullable Editable editable) {
            TextView textView = this.f63426b;
            Ref$BooleanRef ref$BooleanRef = this.f63425a;
            mw0.a aVar = this.f63427c;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "354365808")) {
                iSurgeon.surgeon$dispatch("354365808", new Object[]{this, editable});
                return;
            }
            try {
                if (ref$BooleanRef.element) {
                    return;
                }
                String string = w.X(String.valueOf(editable)).toString();
                if (string.length() > 0) {
                    textView.setVisibility(8);
                    int iL = aVar.l();
                    int iM = aVar.m();
                    EditText editText = this.f63428d;
                    if (iL < iM) {
                        ref$BooleanRef.element = true;
                        editText.setText(String.valueOf(aVar.m()));
                        editText.setSelection(editText.getText().length());
                        ref$BooleanRef.element = false;
                        return;
                    }
                    if (Integer.parseInt(string) > aVar.l()) {
                        ref$BooleanRef.element = true;
                        editText.setText(String.valueOf(aVar.l()));
                        editText.setSelection(editText.getText().length());
                        ref$BooleanRef.element = false;
                        textView.setVisibility(0);
                        textView.setText(MessageFormat.format(this.f63429e.getResources().getString(2131890326), Integer.valueOf(aVar.l())));
                        return;
                    }
                    if (Integer.parseInt(string) < aVar.m()) {
                        ref$BooleanRef.element = true;
                        editText.setText(String.valueOf(aVar.m()));
                        editText.setSelection(editText.getText().length());
                        ref$BooleanRef.element = false;
                    }
                }
            } catch (Exception unused) {
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(@Nullable CharSequence charSequence, int i12, int i13, int i14) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2141974739")) {
                iSurgeon.surgeon$dispatch("2141974739", new Object[]{this, charSequence, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
            }
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(@Nullable CharSequence charSequence, int i12, int i13, int i14) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-864221453")) {
                iSurgeon.surgeon$dispatch("-864221453", new Object[]{this, charSequence, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
            }
        }
    }

    public static void a(DialogInterface dialogInterface, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1603604023")) {
            iSurgeon.surgeon$dispatch("1603604023", new Object[]{dialogInterface, Integer.valueOf(i12)});
            return;
        }
        if (dialogInterface != null) {
            try {
                dialogInterface.dismiss();
                Result.m197constructorimpl(l.f58020a);
            } catch (Throwable th2) {
                Result.m197constructorimpl(g.a(th2));
            }
        }
    }

    public static void b(EditText editText, mw0.a.InterfaceC0782a callback, mw0.a vm2, int i12, Context context, DialogInterface dialogInterface, int i13) {
        String string;
        String string2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1682398564")) {
            iSurgeon.surgeon$dispatch("-1682398564", new Object[]{editText, callback, vm2, Integer.valueOf(i12), context, dialogInterface, Integer.valueOf(i13)});
            return;
        }
        i.f(callback, "$callback");
        i.f(vm2, "$vm");
        if (dialogInterface != null) {
            try {
                Editable text = editText.getText();
                Integer numH = (text == null || (string = text.toString()) == null || (string2 = w.X(string).toString()) == null) ? null : s.h(string2);
                if (numH != null) {
                    callback.a(vm2, i12, numH.intValue());
                }
                dialogInterface.dismiss();
                com.aliexpress.service.utils.a.m(context instanceof Activity ? (Activity) context : null, editText);
                Result.m197constructorimpl(l.f58020a);
            } catch (Throwable th2) {
                Result.m197constructorimpl(g.a(th2));
            }
        }
    }

    public final void c(@NotNull final Context context, @NotNull final mw0.a vm2, final int i12, @NotNull final mw0.a.InterfaceC0782a callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-50243470")) {
            iSurgeon.surgeon$dispatch("-50243470", new Object[]{this, context, vm2, Integer.valueOf(i12), callback});
            return;
        }
        i.f(vm2, "vm");
        i.f(callback, "callback");
        com.alibaba.felin.optional.dialog.b bVar = new com.alibaba.felin.optional.dialog.b(context);
        String string = context.getResources().getString(R.string.input_quantity);
        MaterialDialog.b bVar2 = bVar.f12645a;
        bVar2.f12610b = string;
        bVar2.B = false;
        View viewInflate = LayoutInflater.from(context).inflate(2131560507, (ViewGroup) null);
        View viewFindViewById = viewInflate.findViewById(2131363279);
        i.e(viewFindViewById, "view.findViewById(R.id.et_dialog_quantity)");
        final EditText editText = (EditText) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(2131367582);
        i.e(viewFindViewById2, "view.findViewById(R.id.tv_max_limit_tip)");
        editText.setText(String.valueOf(vm2.k()));
        editText.setSelection(editText.getText().length());
        editText.addTextChangedListener(new a(new Ref$BooleanRef(), (TextView) viewFindViewById2, vm2, editText, context));
        bVar.d(R.string.cancel, new b());
        bVar.f(R.string.f30454ok, new DialogInterface.OnClickListener() { // from class: nw0.c
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i13) {
                d.b(editText, callback, vm2, i12, context, dialogInterface, i13);
            }
        });
        bVar.h(viewInflate);
        MaterialDialog materialDialogA = bVar.a();
        try {
            com.aliexpress.service.utils.a.w(materialDialogA);
            materialDialogA.show();
            Result.m197constructorimpl(l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(g.a(th2));
        }
    }
}
