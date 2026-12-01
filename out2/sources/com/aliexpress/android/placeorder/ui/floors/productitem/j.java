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
import java.text.MessageFormat;
import kotlin.Result;
import kotlin.jvm.internal.Ref;
import kotlin.l;
import kotlin.text.s;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final j a = new j();

    public static final class a implements TextWatcher {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ Ref.BooleanRef a;
        public final /* synthetic */ TextView b;
        public final /* synthetic */ com.aliexpress.android.placeorder.ui.floors.productitem.a c;
        public final /* synthetic */ EditText d;
        public final /* synthetic */ Context e;

        public a(Ref.BooleanRef booleanRef, TextView textView, com.aliexpress.android.placeorder.ui.floors.productitem.a aVar, EditText editText, Context context) {
            this.a = booleanRef;
            this.b = textView;
            this.c = aVar;
            this.d = editText;
            this.e = context;
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(@Nullable Editable editable) {
            TextView textView = this.b;
            Ref.BooleanRef booleanRef = this.a;
            com.aliexpress.android.placeorder.ui.floors.productitem.a aVar = this.c;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-467648008")) {
                iSurgeon.surgeon$dispatch("-467648008", new Object[]{this, editable});
                return;
            }
            try {
                if (booleanRef.element) {
                    return;
                }
                String string = w.X(String.valueOf(editable)).toString();
                if (string.length() > 0) {
                    textView.setVisibility(8);
                    int iJ = aVar.j();
                    int iK = aVar.k();
                    EditText editText = this.d;
                    if (iJ < iK) {
                        booleanRef.element = true;
                        editText.setText(String.valueOf(aVar.k()));
                        editText.setSelection(editText.getText().length());
                        booleanRef.element = false;
                        return;
                    }
                    if (Integer.parseInt(string) > aVar.j()) {
                        booleanRef.element = true;
                        editText.setText(String.valueOf(aVar.j()));
                        editText.setSelection(editText.getText().length());
                        booleanRef.element = false;
                        textView.setVisibility(0);
                        textView.setText(MessageFormat.format(this.e.getResources().getString(2131890326), Integer.valueOf(aVar.j())));
                        return;
                    }
                    if (Integer.parseInt(string) < aVar.k()) {
                        booleanRef.element = true;
                        editText.setText(String.valueOf(aVar.k()));
                        editText.setSelection(editText.getText().length());
                        booleanRef.element = false;
                    }
                }
            } catch (Exception unused) {
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "518518091")) {
                iSurgeon.surgeon$dispatch("518518091", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            }
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-576845973")) {
                iSurgeon.surgeon$dispatch("-576845973", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            }
        }
    }

    public static void a(EditText editText, com.aliexpress.android.placeorder.ui.floors.productitem.a.InterfaceC0077a interfaceC0077a, com.aliexpress.android.placeorder.ui.floors.productitem.a aVar, int i, Context context, DialogInterface dialogInterface, int i2) {
        String string;
        String string2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1314588551")) {
            iSurgeon.surgeon$dispatch("1314588551", new Object[]{editText, interfaceC0077a, aVar, Integer.valueOf(i), context, dialogInterface, Integer.valueOf(i2)});
            return;
        }
        kotlin.jvm.internal.i.f(interfaceC0077a, "$callback");
        kotlin.jvm.internal.i.f(aVar, "$vm");
        if (dialogInterface != null) {
            try {
                Editable text = editText.getText();
                Integer numH = (text == null || (string = text.toString()) == null || (string2 = w.X(string).toString()) == null) ? null : s.h(string2);
                if (numH != null) {
                    interfaceC0077a.a(aVar, i, numH.intValue());
                }
                dialogInterface.dismiss();
                com.aliexpress.service.utils.a.m(context instanceof Activity ? (Activity) context : null, editText);
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
    }

    public static void b(DialogInterface dialogInterface, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2118205448")) {
            iSurgeon.surgeon$dispatch("-2118205448", new Object[]{dialogInterface, Integer.valueOf(i)});
            return;
        }
        if (dialogInterface != null) {
            try {
                dialogInterface.dismiss();
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
    }

    public final void c(@NotNull final Context context, @NotNull final com.aliexpress.android.placeorder.ui.floors.productitem.a aVar, final int i, @NotNull final com.aliexpress.android.placeorder.ui.floors.productitem.a.InterfaceC0077a interfaceC0077a) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-454936782")) {
            iSurgeon.surgeon$dispatch("-454936782", new Object[]{this, context, aVar, Integer.valueOf(i), interfaceC0077a});
            return;
        }
        kotlin.jvm.internal.i.f(aVar, "vm");
        kotlin.jvm.internal.i.f(interfaceC0077a, "callback");
        com.alibaba.felin.optional.dialog.b bVar = new com.alibaba.felin.optional.dialog.b(context);
        String string = context.getResources().getString(2131888819);
        MaterialDialog.b bVar2 = bVar.a;
        bVar2.b = string;
        bVar2.B = false;
        View viewInflate = LayoutInflater.from(context).inflate(2131559498, (ViewGroup) null);
        View viewFindViewById = viewInflate.findViewById(2131363279);
        kotlin.jvm.internal.i.e(viewFindViewById, "view.findViewById(R.id.et_dialog_quantity)");
        final EditText editText = (EditText) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(2131367582);
        kotlin.jvm.internal.i.e(viewFindViewById2, "view.findViewById(R.id.tv_max_limit_tip)");
        editText.setText(String.valueOf(aVar.i()));
        editText.setSelection(editText.getText().length());
        editText.addTextChangedListener(new a(new Ref.BooleanRef(), (TextView) viewFindViewById2, aVar, editText, context));
        bVar.d(2131887146, new h());
        bVar.f(2131889876, new DialogInterface.OnClickListener() { // from class: com.aliexpress.android.placeorder.ui.floors.productitem.i
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                j.a(editText, interfaceC0077a, aVar, i, context, dialogInterface, i2);
            }
        });
        bVar.h(viewInflate);
        MaterialDialog materialDialogA = bVar.a();
        try {
            com.aliexpress.service.utils.a.w(materialDialogA);
            materialDialogA.show();
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }
}
