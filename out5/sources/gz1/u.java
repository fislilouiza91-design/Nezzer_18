package gz1;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.RandomAccess;
import kotlin.jvm.JvmStatic;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class u extends kotlin.collections.d<ByteString> implements RandomAccess {
    public static final a c = new a();

    @NotNull
    public final ByteString[] a;

    @NotNull
    public final int[] b;

    public static final class a {
        public static void a(long j, g gVar, int i, ArrayList arrayList, int i2, int i3, ArrayList arrayList2) throws IOException {
            ByteString byteString;
            int i4;
            int i5;
            long j2;
            int i6;
            ArrayList arrayList3;
            int i7 = i;
            ArrayList arrayList4 = arrayList;
            ArrayList arrayList5 = arrayList2;
            int i8 = 0;
            int i9 = 1;
            if (!(i2 < i3)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            for (int i10 = i2; i10 < i3; i10++) {
                if (((ByteString) arrayList4.get(i10)).size() < i7) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
            }
            ByteString byteString2 = (ByteString) arrayList.get(i2);
            ByteString byteString3 = (ByteString) arrayList4.get(i3 - 1);
            if (i7 == byteString2.size()) {
                int iIntValue = ((Number) arrayList5.get(i2)).intValue();
                int i11 = i2 + 1;
                byteString = (ByteString) arrayList4.get(i11);
                i4 = i11;
                i5 = iIntValue;
            } else {
                byteString = byteString2;
                i4 = i2;
                i5 = -1;
            }
            if (byteString.getByte(i7) == byteString3.getByte(i7)) {
                int iMin = Math.min(byteString.size(), byteString3.size());
                for (int i12 = i7; i12 < iMin && byteString.getByte(i12) == byteString3.getByte(i12); i12++) {
                    i8++;
                }
                long j3 = 4;
                long j4 = (gVar.b / j3) + j + ((long) 2) + ((long) i8) + 1;
                gVar.t0(-i8);
                gVar.t0(i5);
                int i13 = i7 + i8;
                while (i7 < i13) {
                    gVar.t0(byteString.getByte(i7) & 255);
                    i7++;
                }
                if (i4 + 1 == i3) {
                    if (i13 != ((ByteString) arrayList4.get(i4)).size()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    gVar.t0(((Number) arrayList5.get(i4)).intValue());
                    return;
                } else {
                    g gVar2 = new g();
                    gVar.t0(((int) ((gVar2.b / j3) + j4)) * (-1));
                    a(j4, gVar2, i13, arrayList4, i4, i3, arrayList5);
                    gVar.K(gVar2);
                    return;
                }
            }
            for (int i14 = i4 + 1; i14 < i3; i14++) {
                if (((ByteString) arrayList4.get(i14 - 1)).getByte(i7) != ((ByteString) arrayList4.get(i14)).getByte(i7)) {
                    i9++;
                }
            }
            long j5 = 4;
            long j6 = (gVar.b / j5) + j + ((long) 2) + ((long) (i9 * 2));
            gVar.t0(i9);
            gVar.t0(i5);
            for (int i15 = i4; i15 < i3; i15++) {
                int i16 = ((ByteString) arrayList4.get(i15)).getByte(i7);
                if (i15 == i4 || i16 != ((ByteString) arrayList4.get(i15 - 1)).getByte(i7)) {
                    gVar.t0(i16 & 255);
                }
            }
            g gVar3 = new g();
            int i17 = i4;
            while (i17 < i3) {
                byte b = ((ByteString) arrayList4.get(i17)).getByte(i7);
                int i18 = i17 + 1;
                int i19 = i18;
                while (true) {
                    if (i19 >= i3) {
                        i19 = i3;
                        break;
                    } else if (b != ((ByteString) arrayList4.get(i19)).getByte(i7)) {
                        break;
                    } else {
                        i19++;
                    }
                }
                if (i18 == i19 && i7 + 1 == ((ByteString) arrayList4.get(i17)).size()) {
                    gVar.t0(((Number) arrayList5.get(i17)).intValue());
                    arrayList3 = arrayList5;
                    i6 = i19;
                    j2 = j6;
                } else {
                    gVar.t0(((int) ((gVar3.b / j5) + j6)) * (-1));
                    ArrayList arrayList6 = arrayList5;
                    j2 = j6;
                    i6 = i19;
                    a(j2, gVar3, i7 + 1, arrayList, i17, i6, arrayList6);
                    arrayList4 = arrayList;
                    arrayList3 = arrayList6;
                }
                j6 = j2;
                i17 = i6;
                arrayList5 = arrayList3;
                gVar3 = gVar3;
            }
            gVar.K(gVar3);
        }

        @JvmStatic
        @NotNull
        public static u b(@NotNull ByteString... byteStringArr) throws IOException {
            int i = 0;
            if (byteStringArr.length == 0) {
                return new u(new ByteString[0], new int[]{0, -1});
            }
            ArrayList arrayList = new ArrayList(new kotlin.collections.i(byteStringArr, false));
            kotlin.collections.v.w(arrayList);
            ArrayList arrayList2 = new ArrayList(byteStringArr.length);
            for (ByteString byteString : byteStringArr) {
                arrayList2.add(-1);
            }
            Object[] array = arrayList2.toArray(new Integer[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            Integer[] numArr = (Integer[]) array;
            ArrayList arrayListI = kotlin.collections.r.i((Integer[]) Arrays.copyOf(numArr, numArr.length));
            int length = byteStringArr.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                arrayListI.set(kotlin.collections.r.d(arrayList, byteStringArr[i2]), Integer.valueOf(i3));
                i2++;
                i3++;
            }
            if (((ByteString) arrayList.get(0)).size() <= 0) {
                throw new IllegalArgumentException("the empty byte string is not a supported option");
            }
            int i4 = 0;
            while (i4 < arrayList.size()) {
                ByteString byteString2 = (ByteString) arrayList.get(i4);
                int i5 = i4 + 1;
                int i6 = i5;
                while (i6 < arrayList.size()) {
                    ByteString byteString3 = (ByteString) arrayList.get(i6);
                    if (!byteString3.startsWith(byteString2)) {
                        break;
                    }
                    if (byteString3.size() == byteString2.size()) {
                        throw new IllegalArgumentException(("duplicate option: " + byteString3).toString());
                    }
                    if (((Number) arrayListI.get(i6)).intValue() > ((Number) arrayListI.get(i4)).intValue()) {
                        arrayList.remove(i6);
                        arrayListI.remove(i6);
                    } else {
                        i6++;
                    }
                }
                i4 = i5;
            }
            g gVar = new g();
            a(0L, gVar, 0, arrayList, 0, arrayList.size(), arrayListI);
            int[] iArr = new int[(int) (gVar.b / ((long) 4))];
            while (!gVar.z()) {
                iArr[i] = gVar.S();
                i++;
            }
            Object[] objArrCopyOf = Arrays.copyOf(byteStringArr, byteStringArr.length);
            kotlin.jvm.internal.i.e(objArrCopyOf, "java.util.Arrays.copyOf(this, size)");
            return new u((ByteString[]) objArrCopyOf, iArr);
        }
    }

    public u(ByteString[] byteStringArr, int[] iArr) {
        this.a = byteStringArr;
        this.b = iArr;
    }

    @Override // kotlin.collections.b, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof ByteString) {
            return super.contains((ByteString) obj);
        }
        return false;
    }

    @Override // kotlin.collections.d, java.util.List
    public final Object get(int i) {
        return this.a[i];
    }

    @Override // kotlin.collections.d, kotlin.collections.b
    public final int getSize() {
        return this.a.length;
    }

    @Override // kotlin.collections.d, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof ByteString) {
            return super.indexOf((ByteString) obj);
        }
        return -1;
    }

    @Override // kotlin.collections.d, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof ByteString) {
            return super.lastIndexOf((ByteString) obj);
        }
        return -1;
    }
}
