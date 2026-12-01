package mp1;

import android.R;
import android.content.DialogInterface;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.Space;
import androidx.annotation.StringRes;
import androidx.appcompat.app.AlertDialog;
import com.alibaba.global.payment.ui.widgets.w1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nMaterialCloseAlertDialogBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MaterialCloseAlertDialogBuilder.kt\ncom/lazada/msg/ui/view/dialog/MaterialCloseAlertDialogBuilder\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 ColorDrawable.kt\nandroidx/core/graphics/drawable/ColorDrawableKt\n*L\n1#1,391:1\n262#2,2:392\n262#2,2:394\n262#2,2:396\n262#2,2:398\n262#2,2:400\n262#2,2:402\n28#3:404\n28#3:405\n28#3:406\n*S KotlinDebug\n*F\n+ 1 MaterialCloseAlertDialogBuilder.kt\ncom/lazada/msg/ui/view/dialog/MaterialCloseAlertDialogBuilder\n*L\n337#1:392,2\n338#1:394,2\n341#1:396,2\n342#1:398,2\n345#1:400,2\n346#1:402,2\n358#1:404\n370#1:405\n380#1:406\n*E\n"})
public final class c extends gj1.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void J(AlertDialog alertDialog, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1188218880")) {
            iSurgeon.surgeon$dispatch("-1188218880", new Object[]{alertDialog, view});
        } else {
            alertDialog.cancel();
        }
    }

    @Override // gj1.b
    /* JADX INFO: renamed from: A */
    public final gj1.b setPositiveButtonIcon(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1374448821")) {
            return (c) iSurgeon.surgeon$dispatch("1374448821", new Object[]{this, drawable});
        }
        super.setPositiveButtonIcon(drawable);
        return this;
    }

    @Override // gj1.b
    /* JADX INFO: renamed from: B */
    public final gj1.b setSingleChoiceItems(int i, int i2, DialogInterface.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "484611663")) {
            return (c) iSurgeon.surgeon$dispatch("484611663", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), onClickListener});
        }
        super.setSingleChoiceItems(i, i2, onClickListener);
        return this;
    }

    @Override // gj1.b
    /* JADX INFO: renamed from: D */
    public final gj1.b setSingleChoiceItems(ListAdapter listAdapter, int i, DialogInterface.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1910096807")) {
            return (c) iSurgeon.surgeon$dispatch("1910096807", new Object[]{this, listAdapter, Integer.valueOf(i), onClickListener});
        }
        super.setSingleChoiceItems(listAdapter, i, onClickListener);
        return this;
    }

    @Override // gj1.b
    /* JADX INFO: renamed from: E */
    public final gj1.b setSingleChoiceItems(CharSequence[] charSequenceArr, int i, DialogInterface.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "440895109")) {
            return (c) iSurgeon.surgeon$dispatch("440895109", new Object[]{this, charSequenceArr, Integer.valueOf(i), onClickListener});
        }
        super.setSingleChoiceItems(charSequenceArr, i, onClickListener);
        return this;
    }

    @Override // gj1.b
    /* JADX INFO: renamed from: G */
    public final gj1.b setTitle(CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1671671945")) {
            return (c) iSurgeon.surgeon$dispatch("-1671671945", new Object[]{this, charSequence});
        }
        super.setTitle(charSequence);
        return this;
    }

    @Override // gj1.b
    /* JADX INFO: renamed from: H */
    public final gj1.b setView(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-225698935")) {
            return (c) iSurgeon.surgeon$dispatch("-225698935", new Object[]{this, Integer.valueOf(i)});
        }
        super.setView(i);
        return this;
    }

    @Override // gj1.b
    /* JADX INFO: renamed from: I */
    public final gj1.b setView(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1789917096")) {
            return (c) iSurgeon.surgeon$dispatch("-1789917096", new Object[]{this, view});
        }
        super.setView(view);
        return this;
    }

    @Override // gj1.b
    @NotNull
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public final c setMessage(@StringRes int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1406326325")) {
            return (c) iSurgeon.surgeon$dispatch("1406326325", new Object[]{this, Integer.valueOf(i)});
        }
        super.setMessage(i);
        return this;
    }

    @Override // gj1.b
    @NotNull
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public final c setMultiChoiceItems(@Nullable Cursor cursor, @NotNull String str, @NotNull String str2, @Nullable DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-182648201")) {
            return (c) iSurgeon.surgeon$dispatch("-182648201", new Object[]{this, cursor, str, str2, onMultiChoiceClickListener});
        }
        i.f(str, "isCheckedColumn");
        i.f(str2, "labelColumn");
        super.setMultiChoiceItems(cursor, str, str2, onMultiChoiceClickListener);
        return this;
    }

    @Override // gj1.b
    @NotNull
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public final c setNegativeButton(@StringRes int i, @Nullable DialogInterface.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "920705336")) {
            return (c) iSurgeon.surgeon$dispatch("920705336", new Object[]{this, Integer.valueOf(i), onClickListener});
        }
        super.setNegativeButton(i, onClickListener);
        return this;
    }

    @Override // gj1.b
    @NotNull
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public final c setOnCancelListener(@Nullable DialogInterface.OnCancelListener onCancelListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "386629505")) {
            return (c) iSurgeon.surgeon$dispatch("386629505", new Object[]{this, onCancelListener});
        }
        super.setOnCancelListener(onCancelListener);
        return this;
    }

    @Override // gj1.b
    @NotNull
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public final c setOnDismissListener(@Nullable DialogInterface.OnDismissListener onDismissListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1930152971")) {
            return (c) iSurgeon.surgeon$dispatch("-1930152971", new Object[]{this, onDismissListener});
        }
        super.setOnDismissListener(onDismissListener);
        return this;
    }

    @Override // gj1.b
    @NotNull
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public final c setPositiveButton(@StringRes int i, @Nullable DialogInterface.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1313062900")) {
            return (c) iSurgeon.surgeon$dispatch("1313062900", new Object[]{this, Integer.valueOf(i), onClickListener});
        }
        super.setPositiveButton(i, onClickListener);
        return this;
    }

    @Override // gj1.b
    @NotNull
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final c setSingleChoiceItems(@Nullable Cursor cursor, int i, @NotNull String str, @Nullable DialogInterface.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-609404903")) {
            return (c) iSurgeon.surgeon$dispatch("-609404903", new Object[]{this, cursor, Integer.valueOf(i), str, onClickListener});
        }
        i.f(str, "labelColumn");
        super.setSingleChoiceItems(cursor, i, str, onClickListener);
        return this;
    }

    @Override // gj1.b
    @NotNull
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public final c setTitle(@StringRes int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "658069894")) {
            return (c) iSurgeon.surgeon$dispatch("658069894", new Object[]{this, Integer.valueOf(i)});
        }
        super.setTitle(i);
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:31:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:34:0x010d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0117  */
    /* JADX WARN: Code duplicated, block: B:38:0x0123  */
    /* JADX WARN: Code duplicated, block: B:41:0x0138  */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[RETURN, SYNTHETIC] */
    public final void S(AlertDialog alertDialog) {
        char c;
        ImageView imageView;
        ISurgeon iSurgeon;
        Space space;
        ISurgeon iSurgeon2;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1397187957")) {
            iSurgeon3.surgeon$dispatch("1397187957", new Object[]{this, alertDialog});
            return;
        }
        Window window = alertDialog.getWindow();
        if (window != null) {
            ImageButton imageButton = (ImageButton) window.findViewById(2131362811);
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (!InstrumentAPI.support(iSurgeon4, "1924809943")) {
                View viewFindViewById = window.findViewById(2131365284);
                if (viewFindViewById != null) {
                    View decorView = window.getDecorView();
                    i.e(decorView, "window.decorView");
                    Drawable background = decorView.getBackground();
                    Rect rect = new Rect();
                    if (background instanceof InsetDrawable) {
                        InsetDrawable insetDrawable = (InsetDrawable) background;
                        Drawable drawable = insetDrawable.getDrawable();
                        if (Build.VERSION.SDK_INT >= 23) {
                            insetDrawable.setDrawable(new ColorDrawable(0));
                            c = 1;
                        } else {
                            Rect rect2 = new Rect();
                            if (drawable != null) {
                                drawable.getPadding(rect2);
                            }
                            Rect rect3 = new Rect();
                            background.getPadding(rect3);
                            rect.left = rect3.left - rect2.left;
                            rect.right = rect3.right - rect2.right;
                            rect.top = rect3.top - rect2.top;
                            rect.bottom = rect3.bottom - rect2.bottom;
                            c = 1;
                            window.setBackgroundDrawable(new InsetDrawable((Drawable) new ColorDrawable(0), rect.left, rect.top, rect.right, rect.bottom));
                        }
                        viewFindViewById.setBackground(drawable);
                    } else {
                        c = 1;
                        window.setBackgroundDrawable(new ColorDrawable(0));
                        viewFindViewById.setBackground(background);
                    }
                    decorView.setOnTouchListener(new a(alertDialog, rect, viewFindViewById, imageButton));
                }
                if (imageButton != null) {
                    iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-2022338532")) {
                        Object[] objArr = new Object[3];
                        objArr[0] = this;
                        objArr[c] = alertDialog;
                        objArr[2] = imageButton;
                        iSurgeon2.surgeon$dispatch("-2022338532", objArr);
                    } else {
                        imageButton.setOnClickListener(new w1(alertDialog, 3));
                    }
                }
                imageView = (ImageView) window.findViewById(R.id.icon1);
                if (imageView != null) {
                    iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "638929165")) {
                        Object[] objArr2 = new Object[3];
                        objArr2[0] = this;
                        objArr2[c] = window;
                        objArr2[2] = imageView;
                        iSurgeon.surgeon$dispatch("638929165", objArr2);
                        return;
                    }
                    space = (Space) window.findViewById(2131362583);
                    imageView.setImageDrawable(null);
                    imageView.setVisibility(8);
                    if (space == null) {
                        return;
                    }
                    space.setVisibility(0);
                }
            }
            iSurgeon4.surgeon$dispatch("1924809943", new Object[]{this, alertDialog, window, imageButton});
            c = 1;
            if (imageButton != null) {
                iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-2022338532")) {
                    Object[] objArr3 = new Object[3];
                    objArr3[0] = this;
                    objArr3[c] = alertDialog;
                    objArr3[2] = imageButton;
                    iSurgeon2.surgeon$dispatch("-2022338532", objArr3);
                } else {
                    imageButton.setOnClickListener(new w1(alertDialog, 3));
                }
            }
            imageView = (ImageView) window.findViewById(R.id.icon1);
            if (imageView != null) {
                iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "638929165")) {
                    Object[] objArr4 = new Object[3];
                    objArr4[0] = this;
                    objArr4[c] = window;
                    objArr4[2] = imageView;
                    iSurgeon.surgeon$dispatch("638929165", objArr4);
                    return;
                }
                space = (Space) window.findViewById(2131362583);
                imageView.setImageDrawable(null);
                imageView.setVisibility(8);
                if (space == null) {
                    return;
                }
                space.setVisibility(0);
            }
        }
    }

    @Override // gj1.b
    /* JADX INFO: renamed from: a */
    public final gj1.b setAdapter(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1642930242")) {
            return (c) iSurgeon.surgeon$dispatch("-1642930242", new Object[]{this, listAdapter, onClickListener});
        }
        super.setAdapter(listAdapter, onClickListener);
        return this;
    }

    @Override // gj1.b
    /* JADX INFO: renamed from: b */
    public final gj1.b setCancelable(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1601846217")) {
            return (c) iSurgeon.surgeon$dispatch("1601846217", new Object[]{this, Boolean.valueOf(z)});
        }
        super.setCancelable(z);
        return this;
    }

    @Override // gj1.b
    /* JADX INFO: renamed from: c */
    public final gj1.b setCursor(Cursor cursor, DialogInterface.OnClickListener onClickListener, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-255729921")) {
            return (c) iSurgeon.surgeon$dispatch("-255729921", new Object[]{this, cursor, onClickListener, str});
        }
        i.f(str, "labelColumn");
        super.setCursor(cursor, onClickListener, str);
        return this;
    }

    @Override // gj1.b
    @NotNull
    public final AlertDialog create() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1697776193")) {
            return (AlertDialog) iSurgeon.surgeon$dispatch("-1697776193", new Object[]{this});
        }
        AlertDialog alertDialogCreate = super.create();
        alertDialogCreate.create();
        S(alertDialogCreate);
        return alertDialogCreate;
    }

    @Override // gj1.b
    /* JADX INFO: renamed from: d */
    public final gj1.b setCustomTitle(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1705196828")) {
            return (c) iSurgeon.surgeon$dispatch("-1705196828", new Object[]{this, view});
        }
        super.setCustomTitle(view);
        return this;
    }

    @Override // gj1.b
    /* JADX INFO: renamed from: e */
    public final gj1.b setIcon(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-910403491")) {
            return (c) iSurgeon.surgeon$dispatch("-910403491", new Object[]{this, Integer.valueOf(i)});
        }
        super.setIcon(i);
        return this;
    }

    @Override // gj1.b
    /* JADX INFO: renamed from: f */
    public final gj1.b setIcon(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-593413184")) {
            return (c) iSurgeon.surgeon$dispatch("-593413184", new Object[]{this, drawable});
        }
        super.setIcon(drawable);
        return this;
    }

    @Override // gj1.b
    /* JADX INFO: renamed from: g */
    public final gj1.b setIconAttribute(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-379512431")) {
            return (c) iSurgeon.surgeon$dispatch("-379512431", new Object[]{this, Integer.valueOf(i)});
        }
        super.setIconAttribute(i);
        return this;
    }

    @Override // gj1.b
    /* JADX INFO: renamed from: h */
    public final gj1.b setItems(int i, DialogInterface.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "91926805")) {
            return (c) iSurgeon.surgeon$dispatch("91926805", new Object[]{this, Integer.valueOf(i), onClickListener});
        }
        super.setItems(i, onClickListener);
        return this;
    }

    @Override // gj1.b
    /* JADX INFO: renamed from: i */
    public final gj1.b setItems(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1280504545")) {
            return (c) iSurgeon.surgeon$dispatch("-1280504545", new Object[]{this, charSequenceArr, onClickListener});
        }
        super.setItems(charSequenceArr, onClickListener);
        return this;
    }

    @Override // gj1.b
    /* JADX INFO: renamed from: k */
    public final gj1.b setMessage(CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1508376040")) {
            return (c) iSurgeon.surgeon$dispatch("1508376040", new Object[]{this, charSequence});
        }
        super.setMessage(charSequence);
        return this;
    }

    @Override // gj1.b
    /* JADX INFO: renamed from: l */
    public final gj1.b setMultiChoiceItems(int i, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "291841198")) {
            return (c) iSurgeon.surgeon$dispatch("291841198", new Object[]{this, Integer.valueOf(i), zArr, onMultiChoiceClickListener});
        }
        super.setMultiChoiceItems(i, zArr, onMultiChoiceClickListener);
        return this;
    }

    @Override // gj1.b
    /* JADX INFO: renamed from: n */
    public final gj1.b setMultiChoiceItems(CharSequence[] charSequenceArr, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1490113764")) {
            return (c) iSurgeon.surgeon$dispatch("1490113764", new Object[]{this, charSequenceArr, zArr, onMultiChoiceClickListener});
        }
        super.setMultiChoiceItems(charSequenceArr, zArr, onMultiChoiceClickListener);
        return this;
    }

    @Override // gj1.b
    /* JADX INFO: renamed from: p */
    public final gj1.b setNegativeButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1531359633")) {
            return (c) iSurgeon.surgeon$dispatch("1531359633", new Object[]{this, charSequence, onClickListener});
        }
        super.setNegativeButton(charSequence, onClickListener);
        return this;
    }

    @Override // gj1.b
    /* JADX INFO: renamed from: q */
    public final gj1.b setNegativeButtonIcon(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2056751865")) {
            return (c) iSurgeon.surgeon$dispatch("2056751865", new Object[]{this, drawable});
        }
        super.setNegativeButtonIcon(drawable);
        return this;
    }

    @Override // gj1.b
    /* JADX INFO: renamed from: r */
    public final gj1.b setNeutralButton(int i, DialogInterface.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1322768732")) {
            return (c) iSurgeon.surgeon$dispatch("1322768732", new Object[]{this, Integer.valueOf(i), onClickListener});
        }
        super.setNeutralButton(i, onClickListener);
        return this;
    }

    @Override // gj1.b
    /* JADX INFO: renamed from: s */
    public final gj1.b setNeutralButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1381512979")) {
            return (c) iSurgeon.surgeon$dispatch("-1381512979", new Object[]{this, charSequence, onClickListener});
        }
        super.setNeutralButton(charSequence, onClickListener);
        return this;
    }

    @Override // gj1.b
    public final AlertDialog.Builder setAdapter(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1642930242")) {
            return (c) iSurgeon.surgeon$dispatch("-1642930242", new Object[]{this, listAdapter, onClickListener});
        }
        super.setAdapter(listAdapter, onClickListener);
        return this;
    }

    @Override // gj1.b
    public final AlertDialog.Builder setCancelable(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1601846217")) {
            return (c) iSurgeon.surgeon$dispatch("1601846217", new Object[]{this, Boolean.valueOf(z)});
        }
        super.setCancelable(z);
        return this;
    }

    @Override // gj1.b
    public final AlertDialog.Builder setCursor(Cursor cursor, DialogInterface.OnClickListener onClickListener, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-255729921")) {
            return (c) iSurgeon.surgeon$dispatch("-255729921", new Object[]{this, cursor, onClickListener, str});
        }
        i.f(str, "labelColumn");
        super.setCursor(cursor, onClickListener, str);
        return this;
    }

    @Override // gj1.b
    public final AlertDialog.Builder setCustomTitle(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1705196828")) {
            return (c) iSurgeon.surgeon$dispatch("-1705196828", new Object[]{this, view});
        }
        super.setCustomTitle(view);
        return this;
    }

    @Override // gj1.b
    public final AlertDialog.Builder setIcon(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-910403491")) {
            return (c) iSurgeon.surgeon$dispatch("-910403491", new Object[]{this, Integer.valueOf(i)});
        }
        super.setIcon(i);
        return this;
    }

    @Override // gj1.b
    public final AlertDialog.Builder setIconAttribute(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-379512431")) {
            return (c) iSurgeon.surgeon$dispatch("-379512431", new Object[]{this, Integer.valueOf(i)});
        }
        super.setIconAttribute(i);
        return this;
    }

    @Override // gj1.b
    public final AlertDialog.Builder setItems(int i, DialogInterface.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "91926805")) {
            return (c) iSurgeon.surgeon$dispatch("91926805", new Object[]{this, Integer.valueOf(i), onClickListener});
        }
        super.setItems(i, onClickListener);
        return this;
    }

    @Override // gj1.b
    public final AlertDialog.Builder setMessage(CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1508376040")) {
            return (c) iSurgeon.surgeon$dispatch("1508376040", new Object[]{this, charSequence});
        }
        super.setMessage(charSequence);
        return this;
    }

    @Override // gj1.b
    public final AlertDialog.Builder setMultiChoiceItems(int i, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "291841198")) {
            return (c) iSurgeon.surgeon$dispatch("291841198", new Object[]{this, Integer.valueOf(i), zArr, onMultiChoiceClickListener});
        }
        super.setMultiChoiceItems(i, zArr, onMultiChoiceClickListener);
        return this;
    }

    @Override // gj1.b
    public final AlertDialog.Builder setNegativeButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1531359633")) {
            return (c) iSurgeon.surgeon$dispatch("1531359633", new Object[]{this, charSequence, onClickListener});
        }
        super.setNegativeButton(charSequence, onClickListener);
        return this;
    }

    @Override // gj1.b
    public final AlertDialog.Builder setNegativeButtonIcon(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2056751865")) {
            return (c) iSurgeon.surgeon$dispatch("2056751865", new Object[]{this, drawable});
        }
        super.setNegativeButtonIcon(drawable);
        return this;
    }

    @Override // gj1.b
    public final AlertDialog.Builder setNeutralButton(int i, DialogInterface.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1322768732")) {
            return (c) iSurgeon.surgeon$dispatch("1322768732", new Object[]{this, Integer.valueOf(i), onClickListener});
        }
        super.setNeutralButton(i, onClickListener);
        return this;
    }

    @Override // gj1.b
    public final AlertDialog.Builder setNeutralButtonIcon(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "866494493")) {
            return (c) iSurgeon.surgeon$dispatch("866494493", new Object[]{this, drawable});
        }
        super.setNeutralButtonIcon(drawable);
        return this;
    }

    @Override // gj1.b
    public final AlertDialog.Builder setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1729672327")) {
            return (c) iSurgeon.surgeon$dispatch("1729672327", new Object[]{this, onItemSelectedListener});
        }
        super.setOnItemSelectedListener(onItemSelectedListener);
        return this;
    }

    @Override // gj1.b
    public final AlertDialog.Builder setOnKeyListener(DialogInterface.OnKeyListener onKeyListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1140692075")) {
            return (c) iSurgeon.surgeon$dispatch("-1140692075", new Object[]{this, onKeyListener});
        }
        super.setOnKeyListener(onKeyListener);
        return this;
    }

    @Override // gj1.b
    public final AlertDialog.Builder setPositiveButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1926891691")) {
            return (c) iSurgeon.surgeon$dispatch("-1926891691", new Object[]{this, charSequence, onClickListener});
        }
        super.setPositiveButton(charSequence, onClickListener);
        return this;
    }

    @Override // gj1.b
    public final AlertDialog.Builder setPositiveButtonIcon(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1374448821")) {
            return (c) iSurgeon.surgeon$dispatch("1374448821", new Object[]{this, drawable});
        }
        super.setPositiveButtonIcon(drawable);
        return this;
    }

    @Override // gj1.b
    public final AlertDialog.Builder setSingleChoiceItems(int i, int i2, DialogInterface.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "484611663")) {
            return (c) iSurgeon.surgeon$dispatch("484611663", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), onClickListener});
        }
        super.setSingleChoiceItems(i, i2, onClickListener);
        return this;
    }

    @Override // gj1.b
    public final AlertDialog.Builder setTitle(CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1671671945")) {
            return (c) iSurgeon.surgeon$dispatch("-1671671945", new Object[]{this, charSequence});
        }
        super.setTitle(charSequence);
        return this;
    }

    @Override // gj1.b
    public final AlertDialog.Builder setView(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-225698935")) {
            return (c) iSurgeon.surgeon$dispatch("-225698935", new Object[]{this, Integer.valueOf(i)});
        }
        super.setView(i);
        return this;
    }

    @NotNull
    public final AlertDialog show() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "384766144")) {
            return (AlertDialog) iSurgeon.surgeon$dispatch("384766144", new Object[]{this});
        }
        AlertDialog alertDialogCreate = super.create();
        alertDialogCreate.show();
        S(alertDialogCreate);
        return alertDialogCreate;
    }

    @Override // gj1.b
    /* JADX INFO: renamed from: t */
    public final gj1.b setNeutralButtonIcon(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "866494493")) {
            return (c) iSurgeon.surgeon$dispatch("866494493", new Object[]{this, drawable});
        }
        super.setNeutralButtonIcon(drawable);
        return this;
    }

    @Override // gj1.b
    /* JADX INFO: renamed from: w */
    public final gj1.b setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1729672327")) {
            return (c) iSurgeon.surgeon$dispatch("1729672327", new Object[]{this, onItemSelectedListener});
        }
        super.setOnItemSelectedListener(onItemSelectedListener);
        return this;
    }

    @Override // gj1.b
    /* JADX INFO: renamed from: x */
    public final gj1.b setOnKeyListener(DialogInterface.OnKeyListener onKeyListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1140692075")) {
            return (c) iSurgeon.surgeon$dispatch("-1140692075", new Object[]{this, onKeyListener});
        }
        super.setOnKeyListener(onKeyListener);
        return this;
    }

    @Override // gj1.b
    /* JADX INFO: renamed from: z */
    public final gj1.b setPositiveButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1926891691")) {
            return (c) iSurgeon.surgeon$dispatch("-1926891691", new Object[]{this, charSequence, onClickListener});
        }
        super.setPositiveButton(charSequence, onClickListener);
        return this;
    }

    @Override // gj1.b
    public final AlertDialog.Builder setIcon(Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-593413184")) {
            return (c) iSurgeon.surgeon$dispatch("-593413184", new Object[]{this, drawable});
        }
        super.setIcon(drawable);
        return this;
    }

    @Override // gj1.b
    public final AlertDialog.Builder setItems(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1280504545")) {
            return (c) iSurgeon.surgeon$dispatch("-1280504545", new Object[]{this, charSequenceArr, onClickListener});
        }
        super.setItems(charSequenceArr, onClickListener);
        return this;
    }

    @Override // gj1.b
    public final AlertDialog.Builder setMultiChoiceItems(CharSequence[] charSequenceArr, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1490113764")) {
            return (c) iSurgeon.surgeon$dispatch("1490113764", new Object[]{this, charSequenceArr, zArr, onMultiChoiceClickListener});
        }
        super.setMultiChoiceItems(charSequenceArr, zArr, onMultiChoiceClickListener);
        return this;
    }

    @Override // gj1.b
    public final AlertDialog.Builder setNeutralButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1381512979")) {
            return (c) iSurgeon.surgeon$dispatch("-1381512979", new Object[]{this, charSequence, onClickListener});
        }
        super.setNeutralButton(charSequence, onClickListener);
        return this;
    }

    @Override // gj1.b
    public final AlertDialog.Builder setSingleChoiceItems(ListAdapter listAdapter, int i, DialogInterface.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1910096807")) {
            return (c) iSurgeon.surgeon$dispatch("1910096807", new Object[]{this, listAdapter, Integer.valueOf(i), onClickListener});
        }
        super.setSingleChoiceItems(listAdapter, i, onClickListener);
        return this;
    }

    @Override // gj1.b
    public final AlertDialog.Builder setView(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1789917096")) {
            return (c) iSurgeon.surgeon$dispatch("-1789917096", new Object[]{this, view});
        }
        super.setView(view);
        return this;
    }

    @Override // gj1.b
    public final AlertDialog.Builder setSingleChoiceItems(CharSequence[] charSequenceArr, int i, DialogInterface.OnClickListener onClickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "440895109")) {
            return (c) iSurgeon.surgeon$dispatch("440895109", new Object[]{this, charSequenceArr, Integer.valueOf(i), onClickListener});
        }
        super.setSingleChoiceItems(charSequenceArr, i, onClickListener);
        return this;
    }
}
