package u70;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.galaxy.datamodel.imp.GalaxyComponent;
import com.aliexpress.android.moduleaisku.util.u;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel;
import com.aliexpress.android.moduleaisku.viewmodel.a3;
import com.aliexpress.android.moduleaisku.viewmodel.b3;
import com.aliexpress.android.moduleaisku.viewmodel.q0;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.module.productdesc.service.pojo.ProductDesc;
import com.aliexpress.module.productdesc.service.pojo.ProductStandardDesc;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.collections.y;
import kotlin.jvm.internal.Ref;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j extends b3 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public JSONObject a;

    @Override // com.aliexpress.android.moduleaisku.viewmodel.b3
    @NotNull
    public final List<String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-111257095") ? (List) iSurgeon.surgeon$dispatch("-111257095", new Object[]{this}) : r.g(new String[]{"galaxy_item_desc", "main_properties_desc_europe"});
    }

    /* JADX WARN: Code duplicated, block: B:100:0x019f A[Catch: all -> 0x0047, TryCatch #2 {all -> 0x0047, blocks: (B:7:0x0039, B:9:0x003f, B:39:0x00aa, B:42:0x00b1, B:44:0x00b5, B:46:0x00bb, B:48:0x00c5, B:50:0x00cb, B:52:0x00d4, B:54:0x00da, B:56:0x00e4, B:58:0x00ea, B:60:0x00f4, B:62:0x00fa, B:65:0x0105, B:66:0x0109, B:68:0x010f, B:70:0x0117, B:73:0x011e, B:75:0x012c, B:79:0x013a, B:81:0x013e, B:84:0x0145, B:86:0x014e, B:88:0x0159, B:91:0x016f, B:92:0x0181, B:94:0x0187, B:97:0x0195, B:99:0x019b, B:111:0x01d0, B:114:0x01d7, B:116:0x01de, B:119:0x01e8, B:121:0x01ee, B:131:0x0212, B:134:0x021a, B:136:0x021e, B:139:0x022d, B:140:0x0233, B:142:0x0239, B:144:0x0241, B:146:0x0256, B:148:0x0262, B:150:0x026a, B:152:0x026e, B:154:0x02a9, B:155:0x02ac, B:138:0x0226, B:130:0x020a, B:156:0x02ad, B:100:0x019f, B:102:0x01a5, B:103:0x01b2, B:105:0x01b8, B:108:0x01c6, B:110:0x01cc, B:157:0x02b0, B:38:0x00a2, B:122:0x01f3, B:124:0x01f9, B:128:0x0205, B:16:0x004f, B:18:0x0058, B:20:0x005f, B:36:0x009d, B:24:0x006a, B:26:0x0073, B:28:0x007a, B:30:0x0085, B:32:0x008e, B:34:0x0095), top: B:165:0x0039, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:102:0x01a5 A[Catch: all -> 0x0047, TryCatch #2 {all -> 0x0047, blocks: (B:7:0x0039, B:9:0x003f, B:39:0x00aa, B:42:0x00b1, B:44:0x00b5, B:46:0x00bb, B:48:0x00c5, B:50:0x00cb, B:52:0x00d4, B:54:0x00da, B:56:0x00e4, B:58:0x00ea, B:60:0x00f4, B:62:0x00fa, B:65:0x0105, B:66:0x0109, B:68:0x010f, B:70:0x0117, B:73:0x011e, B:75:0x012c, B:79:0x013a, B:81:0x013e, B:84:0x0145, B:86:0x014e, B:88:0x0159, B:91:0x016f, B:92:0x0181, B:94:0x0187, B:97:0x0195, B:99:0x019b, B:111:0x01d0, B:114:0x01d7, B:116:0x01de, B:119:0x01e8, B:121:0x01ee, B:131:0x0212, B:134:0x021a, B:136:0x021e, B:139:0x022d, B:140:0x0233, B:142:0x0239, B:144:0x0241, B:146:0x0256, B:148:0x0262, B:150:0x026a, B:152:0x026e, B:154:0x02a9, B:155:0x02ac, B:138:0x0226, B:130:0x020a, B:156:0x02ad, B:100:0x019f, B:102:0x01a5, B:103:0x01b2, B:105:0x01b8, B:108:0x01c6, B:110:0x01cc, B:157:0x02b0, B:38:0x00a2, B:122:0x01f3, B:124:0x01f9, B:128:0x0205, B:16:0x004f, B:18:0x0058, B:20:0x005f, B:36:0x009d, B:24:0x006a, B:26:0x0073, B:28:0x007a, B:30:0x0085, B:32:0x008e, B:34:0x0095), top: B:165:0x0039, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x01b8 A[Catch: all -> 0x0047, TryCatch #2 {all -> 0x0047, blocks: (B:7:0x0039, B:9:0x003f, B:39:0x00aa, B:42:0x00b1, B:44:0x00b5, B:46:0x00bb, B:48:0x00c5, B:50:0x00cb, B:52:0x00d4, B:54:0x00da, B:56:0x00e4, B:58:0x00ea, B:60:0x00f4, B:62:0x00fa, B:65:0x0105, B:66:0x0109, B:68:0x010f, B:70:0x0117, B:73:0x011e, B:75:0x012c, B:79:0x013a, B:81:0x013e, B:84:0x0145, B:86:0x014e, B:88:0x0159, B:91:0x016f, B:92:0x0181, B:94:0x0187, B:97:0x0195, B:99:0x019b, B:111:0x01d0, B:114:0x01d7, B:116:0x01de, B:119:0x01e8, B:121:0x01ee, B:131:0x0212, B:134:0x021a, B:136:0x021e, B:139:0x022d, B:140:0x0233, B:142:0x0239, B:144:0x0241, B:146:0x0256, B:148:0x0262, B:150:0x026a, B:152:0x026e, B:154:0x02a9, B:155:0x02ac, B:138:0x0226, B:130:0x020a, B:156:0x02ad, B:100:0x019f, B:102:0x01a5, B:103:0x01b2, B:105:0x01b8, B:108:0x01c6, B:110:0x01cc, B:157:0x02b0, B:38:0x00a2, B:122:0x01f3, B:124:0x01f9, B:128:0x0205, B:16:0x004f, B:18:0x0058, B:20:0x005f, B:36:0x009d, B:24:0x006a, B:26:0x0073, B:28:0x007a, B:30:0x0085, B:32:0x008e, B:34:0x0095), top: B:165:0x0039, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:114:0x01d7 A[Catch: all -> 0x0047, TRY_ENTER, TryCatch #2 {all -> 0x0047, blocks: (B:7:0x0039, B:9:0x003f, B:39:0x00aa, B:42:0x00b1, B:44:0x00b5, B:46:0x00bb, B:48:0x00c5, B:50:0x00cb, B:52:0x00d4, B:54:0x00da, B:56:0x00e4, B:58:0x00ea, B:60:0x00f4, B:62:0x00fa, B:65:0x0105, B:66:0x0109, B:68:0x010f, B:70:0x0117, B:73:0x011e, B:75:0x012c, B:79:0x013a, B:81:0x013e, B:84:0x0145, B:86:0x014e, B:88:0x0159, B:91:0x016f, B:92:0x0181, B:94:0x0187, B:97:0x0195, B:99:0x019b, B:111:0x01d0, B:114:0x01d7, B:116:0x01de, B:119:0x01e8, B:121:0x01ee, B:131:0x0212, B:134:0x021a, B:136:0x021e, B:139:0x022d, B:140:0x0233, B:142:0x0239, B:144:0x0241, B:146:0x0256, B:148:0x0262, B:150:0x026a, B:152:0x026e, B:154:0x02a9, B:155:0x02ac, B:138:0x0226, B:130:0x020a, B:156:0x02ad, B:100:0x019f, B:102:0x01a5, B:103:0x01b2, B:105:0x01b8, B:108:0x01c6, B:110:0x01cc, B:157:0x02b0, B:38:0x00a2, B:122:0x01f3, B:124:0x01f9, B:128:0x0205, B:16:0x004f, B:18:0x0058, B:20:0x005f, B:36:0x009d, B:24:0x006a, B:26:0x0073, B:28:0x007a, B:30:0x0085, B:32:0x008e, B:34:0x0095), top: B:165:0x0039, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:124:0x01f9 A[Catch: all -> 0x0201, TryCatch #0 {all -> 0x0201, blocks: (B:122:0x01f3, B:124:0x01f9, B:128:0x0205), top: B:161:0x01f3, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x0203  */
    /* JADX WARN: Code duplicated, block: B:133:0x0218  */
    /* JADX WARN: Code duplicated, block: B:138:0x0226 A[Catch: all -> 0x0047, TryCatch #2 {all -> 0x0047, blocks: (B:7:0x0039, B:9:0x003f, B:39:0x00aa, B:42:0x00b1, B:44:0x00b5, B:46:0x00bb, B:48:0x00c5, B:50:0x00cb, B:52:0x00d4, B:54:0x00da, B:56:0x00e4, B:58:0x00ea, B:60:0x00f4, B:62:0x00fa, B:65:0x0105, B:66:0x0109, B:68:0x010f, B:70:0x0117, B:73:0x011e, B:75:0x012c, B:79:0x013a, B:81:0x013e, B:84:0x0145, B:86:0x014e, B:88:0x0159, B:91:0x016f, B:92:0x0181, B:94:0x0187, B:97:0x0195, B:99:0x019b, B:111:0x01d0, B:114:0x01d7, B:116:0x01de, B:119:0x01e8, B:121:0x01ee, B:131:0x0212, B:134:0x021a, B:136:0x021e, B:139:0x022d, B:140:0x0233, B:142:0x0239, B:144:0x0241, B:146:0x0256, B:148:0x0262, B:150:0x026a, B:152:0x026e, B:154:0x02a9, B:155:0x02ac, B:138:0x0226, B:130:0x020a, B:156:0x02ad, B:100:0x019f, B:102:0x01a5, B:103:0x01b2, B:105:0x01b8, B:108:0x01c6, B:110:0x01cc, B:157:0x02b0, B:38:0x00a2, B:122:0x01f3, B:124:0x01f9, B:128:0x0205, B:16:0x004f, B:18:0x0058, B:20:0x005f, B:36:0x009d, B:24:0x006a, B:26:0x0073, B:28:0x007a, B:30:0x0085, B:32:0x008e, B:34:0x0095), top: B:165:0x0039, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:142:0x0239 A[Catch: all -> 0x0047, TryCatch #2 {all -> 0x0047, blocks: (B:7:0x0039, B:9:0x003f, B:39:0x00aa, B:42:0x00b1, B:44:0x00b5, B:46:0x00bb, B:48:0x00c5, B:50:0x00cb, B:52:0x00d4, B:54:0x00da, B:56:0x00e4, B:58:0x00ea, B:60:0x00f4, B:62:0x00fa, B:65:0x0105, B:66:0x0109, B:68:0x010f, B:70:0x0117, B:73:0x011e, B:75:0x012c, B:79:0x013a, B:81:0x013e, B:84:0x0145, B:86:0x014e, B:88:0x0159, B:91:0x016f, B:92:0x0181, B:94:0x0187, B:97:0x0195, B:99:0x019b, B:111:0x01d0, B:114:0x01d7, B:116:0x01de, B:119:0x01e8, B:121:0x01ee, B:131:0x0212, B:134:0x021a, B:136:0x021e, B:139:0x022d, B:140:0x0233, B:142:0x0239, B:144:0x0241, B:146:0x0256, B:148:0x0262, B:150:0x026a, B:152:0x026e, B:154:0x02a9, B:155:0x02ac, B:138:0x0226, B:130:0x020a, B:156:0x02ad, B:100:0x019f, B:102:0x01a5, B:103:0x01b2, B:105:0x01b8, B:108:0x01c6, B:110:0x01cc, B:157:0x02b0, B:38:0x00a2, B:122:0x01f3, B:124:0x01f9, B:128:0x0205, B:16:0x004f, B:18:0x0058, B:20:0x005f, B:36:0x009d, B:24:0x006a, B:26:0x0073, B:28:0x007a, B:30:0x0085, B:32:0x008e, B:34:0x0095), top: B:165:0x0039, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x0241 A[Catch: all -> 0x0047, TryCatch #2 {all -> 0x0047, blocks: (B:7:0x0039, B:9:0x003f, B:39:0x00aa, B:42:0x00b1, B:44:0x00b5, B:46:0x00bb, B:48:0x00c5, B:50:0x00cb, B:52:0x00d4, B:54:0x00da, B:56:0x00e4, B:58:0x00ea, B:60:0x00f4, B:62:0x00fa, B:65:0x0105, B:66:0x0109, B:68:0x010f, B:70:0x0117, B:73:0x011e, B:75:0x012c, B:79:0x013a, B:81:0x013e, B:84:0x0145, B:86:0x014e, B:88:0x0159, B:91:0x016f, B:92:0x0181, B:94:0x0187, B:97:0x0195, B:99:0x019b, B:111:0x01d0, B:114:0x01d7, B:116:0x01de, B:119:0x01e8, B:121:0x01ee, B:131:0x0212, B:134:0x021a, B:136:0x021e, B:139:0x022d, B:140:0x0233, B:142:0x0239, B:144:0x0241, B:146:0x0256, B:148:0x0262, B:150:0x026a, B:152:0x026e, B:154:0x02a9, B:155:0x02ac, B:138:0x0226, B:130:0x020a, B:156:0x02ad, B:100:0x019f, B:102:0x01a5, B:103:0x01b2, B:105:0x01b8, B:108:0x01c6, B:110:0x01cc, B:157:0x02b0, B:38:0x00a2, B:122:0x01f3, B:124:0x01f9, B:128:0x0205, B:16:0x004f, B:18:0x0058, B:20:0x005f, B:36:0x009d, B:24:0x006a, B:26:0x0073, B:28:0x007a, B:30:0x0085, B:32:0x008e, B:34:0x0095), top: B:165:0x0039, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:166:0x0136 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x019b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x0181 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x02a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x01cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:0x01b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0068  */
    /* JADX WARN: Code duplicated, block: B:29:0x0083 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0085 A[Catch: all -> 0x0066, TryCatch #1 {all -> 0x0066, blocks: (B:16:0x004f, B:18:0x0058, B:20:0x005f, B:36:0x009d, B:24:0x006a, B:26:0x0073, B:28:0x007a, B:30:0x0085, B:32:0x008e, B:34:0x0095), top: B:163:0x004f, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x009c  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b5 A[Catch: all -> 0x0047, TryCatch #2 {all -> 0x0047, blocks: (B:7:0x0039, B:9:0x003f, B:39:0x00aa, B:42:0x00b1, B:44:0x00b5, B:46:0x00bb, B:48:0x00c5, B:50:0x00cb, B:52:0x00d4, B:54:0x00da, B:56:0x00e4, B:58:0x00ea, B:60:0x00f4, B:62:0x00fa, B:65:0x0105, B:66:0x0109, B:68:0x010f, B:70:0x0117, B:73:0x011e, B:75:0x012c, B:79:0x013a, B:81:0x013e, B:84:0x0145, B:86:0x014e, B:88:0x0159, B:91:0x016f, B:92:0x0181, B:94:0x0187, B:97:0x0195, B:99:0x019b, B:111:0x01d0, B:114:0x01d7, B:116:0x01de, B:119:0x01e8, B:121:0x01ee, B:131:0x0212, B:134:0x021a, B:136:0x021e, B:139:0x022d, B:140:0x0233, B:142:0x0239, B:144:0x0241, B:146:0x0256, B:148:0x0262, B:150:0x026a, B:152:0x026e, B:154:0x02a9, B:155:0x02ac, B:138:0x0226, B:130:0x020a, B:156:0x02ad, B:100:0x019f, B:102:0x01a5, B:103:0x01b2, B:105:0x01b8, B:108:0x01c6, B:110:0x01cc, B:157:0x02b0, B:38:0x00a2, B:122:0x01f3, B:124:0x01f9, B:128:0x0205, B:16:0x004f, B:18:0x0058, B:20:0x005f, B:36:0x009d, B:24:0x006a, B:26:0x0073, B:28:0x007a, B:30:0x0085, B:32:0x008e, B:34:0x0095), top: B:165:0x0039, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00bb A[Catch: all -> 0x0047, TryCatch #2 {all -> 0x0047, blocks: (B:7:0x0039, B:9:0x003f, B:39:0x00aa, B:42:0x00b1, B:44:0x00b5, B:46:0x00bb, B:48:0x00c5, B:50:0x00cb, B:52:0x00d4, B:54:0x00da, B:56:0x00e4, B:58:0x00ea, B:60:0x00f4, B:62:0x00fa, B:65:0x0105, B:66:0x0109, B:68:0x010f, B:70:0x0117, B:73:0x011e, B:75:0x012c, B:79:0x013a, B:81:0x013e, B:84:0x0145, B:86:0x014e, B:88:0x0159, B:91:0x016f, B:92:0x0181, B:94:0x0187, B:97:0x0195, B:99:0x019b, B:111:0x01d0, B:114:0x01d7, B:116:0x01de, B:119:0x01e8, B:121:0x01ee, B:131:0x0212, B:134:0x021a, B:136:0x021e, B:139:0x022d, B:140:0x0233, B:142:0x0239, B:144:0x0241, B:146:0x0256, B:148:0x0262, B:150:0x026a, B:152:0x026e, B:154:0x02a9, B:155:0x02ac, B:138:0x0226, B:130:0x020a, B:156:0x02ad, B:100:0x019f, B:102:0x01a5, B:103:0x01b2, B:105:0x01b8, B:108:0x01c6, B:110:0x01cc, B:157:0x02b0, B:38:0x00a2, B:122:0x01f3, B:124:0x01f9, B:128:0x0205, B:16:0x004f, B:18:0x0058, B:20:0x005f, B:36:0x009d, B:24:0x006a, B:26:0x0073, B:28:0x007a, B:30:0x0085, B:32:0x008e, B:34:0x0095), top: B:165:0x0039, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cb A[Catch: all -> 0x0047, TryCatch #2 {all -> 0x0047, blocks: (B:7:0x0039, B:9:0x003f, B:39:0x00aa, B:42:0x00b1, B:44:0x00b5, B:46:0x00bb, B:48:0x00c5, B:50:0x00cb, B:52:0x00d4, B:54:0x00da, B:56:0x00e4, B:58:0x00ea, B:60:0x00f4, B:62:0x00fa, B:65:0x0105, B:66:0x0109, B:68:0x010f, B:70:0x0117, B:73:0x011e, B:75:0x012c, B:79:0x013a, B:81:0x013e, B:84:0x0145, B:86:0x014e, B:88:0x0159, B:91:0x016f, B:92:0x0181, B:94:0x0187, B:97:0x0195, B:99:0x019b, B:111:0x01d0, B:114:0x01d7, B:116:0x01de, B:119:0x01e8, B:121:0x01ee, B:131:0x0212, B:134:0x021a, B:136:0x021e, B:139:0x022d, B:140:0x0233, B:142:0x0239, B:144:0x0241, B:146:0x0256, B:148:0x0262, B:150:0x026a, B:152:0x026e, B:154:0x02a9, B:155:0x02ac, B:138:0x0226, B:130:0x020a, B:156:0x02ad, B:100:0x019f, B:102:0x01a5, B:103:0x01b2, B:105:0x01b8, B:108:0x01c6, B:110:0x01cc, B:157:0x02b0, B:38:0x00a2, B:122:0x01f3, B:124:0x01f9, B:128:0x0205, B:16:0x004f, B:18:0x0058, B:20:0x005f, B:36:0x009d, B:24:0x006a, B:26:0x0073, B:28:0x007a, B:30:0x0085, B:32:0x008e, B:34:0x0095), top: B:165:0x0039, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:54:0x00da A[Catch: all -> 0x0047, TryCatch #2 {all -> 0x0047, blocks: (B:7:0x0039, B:9:0x003f, B:39:0x00aa, B:42:0x00b1, B:44:0x00b5, B:46:0x00bb, B:48:0x00c5, B:50:0x00cb, B:52:0x00d4, B:54:0x00da, B:56:0x00e4, B:58:0x00ea, B:60:0x00f4, B:62:0x00fa, B:65:0x0105, B:66:0x0109, B:68:0x010f, B:70:0x0117, B:73:0x011e, B:75:0x012c, B:79:0x013a, B:81:0x013e, B:84:0x0145, B:86:0x014e, B:88:0x0159, B:91:0x016f, B:92:0x0181, B:94:0x0187, B:97:0x0195, B:99:0x019b, B:111:0x01d0, B:114:0x01d7, B:116:0x01de, B:119:0x01e8, B:121:0x01ee, B:131:0x0212, B:134:0x021a, B:136:0x021e, B:139:0x022d, B:140:0x0233, B:142:0x0239, B:144:0x0241, B:146:0x0256, B:148:0x0262, B:150:0x026a, B:152:0x026e, B:154:0x02a9, B:155:0x02ac, B:138:0x0226, B:130:0x020a, B:156:0x02ad, B:100:0x019f, B:102:0x01a5, B:103:0x01b2, B:105:0x01b8, B:108:0x01c6, B:110:0x01cc, B:157:0x02b0, B:38:0x00a2, B:122:0x01f3, B:124:0x01f9, B:128:0x0205, B:16:0x004f, B:18:0x0058, B:20:0x005f, B:36:0x009d, B:24:0x006a, B:26:0x0073, B:28:0x007a, B:30:0x0085, B:32:0x008e, B:34:0x0095), top: B:165:0x0039, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ea A[Catch: all -> 0x0047, TryCatch #2 {all -> 0x0047, blocks: (B:7:0x0039, B:9:0x003f, B:39:0x00aa, B:42:0x00b1, B:44:0x00b5, B:46:0x00bb, B:48:0x00c5, B:50:0x00cb, B:52:0x00d4, B:54:0x00da, B:56:0x00e4, B:58:0x00ea, B:60:0x00f4, B:62:0x00fa, B:65:0x0105, B:66:0x0109, B:68:0x010f, B:70:0x0117, B:73:0x011e, B:75:0x012c, B:79:0x013a, B:81:0x013e, B:84:0x0145, B:86:0x014e, B:88:0x0159, B:91:0x016f, B:92:0x0181, B:94:0x0187, B:97:0x0195, B:99:0x019b, B:111:0x01d0, B:114:0x01d7, B:116:0x01de, B:119:0x01e8, B:121:0x01ee, B:131:0x0212, B:134:0x021a, B:136:0x021e, B:139:0x022d, B:140:0x0233, B:142:0x0239, B:144:0x0241, B:146:0x0256, B:148:0x0262, B:150:0x026a, B:152:0x026e, B:154:0x02a9, B:155:0x02ac, B:138:0x0226, B:130:0x020a, B:156:0x02ad, B:100:0x019f, B:102:0x01a5, B:103:0x01b2, B:105:0x01b8, B:108:0x01c6, B:110:0x01cc, B:157:0x02b0, B:38:0x00a2, B:122:0x01f3, B:124:0x01f9, B:128:0x0205, B:16:0x004f, B:18:0x0058, B:20:0x005f, B:36:0x009d, B:24:0x006a, B:26:0x0073, B:28:0x007a, B:30:0x0085, B:32:0x008e, B:34:0x0095), top: B:165:0x0039, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00fa A[Catch: all -> 0x0047, TryCatch #2 {all -> 0x0047, blocks: (B:7:0x0039, B:9:0x003f, B:39:0x00aa, B:42:0x00b1, B:44:0x00b5, B:46:0x00bb, B:48:0x00c5, B:50:0x00cb, B:52:0x00d4, B:54:0x00da, B:56:0x00e4, B:58:0x00ea, B:60:0x00f4, B:62:0x00fa, B:65:0x0105, B:66:0x0109, B:68:0x010f, B:70:0x0117, B:73:0x011e, B:75:0x012c, B:79:0x013a, B:81:0x013e, B:84:0x0145, B:86:0x014e, B:88:0x0159, B:91:0x016f, B:92:0x0181, B:94:0x0187, B:97:0x0195, B:99:0x019b, B:111:0x01d0, B:114:0x01d7, B:116:0x01de, B:119:0x01e8, B:121:0x01ee, B:131:0x0212, B:134:0x021a, B:136:0x021e, B:139:0x022d, B:140:0x0233, B:142:0x0239, B:144:0x0241, B:146:0x0256, B:148:0x0262, B:150:0x026a, B:152:0x026e, B:154:0x02a9, B:155:0x02ac, B:138:0x0226, B:130:0x020a, B:156:0x02ad, B:100:0x019f, B:102:0x01a5, B:103:0x01b2, B:105:0x01b8, B:108:0x01c6, B:110:0x01cc, B:157:0x02b0, B:38:0x00a2, B:122:0x01f3, B:124:0x01f9, B:128:0x0205, B:16:0x004f, B:18:0x0058, B:20:0x005f, B:36:0x009d, B:24:0x006a, B:26:0x0073, B:28:0x007a, B:30:0x0085, B:32:0x008e, B:34:0x0095), top: B:165:0x0039, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0102  */
    /* JADX WARN: Code duplicated, block: B:65:0x0105 A[Catch: all -> 0x0047, TryCatch #2 {all -> 0x0047, blocks: (B:7:0x0039, B:9:0x003f, B:39:0x00aa, B:42:0x00b1, B:44:0x00b5, B:46:0x00bb, B:48:0x00c5, B:50:0x00cb, B:52:0x00d4, B:54:0x00da, B:56:0x00e4, B:58:0x00ea, B:60:0x00f4, B:62:0x00fa, B:65:0x0105, B:66:0x0109, B:68:0x010f, B:70:0x0117, B:73:0x011e, B:75:0x012c, B:79:0x013a, B:81:0x013e, B:84:0x0145, B:86:0x014e, B:88:0x0159, B:91:0x016f, B:92:0x0181, B:94:0x0187, B:97:0x0195, B:99:0x019b, B:111:0x01d0, B:114:0x01d7, B:116:0x01de, B:119:0x01e8, B:121:0x01ee, B:131:0x0212, B:134:0x021a, B:136:0x021e, B:139:0x022d, B:140:0x0233, B:142:0x0239, B:144:0x0241, B:146:0x0256, B:148:0x0262, B:150:0x026a, B:152:0x026e, B:154:0x02a9, B:155:0x02ac, B:138:0x0226, B:130:0x020a, B:156:0x02ad, B:100:0x019f, B:102:0x01a5, B:103:0x01b2, B:105:0x01b8, B:108:0x01c6, B:110:0x01cc, B:157:0x02b0, B:38:0x00a2, B:122:0x01f3, B:124:0x01f9, B:128:0x0205, B:16:0x004f, B:18:0x0058, B:20:0x005f, B:36:0x009d, B:24:0x006a, B:26:0x0073, B:28:0x007a, B:30:0x0085, B:32:0x008e, B:34:0x0095), top: B:165:0x0039, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x010f A[Catch: all -> 0x0047, TryCatch #2 {all -> 0x0047, blocks: (B:7:0x0039, B:9:0x003f, B:39:0x00aa, B:42:0x00b1, B:44:0x00b5, B:46:0x00bb, B:48:0x00c5, B:50:0x00cb, B:52:0x00d4, B:54:0x00da, B:56:0x00e4, B:58:0x00ea, B:60:0x00f4, B:62:0x00fa, B:65:0x0105, B:66:0x0109, B:68:0x010f, B:70:0x0117, B:73:0x011e, B:75:0x012c, B:79:0x013a, B:81:0x013e, B:84:0x0145, B:86:0x014e, B:88:0x0159, B:91:0x016f, B:92:0x0181, B:94:0x0187, B:97:0x0195, B:99:0x019b, B:111:0x01d0, B:114:0x01d7, B:116:0x01de, B:119:0x01e8, B:121:0x01ee, B:131:0x0212, B:134:0x021a, B:136:0x021e, B:139:0x022d, B:140:0x0233, B:142:0x0239, B:144:0x0241, B:146:0x0256, B:148:0x0262, B:150:0x026a, B:152:0x026e, B:154:0x02a9, B:155:0x02ac, B:138:0x0226, B:130:0x020a, B:156:0x02ad, B:100:0x019f, B:102:0x01a5, B:103:0x01b2, B:105:0x01b8, B:108:0x01c6, B:110:0x01cc, B:157:0x02b0, B:38:0x00a2, B:122:0x01f3, B:124:0x01f9, B:128:0x0205, B:16:0x004f, B:18:0x0058, B:20:0x005f, B:36:0x009d, B:24:0x006a, B:26:0x0073, B:28:0x007a, B:30:0x0085, B:32:0x008e, B:34:0x0095), top: B:165:0x0039, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0117 A[Catch: all -> 0x0047, TryCatch #2 {all -> 0x0047, blocks: (B:7:0x0039, B:9:0x003f, B:39:0x00aa, B:42:0x00b1, B:44:0x00b5, B:46:0x00bb, B:48:0x00c5, B:50:0x00cb, B:52:0x00d4, B:54:0x00da, B:56:0x00e4, B:58:0x00ea, B:60:0x00f4, B:62:0x00fa, B:65:0x0105, B:66:0x0109, B:68:0x010f, B:70:0x0117, B:73:0x011e, B:75:0x012c, B:79:0x013a, B:81:0x013e, B:84:0x0145, B:86:0x014e, B:88:0x0159, B:91:0x016f, B:92:0x0181, B:94:0x0187, B:97:0x0195, B:99:0x019b, B:111:0x01d0, B:114:0x01d7, B:116:0x01de, B:119:0x01e8, B:121:0x01ee, B:131:0x0212, B:134:0x021a, B:136:0x021e, B:139:0x022d, B:140:0x0233, B:142:0x0239, B:144:0x0241, B:146:0x0256, B:148:0x0262, B:150:0x026a, B:152:0x026e, B:154:0x02a9, B:155:0x02ac, B:138:0x0226, B:130:0x020a, B:156:0x02ad, B:100:0x019f, B:102:0x01a5, B:103:0x01b2, B:105:0x01b8, B:108:0x01c6, B:110:0x01cc, B:157:0x02b0, B:38:0x00a2, B:122:0x01f3, B:124:0x01f9, B:128:0x0205, B:16:0x004f, B:18:0x0058, B:20:0x005f, B:36:0x009d, B:24:0x006a, B:26:0x0073, B:28:0x007a, B:30:0x0085, B:32:0x008e, B:34:0x0095), top: B:165:0x0039, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x011b  */
    /* JADX WARN: Code duplicated, block: B:73:0x011e A[Catch: all -> 0x0047, TryCatch #2 {all -> 0x0047, blocks: (B:7:0x0039, B:9:0x003f, B:39:0x00aa, B:42:0x00b1, B:44:0x00b5, B:46:0x00bb, B:48:0x00c5, B:50:0x00cb, B:52:0x00d4, B:54:0x00da, B:56:0x00e4, B:58:0x00ea, B:60:0x00f4, B:62:0x00fa, B:65:0x0105, B:66:0x0109, B:68:0x010f, B:70:0x0117, B:73:0x011e, B:75:0x012c, B:79:0x013a, B:81:0x013e, B:84:0x0145, B:86:0x014e, B:88:0x0159, B:91:0x016f, B:92:0x0181, B:94:0x0187, B:97:0x0195, B:99:0x019b, B:111:0x01d0, B:114:0x01d7, B:116:0x01de, B:119:0x01e8, B:121:0x01ee, B:131:0x0212, B:134:0x021a, B:136:0x021e, B:139:0x022d, B:140:0x0233, B:142:0x0239, B:144:0x0241, B:146:0x0256, B:148:0x0262, B:150:0x026a, B:152:0x026e, B:154:0x02a9, B:155:0x02ac, B:138:0x0226, B:130:0x020a, B:156:0x02ad, B:100:0x019f, B:102:0x01a5, B:103:0x01b2, B:105:0x01b8, B:108:0x01c6, B:110:0x01cc, B:157:0x02b0, B:38:0x00a2, B:122:0x01f3, B:124:0x01f9, B:128:0x0205, B:16:0x004f, B:18:0x0058, B:20:0x005f, B:36:0x009d, B:24:0x006a, B:26:0x0073, B:28:0x007a, B:30:0x0085, B:32:0x008e, B:34:0x0095), top: B:165:0x0039, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0128  */
    /* JADX WARN: Code duplicated, block: B:78:0x0136 A[EDGE_INSN: B:78:0x0136->B:79:0x013a BREAK  A[LOOP:0: B:66:0x0109->B:168:?]] */
    /* JADX WARN: Code duplicated, block: B:81:0x013e A[Catch: all -> 0x0047, TryCatch #2 {all -> 0x0047, blocks: (B:7:0x0039, B:9:0x003f, B:39:0x00aa, B:42:0x00b1, B:44:0x00b5, B:46:0x00bb, B:48:0x00c5, B:50:0x00cb, B:52:0x00d4, B:54:0x00da, B:56:0x00e4, B:58:0x00ea, B:60:0x00f4, B:62:0x00fa, B:65:0x0105, B:66:0x0109, B:68:0x010f, B:70:0x0117, B:73:0x011e, B:75:0x012c, B:79:0x013a, B:81:0x013e, B:84:0x0145, B:86:0x014e, B:88:0x0159, B:91:0x016f, B:92:0x0181, B:94:0x0187, B:97:0x0195, B:99:0x019b, B:111:0x01d0, B:114:0x01d7, B:116:0x01de, B:119:0x01e8, B:121:0x01ee, B:131:0x0212, B:134:0x021a, B:136:0x021e, B:139:0x022d, B:140:0x0233, B:142:0x0239, B:144:0x0241, B:146:0x0256, B:148:0x0262, B:150:0x026a, B:152:0x026e, B:154:0x02a9, B:155:0x02ac, B:138:0x0226, B:130:0x020a, B:156:0x02ad, B:100:0x019f, B:102:0x01a5, B:103:0x01b2, B:105:0x01b8, B:108:0x01c6, B:110:0x01cc, B:157:0x02b0, B:38:0x00a2, B:122:0x01f3, B:124:0x01f9, B:128:0x0205, B:16:0x004f, B:18:0x0058, B:20:0x005f, B:36:0x009d, B:24:0x006a, B:26:0x0073, B:28:0x007a, B:30:0x0085, B:32:0x008e, B:34:0x0095), top: B:165:0x0039, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0141  */
    /* JADX WARN: Code duplicated, block: B:87:0x0157  */
    /* JADX WARN: Code duplicated, block: B:91:0x016f A[Catch: all -> 0x0047, TRY_ENTER, TryCatch #2 {all -> 0x0047, blocks: (B:7:0x0039, B:9:0x003f, B:39:0x00aa, B:42:0x00b1, B:44:0x00b5, B:46:0x00bb, B:48:0x00c5, B:50:0x00cb, B:52:0x00d4, B:54:0x00da, B:56:0x00e4, B:58:0x00ea, B:60:0x00f4, B:62:0x00fa, B:65:0x0105, B:66:0x0109, B:68:0x010f, B:70:0x0117, B:73:0x011e, B:75:0x012c, B:79:0x013a, B:81:0x013e, B:84:0x0145, B:86:0x014e, B:88:0x0159, B:91:0x016f, B:92:0x0181, B:94:0x0187, B:97:0x0195, B:99:0x019b, B:111:0x01d0, B:114:0x01d7, B:116:0x01de, B:119:0x01e8, B:121:0x01ee, B:131:0x0212, B:134:0x021a, B:136:0x021e, B:139:0x022d, B:140:0x0233, B:142:0x0239, B:144:0x0241, B:146:0x0256, B:148:0x0262, B:150:0x026a, B:152:0x026e, B:154:0x02a9, B:155:0x02ac, B:138:0x0226, B:130:0x020a, B:156:0x02ad, B:100:0x019f, B:102:0x01a5, B:103:0x01b2, B:105:0x01b8, B:108:0x01c6, B:110:0x01cc, B:157:0x02b0, B:38:0x00a2, B:122:0x01f3, B:124:0x01f9, B:128:0x0205, B:16:0x004f, B:18:0x0058, B:20:0x005f, B:36:0x009d, B:24:0x006a, B:26:0x0073, B:28:0x007a, B:30:0x0085, B:32:0x008e, B:34:0x0095), top: B:165:0x0039, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0187 A[Catch: all -> 0x0047, TryCatch #2 {all -> 0x0047, blocks: (B:7:0x0039, B:9:0x003f, B:39:0x00aa, B:42:0x00b1, B:44:0x00b5, B:46:0x00bb, B:48:0x00c5, B:50:0x00cb, B:52:0x00d4, B:54:0x00da, B:56:0x00e4, B:58:0x00ea, B:60:0x00f4, B:62:0x00fa, B:65:0x0105, B:66:0x0109, B:68:0x010f, B:70:0x0117, B:73:0x011e, B:75:0x012c, B:79:0x013a, B:81:0x013e, B:84:0x0145, B:86:0x014e, B:88:0x0159, B:91:0x016f, B:92:0x0181, B:94:0x0187, B:97:0x0195, B:99:0x019b, B:111:0x01d0, B:114:0x01d7, B:116:0x01de, B:119:0x01e8, B:121:0x01ee, B:131:0x0212, B:134:0x021a, B:136:0x021e, B:139:0x022d, B:140:0x0233, B:142:0x0239, B:144:0x0241, B:146:0x0256, B:148:0x0262, B:150:0x026a, B:152:0x026e, B:154:0x02a9, B:155:0x02ac, B:138:0x0226, B:130:0x020a, B:156:0x02ad, B:100:0x019f, B:102:0x01a5, B:103:0x01b2, B:105:0x01b8, B:108:0x01c6, B:110:0x01cc, B:157:0x02b0, B:38:0x00a2, B:122:0x01f3, B:124:0x01f9, B:128:0x0205, B:16:0x004f, B:18:0x0058, B:20:0x005f, B:36:0x009d, B:24:0x006a, B:26:0x0073, B:28:0x007a, B:30:0x0085, B:32:0x008e, B:34:0x0095), top: B:165:0x0039, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0193  */
    @Override // com.aliexpress.android.moduleaisku.viewmodel.b3
    @NotNull
    public final List b(@NotNull a3 a3Var, @NotNull AISkuPanelViewModel aISkuPanelViewModel, @NotNull GalaxyComponent galaxyComponent) {
        Serializable serializable;
        Object obj;
        ProductDesc.Desc desc;
        JSONObject fields;
        String string;
        JSONObject fields2;
        String string2;
        JSONObject fields3;
        String string3;
        JSONObject fields4;
        JSONArray jSONArray;
        JSONObject fields5;
        JSONArray jSONArray2;
        JSONObject jSONObject;
        Object next;
        JSONObject jSONObject2;
        JSONObject string4;
        ArrayList arrayList;
        boolean z;
        String str;
        u.a aVar;
        AISkuPanelViewModel aISkuPanelViewModel2;
        String compName;
        q0 q0VarB;
        JSONObject jSONObject3;
        Object obj2;
        Ref.ObjectRef objectRef;
        Object obj3;
        int i;
        int i2;
        q0 q0Var;
        JSONObject fields6;
        JSONObject integer;
        String compName2;
        q0 q0VarB2;
        JSONObject jSONObject4;
        Iterator it;
        JSONObject jSONObject5;
        String string5;
        JSONArray jSONArray3;
        JSONArray jSONArray4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "769958904")) {
            return (List) iSurgeon.surgeon$dispatch("769958904", new Object[]{this, a3Var, aISkuPanelViewModel, galaxyComponent});
        }
        kotlin.jvm.internal.i.f(a3Var, "vmFactory");
        kotlin.jvm.internal.i.f(aISkuPanelViewModel, "skuVm");
        ArrayList arrayList2 = new ArrayList();
        try {
            JSONObject fields7 = galaxyComponent.getFields();
            JSONObject jSONObject6 = fields7 != null ? fields7.getJSONObject("itemDesc") : null;
            if (jSONObject6 != null) {
                try {
                    JSONArray jSONArray5 = jSONObject6.getJSONArray("moduleList");
                    if (jSONArray5 != null && (!jSONArray5.isEmpty())) {
                        serializable = (Serializable) jSONObject6.toJavaObject(ProductStandardDesc.class);
                    } else if (jSONObject6 == null && (jSONArray4 = jSONObject6.getJSONArray("mobileDetail")) != null && (!jSONArray4.isEmpty())) {
                        serializable = (Serializable) jSONObject6.toJavaObject(ProductDesc.Desc.class);
                    } else if (jSONObject6 == null && (jSONArray3 = jSONObject6.getJSONArray("mobileStdDetail")) != null && (!jSONArray3.isEmpty())) {
                        serializable = (Serializable) jSONObject6.toJavaObject(ProductStandardDesc.class);
                    } else {
                        serializable = null;
                    }
                    obj = Result.constructor-impl(serializable);
                } catch (Throwable th) {
                    obj = Result.constructor-impl(kotlin.g.a(th));
                }
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                desc = (Serializable) obj;
                if (desc != null) {
                    fields = galaxyComponent.getFields();
                    if (fields != null) {
                        string = fields.getString("itemId");
                    } else {
                        string = null;
                    }
                    fields2 = galaxyComponent.getFields();
                    if (fields2 != null) {
                        string2 = fields2.getString("descVideoUrl");
                    } else {
                        string2 = null;
                    }
                    fields3 = galaxyComponent.getFields();
                    if (fields3 != null) {
                        string3 = fields3.getString("descViewMoreText");
                    } else {
                        string3 = null;
                    }
                    fields4 = galaxyComponent.getFields();
                    if (fields4 != null) {
                        jSONArray = fields4.getJSONArray("urlMatchList");
                    } else {
                        jSONArray = null;
                    }
                    fields5 = galaxyComponent.getFields();
                    if (fields5 != null) {
                        jSONArray2 = fields5.getJSONArray("preContent");
                    } else {
                        jSONArray2 = null;
                    }
                    if (jSONArray2 != null) {
                        jSONObject = null;
                        next = null;
                        break;
                    }
                    it = jSONArray2.iterator();
                    do {
                        if (it.hasNext()) {
                            jSONObject = null;
                            next = null;
                            break;
                        }
                        next = it.next();
                        if (next instanceof JSONObject) {
                            jSONObject5 = (JSONObject) next;
                        } else {
                            jSONObject5 = null;
                        }
                        if (jSONObject5 != null) {
                            jSONObject = null;
                            string5 = jSONObject5.getString("type");
                        } else {
                            jSONObject = null;
                            string5 = null;
                        }
                    } while (!kotlin.jvm.internal.i.a(string5, "image"));
                    if (next instanceof JSONObject) {
                        jSONObject2 = (JSONObject) next;
                    } else {
                        jSONObject2 = jSONObject;
                    }
                    if (jSONObject2 != null || (jSONObject4 = jSONObject2.getJSONObject(AHEWrapperView.DATA)) == null) {
                        string4 = jSONObject;
                    } else {
                        string4 = jSONObject4.getString(DialogData.ActionBtn.ACTION_URL);
                    }
                    arrayList2.add(new k(galaxyComponent, aISkuPanelViewModel));
                    arrayList = new ArrayList();
                    z = desc instanceof ProductStandardDesc;
                    str = string2;
                    aVar = u.a;
                    if (z) {
                        List<IGalaxyComponent> listB = aVar.b((ProductStandardDesc) desc, string, str, aISkuPanelViewModel, jSONArray, string4);
                        aISkuPanelViewModel2 = aISkuPanelViewModel;
                        for (IGalaxyComponent iGalaxyComponent : listB) {
                            compName2 = iGalaxyComponent.getCompName();
                            if (compName2 == null) {
                                compName2 = InitSecurityBridge.BLANK_STRING;
                            }
                            q0VarB2 = a3.b(a3Var, compName2, aISkuPanelViewModel2, iGalaxyComponent);
                            if (q0VarB2 != null) {
                                arrayList.add(q0VarB2);
                            }
                        }
                    } else {
                        aISkuPanelViewModel2 = aISkuPanelViewModel;
                        if (desc instanceof ProductDesc.Desc) {
                            for (IGalaxyComponent iGalaxyComponent2 : aVar.a(desc, string, aISkuPanelViewModel2, jSONArray, string4)) {
                                compName = iGalaxyComponent2.getCompName();
                                if (compName == null) {
                                    compName = InitSecurityBridge.BLANK_STRING;
                                }
                                q0VarB = a3.b(a3Var, compName, aISkuPanelViewModel2, iGalaxyComponent2);
                                if (q0VarB != null) {
                                    arrayList.add(q0VarB);
                                }
                            }
                        }
                    }
                    jSONObject3 = this.a;
                    if (jSONObject3 != null) {
                        obj2 = jSONObject3.get("descFolded");
                    } else {
                        obj2 = jSONObject;
                    }
                    if (!Boolean.FALSE.equals(obj2) && string3 != null && string3.length() > 0) {
                        objectRef = new Ref.ObjectRef();
                        try {
                            fields6 = galaxyComponent.getFields();
                            if (fields6 != null) {
                                integer = fields6.getInteger("descFoldThreshold");
                            } else {
                                integer = jSONObject;
                            }
                            obj3 = Result.constructor-impl(integer);
                        } catch (Throwable th2) {
                            obj3 = Result.constructor-impl(kotlin.g.a(th2));
                        }
                        if (Result.isFailure-impl(obj3)) {
                            obj3 = jSONObject;
                        }
                        objectRef.element = obj3;
                        if (obj3 != null || ((Number) obj3).intValue() < 1) {
                            objectRef.element = 5;
                        }
                        i = 0;
                        int i3 = 0;
                        for (Object obj4 : arrayList) {
                            i2 = i + 1;
                            if (i >= 0) {
                                r.l();
                                throw jSONObject;
                            }
                            q0Var = (q0) obj4;
                            if (!"descImage".equals(lt.f.b(q0Var.getData())) && (i3 = i3 + 1) >= ((Number) objectRef.element).intValue() && i < arrayList.size() - 1 && (q0Var instanceof i.a)) {
                                List<? extends jt.b> listI0 = y.i0(arrayList.subList(i2, arrayList.size()));
                                ArrayList arrayListJ0 = y.j0(arrayList.subList(0, i2));
                                ((i.a) q0Var).U0(listI0);
                                ((i.a) q0Var).V0(string3);
                                IGalaxyComponent iGalaxyComponentC = aVar.c("descViewMore");
                                iGalaxyComponentC.writeFields("descFolded", Boolean.TRUE);
                                arrayListJ0.add(new e.a(iGalaxyComponentC, aISkuPanelViewModel2));
                                arrayList = arrayListJ0;
                            }
                            i = i2;
                        }
                    }
                    arrayList2.addAll(arrayList);
                }
                Result.constructor-impl(l.a);
            } else {
                if (jSONObject6 == null) {
                    if (jSONObject6 == null) {
                        serializable = null;
                    } else {
                        serializable = null;
                    }
                } else if (jSONObject6 == null) {
                    serializable = null;
                } else {
                    serializable = null;
                }
                obj = Result.constructor-impl(serializable);
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                desc = (Serializable) obj;
                if (desc != null) {
                    fields = galaxyComponent.getFields();
                    if (fields != null) {
                        string = fields.getString("itemId");
                    } else {
                        string = null;
                    }
                    fields2 = galaxyComponent.getFields();
                    if (fields2 != null) {
                        string2 = fields2.getString("descVideoUrl");
                    } else {
                        string2 = null;
                    }
                    fields3 = galaxyComponent.getFields();
                    if (fields3 != null) {
                        string3 = fields3.getString("descViewMoreText");
                    } else {
                        string3 = null;
                    }
                    fields4 = galaxyComponent.getFields();
                    if (fields4 != null) {
                        jSONArray = fields4.getJSONArray("urlMatchList");
                    } else {
                        jSONArray = null;
                    }
                    fields5 = galaxyComponent.getFields();
                    if (fields5 != null) {
                        jSONArray2 = fields5.getJSONArray("preContent");
                    } else {
                        jSONArray2 = null;
                    }
                    if (jSONArray2 != null) {
                        jSONObject = null;
                        next = null;
                        break;
                    }
                    it = jSONArray2.iterator();
                    do {
                        if (it.hasNext()) {
                            jSONObject = null;
                            next = null;
                            break;
                        }
                        next = it.next();
                        if (next instanceof JSONObject) {
                            jSONObject5 = (JSONObject) next;
                        } else {
                            jSONObject5 = null;
                        }
                        if (jSONObject5 != null) {
                            jSONObject = null;
                            string5 = jSONObject5.getString("type");
                        } else {
                            jSONObject = null;
                            string5 = null;
                        }
                    } while (!kotlin.jvm.internal.i.a(string5, "image"));
                    if (next instanceof JSONObject) {
                        jSONObject2 = (JSONObject) next;
                    } else {
                        jSONObject2 = jSONObject;
                    }
                    if (jSONObject2 != null) {
                        string4 = jSONObject;
                    } else {
                        string4 = jSONObject;
                    }
                    arrayList2.add(new k(galaxyComponent, aISkuPanelViewModel));
                    arrayList = new ArrayList();
                    z = desc instanceof ProductStandardDesc;
                    str = string2;
                    aVar = u.a;
                    if (z) {
                        List<IGalaxyComponent> listB2 = aVar.b((ProductStandardDesc) desc, string, str, aISkuPanelViewModel, jSONArray, string4);
                        aISkuPanelViewModel2 = aISkuPanelViewModel;
                        while (r0.hasNext()) {
                            compName2 = iGalaxyComponent.getCompName();
                            if (compName2 == null) {
                                compName2 = InitSecurityBridge.BLANK_STRING;
                            }
                            q0VarB2 = a3.b(a3Var, compName2, aISkuPanelViewModel2, iGalaxyComponent);
                            if (q0VarB2 != null) {
                                arrayList.add(q0VarB2);
                            }
                        }
                    } else {
                        aISkuPanelViewModel2 = aISkuPanelViewModel;
                        if (desc instanceof ProductDesc.Desc) {
                            while (r0.hasNext()) {
                                compName = iGalaxyComponent2.getCompName();
                                if (compName == null) {
                                    compName = InitSecurityBridge.BLANK_STRING;
                                }
                                q0VarB = a3.b(a3Var, compName, aISkuPanelViewModel2, iGalaxyComponent2);
                                if (q0VarB != null) {
                                    arrayList.add(q0VarB);
                                }
                            }
                        }
                    }
                    jSONObject3 = this.a;
                    if (jSONObject3 != null) {
                        obj2 = jSONObject3.get("descFolded");
                    } else {
                        obj2 = jSONObject;
                    }
                    if (!Boolean.FALSE.equals(obj2)) {
                        objectRef = new Ref.ObjectRef();
                        fields6 = galaxyComponent.getFields();
                        if (fields6 != null) {
                            integer = fields6.getInteger("descFoldThreshold");
                        } else {
                            integer = jSONObject;
                        }
                        obj3 = Result.constructor-impl(integer);
                        if (Result.isFailure-impl(obj3)) {
                            obj3 = jSONObject;
                        }
                        objectRef.element = obj3;
                        if (obj3 != null) {
                            objectRef.element = 5;
                        } else {
                            objectRef.element = 5;
                        }
                        i = 0;
                        int i4 = 0;
                        while (r0.hasNext()) {
                            i2 = i + 1;
                            if (i >= 0) {
                                r.l();
                                throw jSONObject;
                            }
                            q0Var = (q0) obj4;
                            if (!"descImage".equals(lt.f.b(q0Var.getData()))) {
                            }
                            i = i2;
                        }
                    }
                    arrayList2.addAll(arrayList);
                }
                Result.constructor-impl(l.a);
            }
        } catch (Throwable th3) {
            Result.constructor-impl(kotlin.g.a(th3));
        }
        return arrayList2;
    }

    @Override // com.aliexpress.android.moduleaisku.viewmodel.b3
    @Nullable
    public final q0 c(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull AISkuPanelViewModel aISkuPanelViewModel, @Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "156401825")) {
            return (q0) iSurgeon.surgeon$dispatch("156401825", new Object[]{this, iGalaxyComponent, aISkuPanelViewModel, jSONObject});
        }
        kotlin.jvm.internal.i.f(aISkuPanelViewModel, "skuVm");
        this.a = jSONObject;
        return null;
    }
}
