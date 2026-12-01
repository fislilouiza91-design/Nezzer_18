package androidx.emoji2.text;

import android.graphics.Rect;
import android.os.Build;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.KeyEvent;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.util.Pair;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@AnyThread
@RequiresApi(19)
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final n f2337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final e f2338b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2339a = 1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final n.a f2340b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public n.a f2341c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public n.a f2342d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f2343e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f2344f;

        public a(n.a aVar) {
            this.f2340b = aVar;
            this.f2341c = aVar;
        }

        public final int a(int i10) {
            SparseArray<n.a> sparseArray = this.f2341c.f2363a;
            n.a aVar = sparseArray == null ? null : sparseArray.get(i10);
            int i11 = 1;
            if (this.f2339a == 2) {
                if (aVar != null) {
                    this.f2341c = aVar;
                    this.f2344f++;
                } else if (i10 == 65038) {
                    b();
                } else if (i10 != 65039) {
                    n.a aVar2 = this.f2341c;
                    if (aVar2.f2364b != null) {
                        if (this.f2344f != 1) {
                            this.f2342d = aVar2;
                            b();
                        } else if (c()) {
                            this.f2342d = this.f2341c;
                            b();
                        } else {
                            b();
                        }
                        i11 = 3;
                    } else {
                        b();
                    }
                }
                i11 = 2;
            } else if (aVar == null) {
                b();
            } else {
                this.f2339a = 2;
                this.f2341c = aVar;
                this.f2344f = 1;
                i11 = 2;
            }
            this.f2343e = i10;
            return i11;
        }

        public final void b() {
            this.f2339a = 1;
            this.f2341c = this.f2340b;
            this.f2344f = 0;
        }

        public final boolean c() {
            androidx.emoji2.text.flatbuffer.a aVarB = this.f2341c.f2364b.b();
            int iA = aVarB.a(6);
            return !(iA == 0 || aVarB.f2329b.get(iA + aVarB.f2328a) == 0) || this.f2343e == 65039;
        }
    }

    public i(@NonNull n nVar, @NonNull EmojiCompat.h hVar, @NonNull e eVar) {
        this.f2337a = nVar;
        this.f2338b = eVar;
    }

    public static boolean a(@NonNull Editable editable, @NonNull KeyEvent keyEvent, boolean z10) {
        j[] jVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (jVarArr = (j[]) editable.getSpans(selectionStart, selectionEnd, j.class)) != null && jVarArr.length > 0) {
                for (j jVar : jVarArr) {
                    int spanStart = editable.getSpanStart(jVar);
                    int spanEnd = editable.getSpanEnd(jVar);
                    if ((z10 && spanStart == selectionStart) || ((!z10 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                        editable.delete(spanStart, spanEnd);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002b  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bc  */
    public final boolean b(CharSequence charSequence, int i10, int i11, EmojiMetadata emojiMetadata) {
        boolean zA;
        if (emojiMetadata.f2322c == 0) {
            e eVar = this.f2338b;
            androidx.emoji2.text.flatbuffer.a aVarB = emojiMetadata.b();
            int iA = aVarB.a(8);
            short s10 = iA != 0 ? aVarB.f2329b.getShort(iA + aVarB.f2328a) : (short) 0;
            eVar.getClass();
            int i12 = Build.VERSION.SDK_INT;
            if (i12 >= 23 || s10 <= i12) {
                ThreadLocal<StringBuilder> threadLocal = e.f2324b;
                if (threadLocal.get() == null) {
                    threadLocal.set(new StringBuilder());
                }
                StringBuilder sb2 = threadLocal.get();
                sb2.setLength(0);
                while (i10 < i11) {
                    sb2.append(charSequence.charAt(i10));
                    i10++;
                }
                TextPaint textPaint = eVar.f2325a;
                String string = sb2.toString();
                ThreadLocal<Pair<Rect, Rect>> threadLocal2 = o1.c.f14919a;
                if (Build.VERSION.SDK_INT >= 23) {
                    zA = o1.c.a.a(textPaint, string);
                } else {
                    int length = string.length();
                    if (length == 1 && Character.isWhitespace(string.charAt(0))) {
                        zA = true;
                    } else {
                        float fMeasureText = textPaint.measureText("\udfffd");
                        float fMeasureText2 = textPaint.measureText("m");
                        float fMeasureText3 = textPaint.measureText(string);
                        float fMeasureText4 = 0.0f;
                        if (fMeasureText3 != 0.0f) {
                            if (string.codePointCount(0, string.length()) > 1) {
                                if (fMeasureText3 <= fMeasureText2 * 2.0f) {
                                    int i13 = 0;
                                    while (i13 < length) {
                                        int iCharCount = Character.charCount(string.codePointAt(i13)) + i13;
                                        fMeasureText4 += textPaint.measureText(string, i13, iCharCount);
                                        i13 = iCharCount;
                                    }
                                    if (fMeasureText3 >= fMeasureText4) {
                                    }
                                }
                                zA = false;
                            }
                            if (fMeasureText3 != fMeasureText) {
                                zA = true;
                            } else {
                                ThreadLocal<Pair<Rect, Rect>> threadLocal3 = o1.c.f14919a;
                                Pair<Rect, Rect> pair = threadLocal3.get();
                                if (pair == null) {
                                    pair = new Pair<>(new Rect(), new Rect());
                                    threadLocal3.set(pair);
                                } else {
                                    pair.f1868a.setEmpty();
                                    pair.f1869b.setEmpty();
                                }
                                Rect rect = pair.f1868a;
                                textPaint.getTextBounds("\udfffd", 0, 2, rect);
                                Rect rect2 = pair.f1869b;
                                textPaint.getTextBounds(string, 0, length, rect2);
                                zA = !rect.equals(rect2);
                            }
                        } else {
                            zA = false;
                        }
                    }
                }
            } else {
                zA = false;
            }
            emojiMetadata.f2322c = zA ? 2 : 1;
        }
        return emojiMetadata.f2322c == 2;
    }
}
