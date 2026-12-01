package f5;

import android.content.Context;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.h;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Stack;
import o4.g;
import q5.b;
import q5.c;
import q5.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends p5.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Code duplicated, block: B:101:0x0217  */
    /* JADX WARN: Code duplicated, block: B:104:0x0220 A[Catch: Exception -> 0x0070, TryCatch #0 {Exception -> 0x0070, blocks: (B:14:0x0055, B:144:0x031b, B:150:0x032e, B:159:0x0359, B:19:0x0078, B:21:0x0080, B:23:0x0099, B:26:0x00a7, B:42:0x00fc, B:44:0x0101, B:46:0x0107, B:47:0x012c, B:48:0x014f, B:51:0x0157, B:54:0x015d, B:82:0x01c8, B:81:0x01c1, B:77:0x01ab, B:79:0x01b9, B:83:0x01d3, B:86:0x01de, B:88:0x01e4, B:92:0x01f3, B:94:0x01fe, B:97:0x0207, B:102:0x021a, B:104:0x0220, B:106:0x022a, B:107:0x0254, B:109:0x0260, B:110:0x0264, B:112:0x0271, B:114:0x0277, B:116:0x0281, B:118:0x0287, B:119:0x028a, B:122:0x02a3, B:123:0x02ac, B:126:0x02b9, B:128:0x02bf, B:131:0x02c5, B:133:0x02cf, B:135:0x02d5, B:137:0x0306, B:138:0x030d, B:35:0x00c8, B:37:0x00ce, B:40:0x00d4), top: B:166:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x0254 A[Catch: Exception -> 0x0070, TryCatch #0 {Exception -> 0x0070, blocks: (B:14:0x0055, B:144:0x031b, B:150:0x032e, B:159:0x0359, B:19:0x0078, B:21:0x0080, B:23:0x0099, B:26:0x00a7, B:42:0x00fc, B:44:0x0101, B:46:0x0107, B:47:0x012c, B:48:0x014f, B:51:0x0157, B:54:0x015d, B:82:0x01c8, B:81:0x01c1, B:77:0x01ab, B:79:0x01b9, B:83:0x01d3, B:86:0x01de, B:88:0x01e4, B:92:0x01f3, B:94:0x01fe, B:97:0x0207, B:102:0x021a, B:104:0x0220, B:106:0x022a, B:107:0x0254, B:109:0x0260, B:110:0x0264, B:112:0x0271, B:114:0x0277, B:116:0x0281, B:118:0x0287, B:119:0x028a, B:122:0x02a3, B:123:0x02ac, B:126:0x02b9, B:128:0x02bf, B:131:0x02c5, B:133:0x02cf, B:135:0x02d5, B:137:0x0306, B:138:0x030d, B:35:0x00c8, B:37:0x00ce, B:40:0x00d4), top: B:166:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x0260 A[Catch: Exception -> 0x0070, TryCatch #0 {Exception -> 0x0070, blocks: (B:14:0x0055, B:144:0x031b, B:150:0x032e, B:159:0x0359, B:19:0x0078, B:21:0x0080, B:23:0x0099, B:26:0x00a7, B:42:0x00fc, B:44:0x0101, B:46:0x0107, B:47:0x012c, B:48:0x014f, B:51:0x0157, B:54:0x015d, B:82:0x01c8, B:81:0x01c1, B:77:0x01ab, B:79:0x01b9, B:83:0x01d3, B:86:0x01de, B:88:0x01e4, B:92:0x01f3, B:94:0x01fe, B:97:0x0207, B:102:0x021a, B:104:0x0220, B:106:0x022a, B:107:0x0254, B:109:0x0260, B:110:0x0264, B:112:0x0271, B:114:0x0277, B:116:0x0281, B:118:0x0287, B:119:0x028a, B:122:0x02a3, B:123:0x02ac, B:126:0x02b9, B:128:0x02bf, B:131:0x02c5, B:133:0x02cf, B:135:0x02d5, B:137:0x0306, B:138:0x030d, B:35:0x00c8, B:37:0x00ce, B:40:0x00d4), top: B:166:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x0287 A[Catch: Exception -> 0x0070, TryCatch #0 {Exception -> 0x0070, blocks: (B:14:0x0055, B:144:0x031b, B:150:0x032e, B:159:0x0359, B:19:0x0078, B:21:0x0080, B:23:0x0099, B:26:0x00a7, B:42:0x00fc, B:44:0x0101, B:46:0x0107, B:47:0x012c, B:48:0x014f, B:51:0x0157, B:54:0x015d, B:82:0x01c8, B:81:0x01c1, B:77:0x01ab, B:79:0x01b9, B:83:0x01d3, B:86:0x01de, B:88:0x01e4, B:92:0x01f3, B:94:0x01fe, B:97:0x0207, B:102:0x021a, B:104:0x0220, B:106:0x022a, B:107:0x0254, B:109:0x0260, B:110:0x0264, B:112:0x0271, B:114:0x0277, B:116:0x0281, B:118:0x0287, B:119:0x028a, B:122:0x02a3, B:123:0x02ac, B:126:0x02b9, B:128:0x02bf, B:131:0x02c5, B:133:0x02cf, B:135:0x02d5, B:137:0x0306, B:138:0x030d, B:35:0x00c8, B:37:0x00ce, B:40:0x00d4), top: B:166:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x029e  */
    /* JADX WARN: Code duplicated, block: B:131:0x02c5 A[Catch: Exception -> 0x0070, TryCatch #0 {Exception -> 0x0070, blocks: (B:14:0x0055, B:144:0x031b, B:150:0x032e, B:159:0x0359, B:19:0x0078, B:21:0x0080, B:23:0x0099, B:26:0x00a7, B:42:0x00fc, B:44:0x0101, B:46:0x0107, B:47:0x012c, B:48:0x014f, B:51:0x0157, B:54:0x015d, B:82:0x01c8, B:81:0x01c1, B:77:0x01ab, B:79:0x01b9, B:83:0x01d3, B:86:0x01de, B:88:0x01e4, B:92:0x01f3, B:94:0x01fe, B:97:0x0207, B:102:0x021a, B:104:0x0220, B:106:0x022a, B:107:0x0254, B:109:0x0260, B:110:0x0264, B:112:0x0271, B:114:0x0277, B:116:0x0281, B:118:0x0287, B:119:0x028a, B:122:0x02a3, B:123:0x02ac, B:126:0x02b9, B:128:0x02bf, B:131:0x02c5, B:133:0x02cf, B:135:0x02d5, B:137:0x0306, B:138:0x030d, B:35:0x00c8, B:37:0x00ce, B:40:0x00d4), top: B:166:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x02cf A[Catch: Exception -> 0x0070, TryCatch #0 {Exception -> 0x0070, blocks: (B:14:0x0055, B:144:0x031b, B:150:0x032e, B:159:0x0359, B:19:0x0078, B:21:0x0080, B:23:0x0099, B:26:0x00a7, B:42:0x00fc, B:44:0x0101, B:46:0x0107, B:47:0x012c, B:48:0x014f, B:51:0x0157, B:54:0x015d, B:82:0x01c8, B:81:0x01c1, B:77:0x01ab, B:79:0x01b9, B:83:0x01d3, B:86:0x01de, B:88:0x01e4, B:92:0x01f3, B:94:0x01fe, B:97:0x0207, B:102:0x021a, B:104:0x0220, B:106:0x022a, B:107:0x0254, B:109:0x0260, B:110:0x0264, B:112:0x0271, B:114:0x0277, B:116:0x0281, B:118:0x0287, B:119:0x028a, B:122:0x02a3, B:123:0x02ac, B:126:0x02b9, B:128:0x02bf, B:131:0x02c5, B:133:0x02cf, B:135:0x02d5, B:137:0x0306, B:138:0x030d, B:35:0x00c8, B:37:0x00ce, B:40:0x00d4), top: B:166:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x0306 A[Catch: Exception -> 0x0070, TryCatch #0 {Exception -> 0x0070, blocks: (B:14:0x0055, B:144:0x031b, B:150:0x032e, B:159:0x0359, B:19:0x0078, B:21:0x0080, B:23:0x0099, B:26:0x00a7, B:42:0x00fc, B:44:0x0101, B:46:0x0107, B:47:0x012c, B:48:0x014f, B:51:0x0157, B:54:0x015d, B:82:0x01c8, B:81:0x01c1, B:77:0x01ab, B:79:0x01b9, B:83:0x01d3, B:86:0x01de, B:88:0x01e4, B:92:0x01f3, B:94:0x01fe, B:97:0x0207, B:102:0x021a, B:104:0x0220, B:106:0x022a, B:107:0x0254, B:109:0x0260, B:110:0x0264, B:112:0x0271, B:114:0x0277, B:116:0x0281, B:118:0x0287, B:119:0x028a, B:122:0x02a3, B:123:0x02ac, B:126:0x02b9, B:128:0x02bf, B:131:0x02c5, B:133:0x02cf, B:135:0x02d5, B:137:0x0306, B:138:0x030d, B:35:0x00c8, B:37:0x00ce, B:40:0x00d4), top: B:166:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:174:0x0107 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x022a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:0x02d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x02ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x030d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x00fc A[Catch: Exception -> 0x0070, TryCatch #0 {Exception -> 0x0070, blocks: (B:14:0x0055, B:144:0x031b, B:150:0x032e, B:159:0x0359, B:19:0x0078, B:21:0x0080, B:23:0x0099, B:26:0x00a7, B:42:0x00fc, B:44:0x0101, B:46:0x0107, B:47:0x012c, B:48:0x014f, B:51:0x0157, B:54:0x015d, B:82:0x01c8, B:81:0x01c1, B:77:0x01ab, B:79:0x01b9, B:83:0x01d3, B:86:0x01de, B:88:0x01e4, B:92:0x01f3, B:94:0x01fe, B:97:0x0207, B:102:0x021a, B:104:0x0220, B:106:0x022a, B:107:0x0254, B:109:0x0260, B:110:0x0264, B:112:0x0271, B:114:0x0277, B:116:0x0281, B:118:0x0287, B:119:0x028a, B:122:0x02a3, B:123:0x02ac, B:126:0x02b9, B:128:0x02bf, B:131:0x02c5, B:133:0x02cf, B:135:0x02d5, B:137:0x0306, B:138:0x030d, B:35:0x00c8, B:37:0x00ce, B:40:0x00d4), top: B:166:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0101 A[Catch: Exception -> 0x0070, TryCatch #0 {Exception -> 0x0070, blocks: (B:14:0x0055, B:144:0x031b, B:150:0x032e, B:159:0x0359, B:19:0x0078, B:21:0x0080, B:23:0x0099, B:26:0x00a7, B:42:0x00fc, B:44:0x0101, B:46:0x0107, B:47:0x012c, B:48:0x014f, B:51:0x0157, B:54:0x015d, B:82:0x01c8, B:81:0x01c1, B:77:0x01ab, B:79:0x01b9, B:83:0x01d3, B:86:0x01de, B:88:0x01e4, B:92:0x01f3, B:94:0x01fe, B:97:0x0207, B:102:0x021a, B:104:0x0220, B:106:0x022a, B:107:0x0254, B:109:0x0260, B:110:0x0264, B:112:0x0271, B:114:0x0277, B:116:0x0281, B:118:0x0287, B:119:0x028a, B:122:0x02a3, B:123:0x02ac, B:126:0x02b9, B:128:0x02bf, B:131:0x02c5, B:133:0x02cf, B:135:0x02d5, B:137:0x0306, B:138:0x030d, B:35:0x00c8, B:37:0x00ce, B:40:0x00d4), top: B:166:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x012c A[Catch: Exception -> 0x0070, TryCatch #0 {Exception -> 0x0070, blocks: (B:14:0x0055, B:144:0x031b, B:150:0x032e, B:159:0x0359, B:19:0x0078, B:21:0x0080, B:23:0x0099, B:26:0x00a7, B:42:0x00fc, B:44:0x0101, B:46:0x0107, B:47:0x012c, B:48:0x014f, B:51:0x0157, B:54:0x015d, B:82:0x01c8, B:81:0x01c1, B:77:0x01ab, B:79:0x01b9, B:83:0x01d3, B:86:0x01de, B:88:0x01e4, B:92:0x01f3, B:94:0x01fe, B:97:0x0207, B:102:0x021a, B:104:0x0220, B:106:0x022a, B:107:0x0254, B:109:0x0260, B:110:0x0264, B:112:0x0271, B:114:0x0277, B:116:0x0281, B:118:0x0287, B:119:0x028a, B:122:0x02a3, B:123:0x02ac, B:126:0x02b9, B:128:0x02bf, B:131:0x02c5, B:133:0x02cf, B:135:0x02d5, B:137:0x0306, B:138:0x030d, B:35:0x00c8, B:37:0x00ce, B:40:0x00d4), top: B:166:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x015d A[Catch: Exception -> 0x0070, TryCatch #0 {Exception -> 0x0070, blocks: (B:14:0x0055, B:144:0x031b, B:150:0x032e, B:159:0x0359, B:19:0x0078, B:21:0x0080, B:23:0x0099, B:26:0x00a7, B:42:0x00fc, B:44:0x0101, B:46:0x0107, B:47:0x012c, B:48:0x014f, B:51:0x0157, B:54:0x015d, B:82:0x01c8, B:81:0x01c1, B:77:0x01ab, B:79:0x01b9, B:83:0x01d3, B:86:0x01de, B:88:0x01e4, B:92:0x01f3, B:94:0x01fe, B:97:0x0207, B:102:0x021a, B:104:0x0220, B:106:0x022a, B:107:0x0254, B:109:0x0260, B:110:0x0264, B:112:0x0271, B:114:0x0277, B:116:0x0281, B:118:0x0287, B:119:0x028a, B:122:0x02a3, B:123:0x02ac, B:126:0x02b9, B:128:0x02bf, B:131:0x02c5, B:133:0x02cf, B:135:0x02d5, B:137:0x0306, B:138:0x030d, B:35:0x00c8, B:37:0x00ce, B:40:0x00d4), top: B:166:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0181  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ab A[Catch: Exception -> 0x0070, TryCatch #0 {Exception -> 0x0070, blocks: (B:14:0x0055, B:144:0x031b, B:150:0x032e, B:159:0x0359, B:19:0x0078, B:21:0x0080, B:23:0x0099, B:26:0x00a7, B:42:0x00fc, B:44:0x0101, B:46:0x0107, B:47:0x012c, B:48:0x014f, B:51:0x0157, B:54:0x015d, B:82:0x01c8, B:81:0x01c1, B:77:0x01ab, B:79:0x01b9, B:83:0x01d3, B:86:0x01de, B:88:0x01e4, B:92:0x01f3, B:94:0x01fe, B:97:0x0207, B:102:0x021a, B:104:0x0220, B:106:0x022a, B:107:0x0254, B:109:0x0260, B:110:0x0264, B:112:0x0271, B:114:0x0277, B:116:0x0281, B:118:0x0287, B:119:0x028a, B:122:0x02a3, B:123:0x02ac, B:126:0x02b9, B:128:0x02bf, B:131:0x02c5, B:133:0x02cf, B:135:0x02d5, B:137:0x0306, B:138:0x030d, B:35:0x00c8, B:37:0x00ce, B:40:0x00d4), top: B:166:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x01b9 A[Catch: Exception -> 0x0070, TryCatch #0 {Exception -> 0x0070, blocks: (B:14:0x0055, B:144:0x031b, B:150:0x032e, B:159:0x0359, B:19:0x0078, B:21:0x0080, B:23:0x0099, B:26:0x00a7, B:42:0x00fc, B:44:0x0101, B:46:0x0107, B:47:0x012c, B:48:0x014f, B:51:0x0157, B:54:0x015d, B:82:0x01c8, B:81:0x01c1, B:77:0x01ab, B:79:0x01b9, B:83:0x01d3, B:86:0x01de, B:88:0x01e4, B:92:0x01f3, B:94:0x01fe, B:97:0x0207, B:102:0x021a, B:104:0x0220, B:106:0x022a, B:107:0x0254, B:109:0x0260, B:110:0x0264, B:112:0x0271, B:114:0x0277, B:116:0x0281, B:118:0x0287, B:119:0x028a, B:122:0x02a3, B:123:0x02ac, B:126:0x02b9, B:128:0x02bf, B:131:0x02c5, B:133:0x02cf, B:135:0x02d5, B:137:0x0306, B:138:0x030d, B:35:0x00c8, B:37:0x00ce, B:40:0x00d4), top: B:166:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:92:0x01f3 A[Catch: Exception -> 0x0070, TRY_ENTER, TryCatch #0 {Exception -> 0x0070, blocks: (B:14:0x0055, B:144:0x031b, B:150:0x032e, B:159:0x0359, B:19:0x0078, B:21:0x0080, B:23:0x0099, B:26:0x00a7, B:42:0x00fc, B:44:0x0101, B:46:0x0107, B:47:0x012c, B:48:0x014f, B:51:0x0157, B:54:0x015d, B:82:0x01c8, B:81:0x01c1, B:77:0x01ab, B:79:0x01b9, B:83:0x01d3, B:86:0x01de, B:88:0x01e4, B:92:0x01f3, B:94:0x01fe, B:97:0x0207, B:102:0x021a, B:104:0x0220, B:106:0x022a, B:107:0x0254, B:109:0x0260, B:110:0x0264, B:112:0x0271, B:114:0x0277, B:116:0x0281, B:118:0x0287, B:119:0x028a, B:122:0x02a3, B:123:0x02ac, B:126:0x02b9, B:128:0x02bf, B:131:0x02c5, B:133:0x02cf, B:135:0x02d5, B:137:0x0306, B:138:0x030d, B:35:0x00c8, B:37:0x00ce, B:40:0x00d4), top: B:166:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x01fe A[Catch: Exception -> 0x0070, TryCatch #0 {Exception -> 0x0070, blocks: (B:14:0x0055, B:144:0x031b, B:150:0x032e, B:159:0x0359, B:19:0x0078, B:21:0x0080, B:23:0x0099, B:26:0x00a7, B:42:0x00fc, B:44:0x0101, B:46:0x0107, B:47:0x012c, B:48:0x014f, B:51:0x0157, B:54:0x015d, B:82:0x01c8, B:81:0x01c1, B:77:0x01ab, B:79:0x01b9, B:83:0x01d3, B:86:0x01de, B:88:0x01e4, B:92:0x01f3, B:94:0x01fe, B:97:0x0207, B:102:0x021a, B:104:0x0220, B:106:0x022a, B:107:0x0254, B:109:0x0260, B:110:0x0264, B:112:0x0271, B:114:0x0277, B:116:0x0281, B:118:0x0287, B:119:0x028a, B:122:0x02a3, B:123:0x02ac, B:126:0x02b9, B:128:0x02bf, B:131:0x02c5, B:133:0x02cf, B:135:0x02d5, B:137:0x0306, B:138:0x030d, B:35:0x00c8, B:37:0x00ce, B:40:0x00d4), top: B:166:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0204  */
    /* JADX WARN: Code duplicated, block: B:99:0x0211  */
    /* JADX WARN: Instruction removed from duplicated block: B:47:0x012c, please report this as an issue */
    @Override // p5.a
    public final AHEWidgetNode b(b bVar, AHERuntimeContext aHERuntimeContext, Context context, boolean z10) {
        AHEWidgetNode aHEWidgetNode;
        AHEWidgetNode aHEWidgetNodeBuild;
        AHEWidgetNode aHEWidgetNode2;
        boolean z11;
        byte bD;
        int i10;
        c cVar;
        byte bD2;
        int i11;
        d dVar;
        Stack<AHEWidgetNode> stack;
        byte bD3;
        int i12;
        char c10;
        long jG;
        long jG2;
        g gVarA;
        short sH;
        long jG3;
        long jG4;
        long j10;
        long jG5;
        int i13;
        g gVarA2;
        short sH2;
        e5.a aVar;
        AHEWidgetNode aHEWidgetNode3;
        AHERuntimeContext aHERuntimeContext2 = aHERuntimeContext;
        Context context2 = context;
        byte b10 = 1;
        c cVar2 = this.f15270f;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1948679908")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("1948679908", new Object[]{this, bVar, aHERuntimeContext2, context2, Boolean.valueOf(z10)});
        }
        if (bVar == null) {
            return null;
        }
        Stack<AHEWidgetNode> stack2 = this.f15271g;
        try {
            stack2.clear();
            this.f15273i = 1000;
            byte bD4 = bVar.d();
            AHEWidgetNode aHEWidgetNode4 = null;
            char c11 = 0;
            while (true) {
                if (bD4 == 0) {
                    aHEWidgetNode = null;
                    long jG6 = bVar.g();
                    if (aHERuntimeContext2.d0() == null) {
                        return null;
                    }
                    u uVarA = l4.c.a(jG6, aHERuntimeContext2);
                    if (uVarA != null) {
                        try {
                            aHEWidgetNodeBuild = uVarA.build(context2);
                            try {
                                int i14 = this.f15273i;
                                this.f15273i = i14 + 1;
                                aHEWidgetNodeBuild.setAutoId(i14);
                                aHEWidgetNodeBuild.setAHERuntimeContext(aHERuntimeContext2);
                                aHEWidgetNodeBuild.initOriginInfo(aHEWidgetNodeBuild);
                                aHEWidgetNode2 = aHEWidgetNodeBuild;
                                z11 = true;
                                while (true) {
                                    dVar = this.f15269e;
                                    if (i11 < bD2) {
                                        stack = stack2;
                                        bD3 = bVar.d();
                                        if (bD3 > 0 && aHEWidgetNode2 != null && aHEWidgetNode2.getEventHandlersExprNode() == null) {
                                            aHEWidgetNode2.newEventHandlersExprNode(bD3);
                                        }
                                        for (i12 = 0; i12 < bD3; i12++) {
                                            jG = bVar.g();
                                            jG2 = bVar.g();
                                            if (aHEWidgetNode2 == null) {
                                                gVarA = dVar.a(jG2);
                                                if (gVarA == null) {
                                                    aHERuntimeContext.f().f5156c.add(new h.a("Pipeline", "Pipeline_Stage_Load_Binary", 70023, "nodeId" + jG6 + " 创建原型树event失败  key " + jG + " value " + jG2));
                                                    return null;
                                                }
                                                aHEWidgetNode2.getEventHandlersExprNode().put(jG, gVarA);
                                            }
                                        }
                                        c10 = 1;
                                        aHEWidgetNode4 = aHEWidgetNode2;
                                        break;
                                    }
                                    sH = bVar.h();
                                    if (this.f15265a >= 1) {
                                        jG3 = bVar.g();
                                    } else {
                                        jG3 = 0;
                                    }
                                    jG4 = bVar.g();
                                    byte b11 = bD2;
                                    if (jG3 == 0) {
                                        j10 = jG4;
                                    } else {
                                        j10 = jG3;
                                    }
                                    Stack<AHEWidgetNode> stack3 = stack2;
                                    jG5 = bVar.g();
                                    if (aHEWidgetNode2 != null) {
                                        i13 = i11;
                                        gVarA2 = dVar.a(jG5);
                                        if (gVarA2 == null) {
                                            aHERuntimeContext.f().f5156c.add(new h.a("Pipeline", "Pipeline_Stage_Load_Binary", 70022, "nodeId" + jG6 + " 创建原型树expr失败 value" + jG5));
                                            return null;
                                        }
                                        gVarA2.d(sH);
                                        if (jG4 == 5802348655878590802L) {
                                            aHEWidgetNode2.setVisibilityStatus(true);
                                        }
                                        aHEWidgetNode2.getDataParsersExprNode().put(jG4, gVarA2);
                                        if ((sH & 512) == 512 && cVar.a() != null && cVar.a().get(j10) != null) {
                                            if (aHEWidgetNode2.getEnumMap() == null) {
                                                aHEWidgetNode2.newEnumMap();
                                            }
                                            aHEWidgetNode2.getEnumMap().put(jG4, cVar.a().get(j10));
                                        }
                                    } else {
                                        i13 = i11;
                                    }
                                    i11 = i13 + 1;
                                    bD2 = b11;
                                    stack2 = stack3;
                                }
                            } catch (Exception e10) {
                                e = e10;
                                if (AHEngine.y()) {
                                    e.printStackTrace();
                                }
                                aHEWidgetNode2 = aHEWidgetNodeBuild;
                                z11 = false;
                            }
                        } catch (Exception e11) {
                            e = e11;
                            aHEWidgetNodeBuild = null;
                        }
                        if (aHEWidgetNode4 != null) {
                            stack2.push(aHEWidgetNode4);
                        }
                        if (!z11) {
                            if (stack2.size() == 0) {
                                aHERuntimeContext2.f().f5156c.add(new h.a("Pipeline", "Pipeline_Stage_Load_Binary", 70016, "创建原型树root节点失败 !getNodeResult nodeStack.size() nodeId" + jG6));
                                return null;
                            }
                            aHERuntimeContext2.f().f5156c.add(new h.a("Pipeline", "Pipeline_Stage_Load_Binary", 70017, "创建节点失败 !getNodeResult nodeId" + jG6));
                        }
                        bD = bVar.d();
                        if (bD > 0 && aHEWidgetNode2 != null) {
                            aHEWidgetNode2.newConstAttributeMap(bD);
                        }
                        i10 = 0;
                        while (i10 < bD) {
                            sH2 = bVar.h();
                            aVar = new e5.a();
                            aVar.f13034b = sH2;
                            c cVar3 = cVar2;
                            long jG7 = bVar.g();
                            aVar.f13033a = jG7;
                            a(aHEWidgetNode2, jG7, z10);
                            aHEWidgetNode2.getConstAttributeMap().put(aVar.f13033a, aVar);
                            if (sH2 == 1) {
                                if (sH2 != 2 || sH2 == 4) {
                                    aVar.f13036d = bVar.g();
                                } else if (sH2 == 8) {
                                    aVar.f13037e = this.f15267c.a(bVar.g());
                                } else if (sH2 != 16) {
                                    if (sH2 == 32 || sH2 == 64) {
                                        aVar.f13036d = bVar.g();
                                    } else if (sH2 == 128 || sH2 == 256) {
                                        aVar.f13037e = this.f15267c.a(bVar.g());
                                    } else if (sH2 != 512) {
                                        if (sH2 == 2048) {
                                            aVar.f13036d = bVar.g();
                                        }
                                    }
                                }
                                i10++;
                                cVar2 = cVar3;
                            }
                            aVar.f13035c = bVar.f();
                            i10++;
                            cVar2 = cVar3;
                        }
                        cVar = cVar2;
                        bD2 = bVar.d();
                        if (bD2 > 0 && aHEWidgetNode2 != null && aHEWidgetNode2.getDataParsersExprNode() == null) {
                            aHEWidgetNode2.newDataParsersExprNode(bD2);
                            aHEWidgetNode2.setStatFlag(1);
                        }
                        i11 = 0;
                    } else {
                        aHERuntimeContext2.f().f5156c.add(new h.a("Pipeline", "Pipeline_Stage_Load_Binary", 70024, "创建原型树找不到注册的widgetNode nodeId" + jG6));
                        aHEWidgetNode2 = null;
                    }
                    z11 = false;
                    if (aHEWidgetNode4 != null) {
                        stack2.push(aHEWidgetNode4);
                    }
                    if (!z11) {
                        if (stack2.size() == 0) {
                            aHERuntimeContext2.f().f5156c.add(new h.a("Pipeline", "Pipeline_Stage_Load_Binary", 70016, "创建原型树root节点失败 !getNodeResult nodeStack.size() nodeId" + jG6));
                            return null;
                        }
                        aHERuntimeContext2.f().f5156c.add(new h.a("Pipeline", "Pipeline_Stage_Load_Binary", 70017, "创建节点失败 !getNodeResult nodeId" + jG6));
                    }
                    bD = bVar.d();
                    if (bD > 0) {
                        aHEWidgetNode2.newConstAttributeMap(bD);
                    }
                    i10 = 0;
                    while (i10 < bD) {
                        sH2 = bVar.h();
                        aVar = new e5.a();
                        aVar.f13034b = sH2;
                        c cVar4 = cVar2;
                        long jG8 = bVar.g();
                        aVar.f13033a = jG8;
                        a(aHEWidgetNode2, jG8, z10);
                        aHEWidgetNode2.getConstAttributeMap().put(aVar.f13033a, aVar);
                        if (sH2 == 1) {
                            if (sH2 != 2) {
                            }
                            aVar.f13036d = bVar.g();
                            i10++;
                            cVar2 = cVar4;
                        }
                        aVar.f13035c = bVar.f();
                        i10++;
                        cVar2 = cVar4;
                    }
                    cVar = cVar2;
                    bD2 = bVar.d();
                    if (bD2 > 0) {
                        aHEWidgetNode2.newDataParsersExprNode(bD2);
                        aHEWidgetNode2.setStatFlag(1);
                    }
                    i11 = 0;
                    while (true) {
                        dVar = this.f15269e;
                        if (i11 < bD2) {
                            stack = stack2;
                            bD3 = bVar.d();
                            if (bD3 > 0) {
                                aHEWidgetNode2.newEventHandlersExprNode(bD3);
                            }
                            while (i12 < bD3) {
                                jG = bVar.g();
                                jG2 = bVar.g();
                                if (aHEWidgetNode2 == null) {
                                    gVarA = dVar.a(jG2);
                                    if (gVarA == null) {
                                        aHERuntimeContext.f().f5156c.add(new h.a("Pipeline", "Pipeline_Stage_Load_Binary", 70023, "nodeId" + jG6 + " 创建原型树event失败  key " + jG + " value " + jG2));
                                        return null;
                                    }
                                    aHEWidgetNode2.getEventHandlersExprNode().put(jG, gVarA);
                                }
                            }
                            c10 = 1;
                            aHEWidgetNode4 = aHEWidgetNode2;
                            break;
                        }
                        sH = bVar.h();
                        if (this.f15265a >= 1) {
                            jG3 = bVar.g();
                        } else {
                            jG3 = 0;
                        }
                        jG4 = bVar.g();
                        byte b12 = bD2;
                        if (jG3 == 0) {
                            j10 = jG4;
                        } else {
                            j10 = jG3;
                        }
                        Stack<AHEWidgetNode> stack4 = stack2;
                        jG5 = bVar.g();
                        if (aHEWidgetNode2 != null) {
                            i13 = i11;
                            gVarA2 = dVar.a(jG5);
                            if (gVarA2 == null) {
                                aHERuntimeContext.f().f5156c.add(new h.a("Pipeline", "Pipeline_Stage_Load_Binary", 70022, "nodeId" + jG6 + " 创建原型树expr失败 value" + jG5));
                                return null;
                            }
                            gVarA2.d(sH);
                            if (jG4 == 5802348655878590802L) {
                                aHEWidgetNode2.setVisibilityStatus(true);
                            }
                            aHEWidgetNode2.getDataParsersExprNode().put(jG4, gVarA2);
                            if ((sH & 512) == 512) {
                                if (aHEWidgetNode2.getEnumMap() == null) {
                                    aHEWidgetNode2.newEnumMap();
                                }
                                aHEWidgetNode2.getEnumMap().put(jG4, cVar.a().get(j10));
                            }
                        } else {
                            i13 = i11;
                        }
                        i11 = i13 + 1;
                        bD2 = b12;
                        stack2 = stack4;
                    }
                } else if (bD4 != b10) {
                    StringBuilder sb2 = new StringBuilder();
                    aHEWidgetNode = null;
                    try {
                        sb2.append("invalidate tag type:");
                        sb2.append((int) bD4);
                        b5.a.f("BinaryLoader_TMTEST", sb2.toString());
                        cVar = cVar2;
                        stack = stack2;
                        c10 = 1;
                        c11 = 2;
                    } catch (Exception e12) {
                        e = e12;
                        if (AHEngine.y()) {
                            e.printStackTrace();
                        }
                        aHERuntimeContext.f().f5156c.add(new h.a("Pipeline", "Pipeline_Stage_Load_Binary", 70021, n4.a.a(e)));
                        return aHEWidgetNode;
                    }
                } else {
                    aHEWidgetNode = null;
                    if (stack2.size() > 0) {
                        AHEWidgetNode aHEWidgetNodePop = stack2.pop();
                        aHEWidgetNodePop.addChild(aHEWidgetNode4);
                        aHEWidgetNode4 = aHEWidgetNodePop;
                        cVar = cVar2;
                        stack = stack2;
                        c10 = 1;
                    } else {
                        cVar = cVar2;
                        stack = stack2;
                        c10 = 1;
                        c11 = 1;
                    }
                }
                if (c11 != 0) {
                    if (c10 != c11) {
                        aHEWidgetNode4 = aHEWidgetNode;
                    }
                    if ((bVar.c() != this.f15268d.a() ? (char) 2 : c11) == 2) {
                        aHERuntimeContext.f().f5156c.add(new h.a("Pipeline", "Pipeline_Stage_Load_Binary", 70015));
                        aHEWidgetNode3 = aHEWidgetNode;
                    } else {
                        aHEWidgetNode3 = aHEWidgetNode4;
                    }
                    if (aHEWidgetNode3 != null && aHEWidgetNode3.getAHERuntimeContext() != null) {
                        aHEWidgetNode3.getAHERuntimeContext().E0(aHEWidgetNode3);
                        aHEWidgetNode3.setLastAutoId(this.f15273i);
                    }
                    return aHEWidgetNode3;
                }
                bD4 = bVar.d();
                aHERuntimeContext2 = aHERuntimeContext;
                context2 = context;
                cVar2 = cVar;
                stack2 = stack;
                b10 = 1;
            }
        } catch (Exception e13) {
            e = e13;
            aHEWidgetNode = null;
        }
    }
}
