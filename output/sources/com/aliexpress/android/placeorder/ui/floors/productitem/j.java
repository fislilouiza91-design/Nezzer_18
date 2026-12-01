package com.aliexpress.android.placeorder.ui.floors.productitem;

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
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.l;
import kotlin.text.s;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final j f24410a = new j();

    public static final class a implements TextWatcher {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Ref$BooleanRef f24411a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ TextView f24412b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.aliexpress.android.placeorder.ui.floors.productitem.a f24413c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ EditText f24414d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Context f24415e;

        public a(Ref$BooleanRef ref$BooleanRef, TextView textView, com.aliexpress.android.placeorder.ui.floors.productitem.a aVar, EditText editText, Context context) {
            this.f24411a = ref$BooleanRef;
            this.f24412b = textView;
            this.f24413c = aVar;
            this.f24414d = editText;
            this.f24415e = context;
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(@Nullable Editable editable) {
            TextView textView = this.f24412b;
            Ref$BooleanRef ref$BooleanRef = this.f24411a;
            com.aliexpress.android.placeorder.ui.floors.productitem.a aVar = this.f24413c;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-467648008")) {
                iSurgeon.surgeon$dispatch("-467648008", new Object[]{this, editable});
                return;
            }
            try {
                if (ref$BooleanRef.element) {
                    return;
                }
                String string = w.X(String.valueOf(editable)).toString();
                if (string.length() > 0) {
                    textView.setVisibility(8);
                    int iJ = aVar.j();
                    int iK = aVar.k();
                    EditText editText = this.f24414d;
                    if (iJ < iK) {
                        ref$BooleanRef.element = true;
                        editText.setText(String.valueOf(aVar.k()));
                        editText.setSelection(editText.getText().length());
                        ref$BooleanRef.element = false;
                        return;
                    }
                    if (Integer.parseInt(string) > aVar.j()) {
                        ref$BooleanRef.element = true;
                        editText.setText(String.valueOf(aVar.j()));
                        editText.setSelection(editText.getText().length());
                        ref$BooleanRef.element = false;
                        textView.setVisibility(0);
                        textView.setText(MessageFormat.format(this.f24415e.getResources().getString(2131890326), Integer.valueOf(aVar.j())));
                        return;
                    }
                    if (Integer.parseInt(string) < aVar.k()) {
                        ref$BooleanRef.element = true;
                        editText.setText(String.valueOf(aVar.k()));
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
            if (InstrumentAPI.support(iSurgeon, "518518091")) {
                iSurgeon.surgeon$dispatch("518518091", new Object[]{this, charSequence, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
            }
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(@Nullable CharSequence charSequence, int i12, int i13, int i14) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-576845973")) {
                iSurgeon.surgeon$dispatch("-576845973", new Object[]{this, charSequence, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
            }
        }
    }

    public static void a(EditText editText, com.aliexpress.android.placeorder.ui.floors.productitem.a.InterfaceC0209a callback, com.aliexpress.android.placeorder.ui.floors.productitem.a vm2, int i12, Context context, DialogInterface dialogInterface, int i13) {
        String string;
        String string2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1314588551")) {
            iSurgeon.surgeon$dispatch("1314588551", new Object[]{editText, callback, vm2, Integer.valueOf(i12), context, dialogInterface, Integer.valueOf(i13)});
            return;
        }
        kotlin.jvm.internal.i.f(callback, "$callback");
        kotlin.jvm.internal.i.f(vm2, "$vm");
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
                Result.m197constructorimpl(kotlin.g.a(th2));
            }
        }
    }

    public static void b(DialogInterface dialogInterface, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2118205448")) {
            iSurgeon.surgeon$dispatch("-2118205448", new Object[]{dialogInterface, Integer.valueOf(i12)});
            return;
        }
        if (dialogInterface != null) {
            try {
                dialogInterface.dismiss();
                Result.m197constructorimpl(l.f58020a);
            } catch (Throwable th2) {
                Result.m197constructorimpl(kotlin.g.a(th2));
            }
        }
    }

    public final void c(@NotNull final Context context, @NotNull final com.aliexpress.android.placeorder.ui.floors.productitem.a vm2, final int i12, @NotNull final com.aliexpress.android.placeorder.ui.floors.productitem.a.InterfaceC0209a callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-454936782")) {
            iSurgeon.surgeon$dispatch("-454936782", new Object[]{this, context, vm2, Integer.valueOf(i12), callback});
            return;
        }
        kotlin.jvm.internal.i.f(vm2, "vm");
        kotlin.jvm.internal.i.f(callback, "callback");
        com.alibaba.felin.optional.dialog.b bVar = new com.alibaba.felin.optional.dialog.b(context);
        String string = context.getResources().getString(R.string.input_quantity);
        MaterialDialog.b bVar2 = bVar.f12645a;
        bVar2.f12610b = string;
        bVar2.B = false;
        View viewInflate = LayoutInflater.from(context).inflate(2131559498, (ViewGroup) null);
        View viewFindViewById = viewInflate.findViewById(2131363279);
        kotlin.jvm.internal.i.e(viewFindViewById, "view.findViewById(R.id.et_dialog_quantity)");
        final EditText editText = (EditText) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(2131367582);
        kotlin.jvm.internal.i.e(viewFindViewById2, "view.findViewById(R.id.tv_max_limit_tip)");
        editText.setText(String.valueOf(vm2.i()));
        editText.setSelection(editText.getText().length());
        editText.addTextChangedListener(new a(new Ref$BooleanRef(), (TextView) viewFindViewById2, vm2, editText, context));
        bVar.d(R.string.cancel, new h());
        bVar.f(R.string.f30454ok, new DialogInterface.OnClickListener() { // from class: com.aliexpress.android.placeorder.ui.floors.productitem.i
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i13) {
                j.a(editText, callback, vm2, i12, context, dialogInterface, i13);
            }
        });
        bVar.h(viewInflate);
        MaterialDialog materialDialogA = bVar.a();
        try {
            com.aliexpress.service.utils.a.w(materialDialogA);
            materialDialogA.show();
            Result.m197constructorimpl(l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }
}
