package z4;

import android.graphics.Color;
import android.util.Log;
import android.util.LruCache;
import androidx.recyclerview.widget.d;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import u5.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f75078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final C1116a f75079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final b f75080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final HashMap<Integer, Integer> f75081d;

    /* JADX INFO: renamed from: z4.a$a, reason: collision with other inner class name */
    public static final class C1116a extends LruCache<Integer, Integer> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.util.LruCache
        public final Integer create(Integer num) {
            int iIntValue = num.intValue();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-107430727")) {
                return (Integer) iSurgeon.surgeon$dispatch("-107430727", new Object[]{this, Integer.valueOf(iIntValue)});
            }
            try {
                return Integer.valueOf(a.a(iIntValue));
            } catch (Exception unused) {
                f.f70365a.d();
                return Integer.valueOf(iIntValue);
            }
        }
    }

    public static final class b extends LruCache<Integer, Boolean> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.util.LruCache
        public final Boolean create(Integer num) {
            int iIntValue = num.intValue();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1435779382")) {
                return (Boolean) iSurgeon.surgeon$dispatch("1435779382", new Object[]{this, Integer.valueOf(iIntValue)});
            }
            try {
                return Boolean.valueOf(a.b(iIntValue));
            } catch (Exception unused) {
                f.f70365a.d();
                return Boolean.FALSE;
            }
        }
    }

    static {
        HashMap<Integer, Integer> map;
        a aVar = new a();
        f75078a = aVar;
        f75079b = new C1116a(256);
        f75080c = new b(256);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-300734413")) {
            map = (HashMap) iSurgeon.surgeon$dispatch("-300734413", new Object[]{aVar});
        } else {
            map = new HashMap<>();
            if (!Log.isLoggable("disableColorMap", 2)) {
                HashMap<String, String> map2 = y4.a.f73732c;
                if (map2 != null) {
                    try {
                        for (Map.Entry<String, String> entry : map2.entrySet()) {
                            map.put(Integer.valueOf(Color.parseColor(entry.getKey())), Integer.valueOf(Color.parseColor(entry.getValue())));
                        }
                    } catch (Exception unused) {
                        f.f70365a.d();
                    }
                }
                map.put(d.a("#FFEAE8", map, d.a("#5D4200", map, d.a("#DB2777", map, d.a("#EC4899", map, d.a("#F472B6", map, d.a("#86EFAC", map, d.a("#10B981", map, d.a("#34D399", map, d.a("#4ADE80", map, d.a("#00A300", map, d.a("#FF336A", map, d.a("#ed2735", map, d.a("#FE1B13", map, d.a("#EB1B23", map, d.a("#FF8A8A", map, d.a("#FF6B6D", map, d.a("#EF4444", map, d.a("#3B2429", map, d.a("#ED2A50", map, d.a("#F00633", map, d.a("#2C2C2C", map, d.a("#2C2C2C", map, d.a("#222527", map, d.a("#AEB0C4", map, d.a("#E6E8F0", map, d.a("#A5A9B8", map, d.a("#D1D5DB", map, d.a("#9CA3AF", map, d.a(CommonSearchBar.FOREGROUND_LIGHT, map, Integer.valueOf(Color.parseColor("#000000")), "#374151"), "#1F2937"), "#606472"), "#191919"), "#666666"), "#F0F3F7"), "#E6E6E6"), "#E8E8E8"), "#F00633"), "#ED2A50"), "#FEEBEF"), "#DC2626"), "#EF4444"), "#F87171"), "#EB1B23"), "#FE1B13"), "#ed2735"), "#FF336A"), "#2AB005"), "#34C759"), "#10B981"), "#059669"), "#6EE7B7"), "#EC4899"), "#DB2777"), "#BE185D"), "#F0C107"), "#FFEAE8"), "#ddf1de"), Integer.valueOf(Color.parseColor("#ddf1de")));
            }
        }
        f75081d = map;
    }

    public static final int a(int i12) {
        Integer num;
        a aVar = f75078a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1181524197")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1181524197", new Object[]{aVar, Integer.valueOf(i12)})).intValue();
        }
        Integer numValueOf = Integer.valueOf(i12);
        HashMap<Integer, Integer> map = f75081d;
        Integer num2 = map.get(numValueOf);
        if (num2 != null) {
            if (f.f70365a.d()) {
                StringBuilder sb2 = new StringBuilder("AHE_Snapshot_: ");
                sb2.append("AHESnapshotCanvas AHEColorInversionHelper: ColorMap ARGB mapping - Original: #" + ((Object) Integer.toHexString(i12)) + " -> Mapped: #" + ((Object) Integer.toHexString(num2.intValue())));
                System.out.println((Object) sb2.toString());
            }
            return num2.intValue();
        }
        int iE = aVar.e(i12);
        if (iE != i12 && (num = map.get(Integer.valueOf(iE))) != null) {
            int iAlpha = (Color.alpha(i12) << 24) | (num.intValue() & AHEWidgetNode.MEASURED_SIZE_MASK);
            if (f.f70365a.d()) {
                StringBuilder sb3 = new StringBuilder("AHE_Snapshot_: ");
                sb3.append("AHESnapshotCanvas AHEColorInversionHelper: ColorMap RGB mapping - Original: #" + ((Object) Integer.toHexString(i12)) + " (normalized: #" + ((Object) Integer.toHexString(iE)) + ") -> Mapped: #" + ((Object) Integer.toHexString(iAlpha)));
                System.out.println((Object) sb3.toString());
            }
            return iAlpha;
        }
        int iAlpha2 = Color.alpha(i12);
        float[] fArr = new float[3];
        Color.RGBToHSV(Color.red(i12), Color.green(i12), Color.blue(i12), fArr);
        float f12 = fArr[0];
        float f13 = fArr[1];
        float f14 = fArr[2];
        boolean zD = aVar.d(f12, f13, f14);
        boolean z12 = f13 > 0.8f;
        boolean z13 = f13 > 0.6f;
        float f15 = 0.5f;
        if (zD && z12 && f14 > 0.8f) {
            float fMax = Math.max(0.3f, f14 - 0.5f);
            int iHSVToColor = Color.HSVToColor(iAlpha2, new float[]{f12, f13, fMax});
            if (f.f70365a.d()) {
                StringBuilder sb4 = new StringBuilder("AHE_Snapshot_: ");
                StringBuilder sb5 = new StringBuilder("AHESnapshotCanvas AHEColorInversionHelper: Brand color protection (high saturation) - Original: 0x");
                sb5.append((Object) Integer.toHexString(i12));
                sb5.append(" (HSV: H=");
                sb5.append((int) f12);
                sb5.append(", S=");
                float f16 = 100;
                sb5.append((int) (f13 * f16));
                sb5.append("%, V=");
                sb5.append((int) (f14 * f16));
                sb5.append("%) -> Adjusted: #");
                sb5.append((Object) Integer.toHexString(iHSVToColor));
                sb5.append(" (V=");
                sb5.append((int) (fMax * f16));
                sb5.append("%)");
                sb4.append(sb5.toString());
                System.out.println((Object) sb4.toString());
            }
            return iHSVToColor;
        }
        if (zD && z13) {
            f15 = 0.85f;
        } else if (z13) {
            f15 = 0.7f;
        }
        if (f14 <= f15 || !z12) {
            if (f.f70365a.d()) {
                StringBuilder sb6 = new StringBuilder("AHE_Snapshot_: ");
                StringBuilder sb7 = new StringBuilder("AHESnapshotCanvas AHEColorInversionHelper: Color preserved - 0x");
                sb7.append((Object) Integer.toHexString(i12));
                sb7.append(" (HSV: H=");
                sb7.append((int) f12);
                sb7.append(", S=");
                float f17 = 100;
                sb7.append((int) (f13 * f17));
                sb7.append("%, V=");
                sb7.append((int) (f14 * f17));
                sb7.append("%) [BrandColor: ");
                sb7.append(zD);
                sb7.append(", HighSat: ");
                sb7.append(z12);
                sb7.append(", Threshold: ");
                sb7.append((int) (f17 * f15));
                sb7.append("%]");
                sb6.append(sb7.toString());
                System.out.println((Object) sb6.toString());
            }
            return i12;
        }
        float fMax2 = Math.max(0.2f, 1.0f - f14);
        float fMax3 = Math.max(0.6f, f13 * 0.8f);
        int iHSVToColor2 = Color.HSVToColor(iAlpha2, new float[]{f12, fMax3, fMax2});
        if (f.f70365a.d()) {
            StringBuilder sb8 = new StringBuilder("AHE_Snapshot_: ");
            StringBuilder sb9 = new StringBuilder("AHESnapshotCanvas AHEColorInversionHelper: Intelligent HSV inversion (high saturation) - Original: 0x");
            sb9.append((Object) Integer.toHexString(i12));
            sb9.append(" (HSV: H=");
            int i13 = (int) f12;
            sb9.append(i13);
            sb9.append(", S=");
            float f18 = 100;
            sb9.append((int) (f13 * f18));
            sb9.append("%, V=");
            sb9.append((int) (f14 * f18));
            sb9.append("%) -> Inverted: #");
            sb9.append((Object) Integer.toHexString(iHSVToColor2));
            sb9.append(" (H=");
            sb9.append(i13);
            sb9.append(", S=");
            sb9.append((int) (fMax3 * f18));
            sb9.append("%, V=");
            sb9.append((int) (fMax2 * f18));
            sb9.append("%)");
            sb8.append(sb9.toString());
            System.out.println((Object) sb8.toString());
        }
        return iHSVToColor2;
    }

    public static final boolean b(int i12) {
        float f12;
        a aVar = f75078a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1311520607")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1311520607", new Object[]{aVar, Integer.valueOf(i12)})).booleanValue();
        }
        Integer numValueOf = Integer.valueOf(i12);
        HashMap<Integer, Integer> map = f75081d;
        if (!map.containsKey(numValueOf)) {
            int iE = aVar.e(i12);
            if (iE == i12 || !map.containsKey(Integer.valueOf(iE))) {
                int iAlpha = Color.alpha(i12);
                int iRed = Color.red(i12);
                int iGreen = Color.green(i12);
                int iBlue = Color.blue(i12);
                if (iAlpha >= 50) {
                    float[] fArr = new float[3];
                    Color.RGBToHSV(iRed, iGreen, iBlue, fArr);
                    float f13 = fArr[0];
                    float f14 = fArr[1];
                    float f15 = fArr[2];
                    boolean zD = aVar.d(f13, f14, f15);
                    boolean z12 = f14 > 0.8f;
                    boolean z13 = f14 > 0.6f;
                    if (!zD || !z12) {
                        if (zD && z13) {
                            f12 = 0.85f;
                        } else {
                            f12 = z13 ? 0.7f : 0.5f;
                        }
                        if (f15 > f12) {
                            if (!f.f70365a.d()) {
                                return true;
                            }
                            StringBuilder sb2 = new StringBuilder("AHE_Snapshot_: ");
                            StringBuilder sb3 = new StringBuilder("AHESnapshotCanvas AHEColorInversionHelper: System-level shouldInvert check - Color: 0x");
                            sb3.append((Object) Integer.toHexString(i12));
                            sb3.append(" (HSV: H=");
                            sb3.append((int) f13);
                            sb3.append(", S=");
                            float f16 = 100;
                            sb3.append((int) (f14 * f16));
                            sb3.append("%, V=");
                            sb3.append((int) (f15 * f16));
                            sb3.append("%) -> ShouldInvert: true [BrandColor: ");
                            sb3.append(zD);
                            sb3.append(", HighSat: ");
                            sb3.append(z12);
                            sb3.append(", Threshold: ");
                            sb3.append((int) (f12 * f16));
                            sb3.append("%]");
                            sb2.append(sb3.toString());
                            System.out.println((Object) sb2.toString());
                            return true;
                        }
                        if (!f.f70365a.d()) {
                            return false;
                        }
                        StringBuilder sb4 = new StringBuilder("AHE_Snapshot_: ");
                        StringBuilder sb5 = new StringBuilder("AHESnapshotCanvas AHEColorInversionHelper: System-level shouldInvert check - Color: 0x");
                        sb5.append((Object) Integer.toHexString(i12));
                        sb5.append(" (HSV: H=");
                        sb5.append((int) f13);
                        sb5.append(", S=");
                        float f17 = 100;
                        sb5.append((int) (f14 * f17));
                        sb5.append("%, V=");
                        sb5.append((int) (f15 * f17));
                        sb5.append("%) -> ShouldInvert: false [BrandColor: ");
                        sb5.append(zD);
                        sb5.append(", HighSat: ");
                        sb5.append(z12);
                        sb5.append(", Threshold: ");
                        sb5.append((int) (f12 * f17));
                        sb5.append("%]");
                        sb4.append(sb5.toString());
                        System.out.println((Object) sb4.toString());
                        return false;
                    }
                    if (f15 <= 0.8f) {
                        if (!f.f70365a.d()) {
                            return false;
                        }
                        StringBuilder sb6 = new StringBuilder("AHE_Snapshot_: ");
                        StringBuilder sb7 = new StringBuilder("AHESnapshotCanvas AHEColorInversionHelper: Brand color protection shouldInvert (preserved) - Color: 0x");
                        sb7.append((Object) Integer.toHexString(i12));
                        sb7.append(" (HSV: H=");
                        sb7.append((int) f13);
                        sb7.append(", S=");
                        float f18 = 100;
                        sb7.append((int) (f14 * f18));
                        sb7.append("%, V=");
                        sb7.append((int) (f15 * f18));
                        sb7.append("%) -> ShouldInvert: false (brand color preserved)");
                        sb6.append(sb7.toString());
                        System.out.println((Object) sb6.toString());
                        return false;
                    }
                    if (f.f70365a.d()) {
                        StringBuilder sb8 = new StringBuilder("AHE_Snapshot_: ");
                        StringBuilder sb9 = new StringBuilder("AHESnapshotCanvas AHEColorInversionHelper: Brand color protection shouldInvert (high saturation) - Color: 0x");
                        sb9.append((Object) Integer.toHexString(i12));
                        sb9.append(" (HSV: H=");
                        sb9.append((int) f13);
                        sb9.append(", S=");
                        float f19 = 100;
                        sb9.append((int) (f14 * f19));
                        sb9.append("%, V=");
                        sb9.append((int) (f15 * f19));
                        sb9.append("%) -> ShouldInvert: true (brand color adjustment)");
                        sb8.append(sb9.toString());
                        System.out.println((Object) sb8.toString());
                        return true;
                    }
                }
            } else if (f.f70365a.d()) {
                StringBuilder sb10 = new StringBuilder("AHE_Snapshot_: ");
                sb10.append("AHESnapshotCanvas AHEColorInversionHelper: ColorMap RGB found - Color: 0x" + ((Object) Integer.toHexString(i12)) + " (normalized: 0x" + ((Object) Integer.toHexString(iE)) + ") -> ShouldInvert: true (from colorMap)");
                System.out.println((Object) sb10.toString());
                return true;
            }
        } else if (f.f70365a.d()) {
            StringBuilder sb11 = new StringBuilder("AHE_Snapshot_: ");
            sb11.append("AHESnapshotCanvas AHEColorInversionHelper: ColorMap ARGB found - Color: 0x" + ((Object) Integer.toHexString(i12)) + " -> ShouldInvert: true (from colorMap)");
            System.out.println((Object) sb11.toString());
            return true;
        }
        return true;
    }

    public final int c(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-276990391")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-276990391", new Object[]{this, Integer.valueOf(i12)})).intValue();
        }
        Integer num = f75079b.get(Integer.valueOf(i12));
        i.e(num, "globalColorInversionCache.get(color)");
        return num.intValue();
    }

    public final boolean d(float f12, float f13, float f14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "153196293")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("153196293", new Object[]{this, Float.valueOf(f12), Float.valueOf(f13), Float.valueOf(f14)})).booleanValue();
        }
        return f13 >= 0.6f && f14 >= 0.4f && ((f12 >= 0.0f && f12 <= 30.0f) || ((f12 >= 30.0f && f12 <= 90.0f) || ((f12 >= 90.0f && f12 <= 150.0f) || ((f12 >= 180.0f && f12 <= 270.0f) || ((f12 >= 270.0f && f12 <= 330.0f) || (f12 >= 330.0f && f12 <= 360.0f)))))) && f13 > 0.7f && f14 > 0.5f;
    }

    public final int e(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1061312460")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1061312460", new Object[]{this, Integer.valueOf(i12)})).intValue();
        }
        return Color.alpha(i12) == 255 ? i12 & AHEWidgetNode.MEASURED_SIZE_MASK : i12;
    }

    public final boolean f(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "429859388")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("429859388", new Object[]{this, Integer.valueOf(i12)})).booleanValue();
        }
        Boolean bool = f75080c.get(Integer.valueOf(i12));
        i.e(bool, "globalShouldInvertCache.get(color)");
        return bool.booleanValue();
    }
}
