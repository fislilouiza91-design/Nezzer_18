package f2;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.emoji2.text.EmojiCompat;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f13272a;

    @RequiresApi(19)
    public static class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TextView f13273a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d f13274b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f13275c = true;

        public a(TextView textView) {
            this.f13273a = textView;
            this.f13274b = new d(textView);
        }

        @Override // f2.f.b
        @NonNull
        public final InputFilter[] a(@NonNull InputFilter[] inputFilterArr) {
            if (!this.f13275c) {
                SparseArray sparseArray = new SparseArray(1);
                for (int i10 = 0; i10 < inputFilterArr.length; i10++) {
                    InputFilter inputFilter = inputFilterArr[i10];
                    if (inputFilter instanceof d) {
                        sparseArray.put(i10, inputFilter);
                    }
                }
                if (sparseArray.size() == 0) {
                    return inputFilterArr;
                }
                int length = inputFilterArr.length;
                InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
                int i11 = 0;
                for (int i12 = 0; i12 < length; i12++) {
                    if (sparseArray.indexOfKey(i12) < 0) {
                        inputFilterArr2[i11] = inputFilterArr[i12];
                        i11++;
                    }
                }
                return inputFilterArr2;
            }
            int length2 = inputFilterArr.length;
            int i13 = 0;
            while (true) {
                d dVar = this.f13274b;
                if (i13 >= length2) {
                    InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                    System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                    inputFilterArr3[length2] = dVar;
                    return inputFilterArr3;
                }
                if (inputFilterArr[i13] == dVar) {
                    return inputFilterArr;
                }
                i13++;
            }
        }

        @Override // f2.f.b
        public final boolean b() {
            return this.f13275c;
        }

        @Override // f2.f.b
        public final void c(boolean z10) {
            if (z10) {
                TextView textView = this.f13273a;
                textView.setTransformationMethod(e(textView.getTransformationMethod()));
            }
        }

        @Override // f2.f.b
        public final void d(boolean z10) {
            this.f13275c = z10;
            TextView textView = this.f13273a;
            textView.setTransformationMethod(e(textView.getTransformationMethod()));
            textView.setFilters(a(textView.getFilters()));
        }

        @Override // f2.f.b
        @Nullable
        public final TransformationMethod e(@Nullable TransformationMethod transformationMethod) {
            if (this.f13275c) {
                return ((transformationMethod instanceof h) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new h(transformationMethod);
            }
            return transformationMethod instanceof h ? ((h) transformationMethod).f13281a : transformationMethod;
        }
    }

    public static class b {
        @NonNull
        public InputFilter[] a(@NonNull InputFilter[] inputFilterArr) {
            throw null;
        }

        public boolean b() {
            throw null;
        }

        public void c(boolean z10) {
            throw null;
        }

        public void d(boolean z10) {
            throw null;
        }

        @Nullable
        public TransformationMethod e(@Nullable TransformationMethod transformationMethod) {
            throw null;
        }
    }

    @RequiresApi(19)
    public static class c extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f13276a;

        public c(TextView textView) {
            this.f13276a = new a(textView);
        }

        @Override // f2.f.b
        @NonNull
        public final InputFilter[] a(@NonNull InputFilter[] inputFilterArr) {
            return !(EmojiCompat.f2298j != null) ? inputFilterArr : this.f13276a.a(inputFilterArr);
        }

        @Override // f2.f.b
        public final boolean b() {
            return this.f13276a.f13275c;
        }

        @Override // f2.f.b
        public final void c(boolean z10) {
            if (EmojiCompat.f2298j != null) {
                this.f13276a.c(z10);
            }
        }

        @Override // f2.f.b
        public final void d(boolean z10) {
            boolean z11 = EmojiCompat.f2298j != null;
            a aVar = this.f13276a;
            if (z11) {
                aVar.d(z10);
            } else {
                aVar.f13275c = z10;
            }
        }

        @Override // f2.f.b
        @Nullable
        public final TransformationMethod e(@Nullable TransformationMethod transformationMethod) {
            return !(EmojiCompat.f2298j != null) ? transformationMethod : this.f13276a.e(transformationMethod);
        }
    }

    public f(@NonNull TextView textView) {
        androidx.core.util.g.d(textView, "textView cannot be null");
        this.f13272a = new c(textView);
    }
}
